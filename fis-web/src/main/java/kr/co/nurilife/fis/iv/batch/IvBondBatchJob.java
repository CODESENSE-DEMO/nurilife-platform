package kr.co.nurilife.fis.iv.batch;

import java.io.InputStream;
import java.io.OutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.fis.iv.service.IvBondFlow;
import kr.co.nurilife.fis.iv.service.IvBondIfRecord;
import kr.co.nurilife.fis.iv.service.IvBondProcService;
import kr.co.nurilife.fis.iv.service.IvBondService;
import kr.co.nurilife.fis.iv.service.IvBondVO;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.vo.LoginVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Component;

/**
 * @Class Name : IvBondBatchJob.java
 * @Description : 채권투자 배치 (기한점검/연계/집계)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.19     조은비         최초생성
 * @ 2022.03.25     정수진         CSR-2022-0005 정렬순서 변경
 *
 * @author 누리생명 회계·결산시스템 개발팀 (조은비)
 * @since 2012.04.19
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Component("ivBondBatchJob")
public class IvBondBatchJob {

	private static final Logger LOGGER = LoggerFactory.getLogger(IvBondBatchJob.class);

	private static final String BATCH_USER_ID = "BATCH";

	@Resource(name = "ivBondService")
	private IvBondService ivBondService;

	@Resource(name = "ivBondProcService")
	private IvBondProcService ivBondProcService;

	/** 기한이 지난 미처리 건을 찾아 로그로 남긴다. */
	public BatchResult checkOverdue(String stdDt) throws Exception {
		BatchResult result = new BatchResult("IvBond.checkOverdue");
		for (IvBondVO vo : ivBondProcService.retrieveOverdue(stdDt)) {
			LOGGER.warn("[채권투자] 기한경과 {} 상태={} 기준일={}", vo.getBondNo(), IvBondFlow.RULE.stateName(vo.getStatCd()), vo.getIssueDt());
			result.success();
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 기준일 자료를 연계파일로 내보낸다. */
	public BatchResult exportFile(String stdDt, OutputStream out) throws Exception {
		BatchResult result = new BatchResult("IvBond.exportFile");
		IvBondIfRecord record = new IvBondIfRecord();
		record.write(ivBondProcService.retrieveForExport(stdDt), stdDt, out);
		result.success(record.getTotalCnt());
		LOGGER.info(result.toString());
		return result;
	}

	/** 받은 연계파일을 등록한다. 한 건이 잘못돼도 나머지는 계속 등록한다. */
	public BatchResult importFile(InputStream in) throws Exception {
		BatchResult result = new BatchResult("IvBond.importFile");
		for (IvBondVO vo : new IvBondIfRecord().read(in)) {
			try {
				vo.setRegId(BATCH_USER_ID);
				vo.setUpdId(BATCH_USER_ID);
				ivBondService.insertIvBond(vo);
				result.success();
			} catch (BizRuleException e) {
				result.fail(vo.getBondNo(), e.getMessage());
			} catch (DataAccessException e) {
				LOGGER.error("[채권투자] 등록 실패 {}", vo.getBondNo(), e);
				result.fail(vo.getBondNo(), "DB 오류");
			}
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 일집계. 전일 마감이 늦게 끝나는 경우를 위해 전일분도 다시 만든다. */
	public BatchResult summarize(String stdDt) throws Exception {
		BatchResult result = new BatchResult("IvBond.summarize");
		String jobRunNo = "S" + DtUtil.now();
		result.success(ivBondProcService.summarizeDaily(DtUtil.addDays(stdDt, -1), jobRunNo));
		result.success(ivBondProcService.summarizeDaily(stdDt, jobRunNo));
		LOGGER.info(result.toString());
		return result;
	}

	/** 월마감. 기준일이 속한 달의 전월을 마감한다. */
	public BatchResult closePreviousMonth(String stdDt) throws Exception {
		BatchResult result = new BatchResult("IvBond.closePreviousMonth");
		String closeYm = DtUtil.addYm(stdDt.substring(0, 6), -1);
		try {
			result.success(ivBondProcService.closeMonth(closeYm, batchUser()));
		} catch (BizRuleException e) {
			result.fail(closeYm, e.getMessage());
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 원천 파일의 건수/금액과 대사한다. */
	public BatchResult reconcileFile(String stdDt, String srcSysCd, InputStream in) throws Exception {
		BatchResult result = new BatchResult("IvBond.reconcileFile");
		IvBondIfRecord record = new IvBondIfRecord();
		record.read(in);
		if (ivBondProcService.reconcile(stdDt, srcSysCd, record.getTotalCnt(), record.getTotalAmt(), batchUser())) {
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
