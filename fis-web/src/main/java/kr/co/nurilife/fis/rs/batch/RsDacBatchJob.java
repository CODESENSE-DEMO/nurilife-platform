package kr.co.nurilife.fis.rs.batch;

import java.io.InputStream;
import java.io.OutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.fis.rs.service.RsDacFlow;
import kr.co.nurilife.fis.rs.service.RsDacIfRecord;
import kr.co.nurilife.fis.rs.service.RsDacProcService;
import kr.co.nurilife.fis.rs.service.RsDacService;
import kr.co.nurilife.fis.rs.service.RsDacVO;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.vo.LoginVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Component;

/**
 * @Class Name : RsDacBatchJob.java
 * @Description : 이연신계약비 배치 (기한점검/연계/집계)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.04     오지은         최초생성
 *
 * @author 누리생명 회계·결산시스템 개발팀 (오지은)
 * @since 2012.04.04
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Component("rsDacBatchJob")
public class RsDacBatchJob {

	private static final Logger LOGGER = LoggerFactory.getLogger(RsDacBatchJob.class);

	private static final String BATCH_USER_ID = "BATCH";

	@Resource(name = "rsDacService")
	private RsDacService rsDacService;

	@Resource(name = "rsDacProcService")
	private RsDacProcService rsDacProcService;

	/** 기한이 지난 미처리 건을 찾아 로그로 남긴다. */
	public BatchResult checkOverdue(String stdDt) throws Exception {
		BatchResult result = new BatchResult("RsDac.checkOverdue");
		for (RsDacVO vo : rsDacProcService.retrieveOverdue(stdDt)) {
			LOGGER.warn("[이연신계약비] 기한경과 {} 상태={} 기준일={}", vo.getDacNo(), RsDacFlow.RULE.stateName(vo.getStatCd()), vo.getStartDt());
			result.success();
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 기준일 자료를 연계파일로 내보낸다. */
	public BatchResult exportFile(String stdDt, OutputStream out) throws Exception {
		BatchResult result = new BatchResult("RsDac.exportFile");
		RsDacIfRecord record = new RsDacIfRecord();
		record.write(rsDacProcService.retrieveForExport(stdDt), stdDt, out);
		result.success(record.getTotalCnt());
		LOGGER.info(result.toString());
		return result;
	}

	/** 받은 연계파일을 등록한다. 한 건이 잘못돼도 나머지는 계속 등록한다. */
	public BatchResult importFile(InputStream in) throws Exception {
		BatchResult result = new BatchResult("RsDac.importFile");
		for (RsDacVO vo : new RsDacIfRecord().read(in)) {
			try {
				vo.setRegId(BATCH_USER_ID);
				vo.setUpdId(BATCH_USER_ID);
				rsDacService.insertRsDac(vo);
				result.success();
			} catch (BizRuleException e) {
				result.fail(vo.getDacNo(), e.getMessage());
			} catch (DataAccessException e) {
				LOGGER.error("[이연신계약비] 등록 실패 {}", vo.getDacNo(), e);
				result.fail(vo.getDacNo(), "DB 오류");
			}
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 월마감. 기준일이 속한 달의 전월을 마감한다. */
	public BatchResult closePreviousMonth(String stdDt) throws Exception {
		BatchResult result = new BatchResult("RsDac.closePreviousMonth");
		String closeYm = DtUtil.addYm(stdDt.substring(0, 6), -1);
		try {
			result.success(rsDacProcService.closeMonth(closeYm, batchUser()));
		} catch (BizRuleException e) {
			result.fail(closeYm, e.getMessage());
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 원천 파일의 건수/금액과 대사한다. */
	public BatchResult reconcileFile(String stdDt, String srcSysCd, InputStream in) throws Exception {
		BatchResult result = new BatchResult("RsDac.reconcileFile");
		RsDacIfRecord record = new RsDacIfRecord();
		record.read(in);
		if (rsDacProcService.reconcile(stdDt, srcSysCd, record.getTotalCnt(), record.getTotalAmt(), batchUser())) {
			result.success();
		} else {
			result.fail(stdDt, "원천(" + srcSysCd + ")과 건수 또는 금액이 다릅니다.");
		}
		LOGGER.info(result.toString());
		return result;
	}

	private LoginVO batchUser() {
		LoginVO user = new LoginVO();
		user.setUserId(BATCH_USER_ID);
		user.setUserNm("배치");
		user.setIp("127.0.0.1");
		return user;
	}
}
