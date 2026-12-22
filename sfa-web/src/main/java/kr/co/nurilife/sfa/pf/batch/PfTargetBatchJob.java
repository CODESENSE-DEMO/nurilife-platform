package kr.co.nurilife.sfa.pf.batch;

import java.io.InputStream;
import java.io.OutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.pf.service.PfTargetFlow;
import kr.co.nurilife.sfa.pf.service.PfTargetIfRecord;
import kr.co.nurilife.sfa.pf.service.PfTargetProcService;
import kr.co.nurilife.sfa.pf.service.PfTargetService;
import kr.co.nurilife.sfa.pf.service.PfTargetVO;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.vo.LoginVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Component;

/**
 * @Class Name : PfTargetBatchJob.java
 * @Description : 영업목표 배치 (기한점검/연계/집계)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.25     임재현         최초생성
 *
 * @author 누리생명 영업지원시스템 개발팀 (임재현)
 * @since 2015.07.25
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Component("pfTargetBatchJob")
public class PfTargetBatchJob {

	private static final Logger LOGGER = LoggerFactory.getLogger(PfTargetBatchJob.class);

	private static final String BATCH_USER_ID = "BATCH";

	@Resource(name = "pfTargetService")
	private PfTargetService pfTargetService;

	@Resource(name = "pfTargetProcService")
	private PfTargetProcService pfTargetProcService;

	/** 기한이 지난 미처리 건을 찾아 로그로 남긴다. */
	public BatchResult checkOverdue(String stdDt) throws Exception {
		BatchResult result = new BatchResult("PfTarget.checkOverdue");
		for (PfTargetVO vo : pfTargetProcService.retrieveOverdue(stdDt)) {
			LOGGER.warn("[영업목표] 기한경과 {} 상태={} 기준일={}", vo.getTargetNo(), PfTargetFlow.RULE.stateName(vo.getStatCd()), vo.getBaseDt());
			result.success();
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 기준일 자료를 연계파일로 내보낸다. */
	public BatchResult exportFile(String stdDt, OutputStream out) throws Exception {
		BatchResult result = new BatchResult("PfTarget.exportFile");
		PfTargetIfRecord record = new PfTargetIfRecord();
		record.write(pfTargetProcService.retrieveForExport(stdDt), stdDt, out);
		result.success(record.getTotalCnt());
		LOGGER.info(result.toString());
		return result;
	}

	/** 받은 연계파일을 등록한다. 한 건이 잘못돼도 나머지는 계속 등록한다. */
	public BatchResult importFile(InputStream in) throws Exception {
		BatchResult result = new BatchResult("PfTarget.importFile");
		for (PfTargetVO vo : new PfTargetIfRecord().read(in)) {
			try {
				vo.setRegId(BATCH_USER_ID);
				vo.setUpdId(BATCH_USER_ID);
				pfTargetService.registPfTarget(vo);
				result.success();
			} catch (BizRuleException e) {
				result.fail(vo.getTargetNo(), e.getMessage());
			} catch (DataAccessException e) {
				LOGGER.error("[영업목표] 등록 실패 {}", vo.getTargetNo(), e);
				result.fail(vo.getTargetNo(), "DB 오류");
			}
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 일집계. 전일 마감이 늦게 끝나는 경우를 위해 전일분도 다시 만든다. */
	public BatchResult summarize(String stdDt) throws Exception {
		BatchResult result = new BatchResult("PfTarget.summarize");
		String jobRunNo = "S" + DtUtil.now();
		result.success(pfTargetProcService.summarizeDaily(DtUtil.addDays(stdDt, -1), jobRunNo));
		result.success(pfTargetProcService.summarizeDaily(stdDt, jobRunNo));
		LOGGER.info(result.toString());
		return result;
	}

	/** 월마감. 기준일이 속한 달의 전월을 마감한다. */
	public BatchResult closePreviousMonth(String stdDt) throws Exception {
		BatchResult result = new BatchResult("PfTarget.closePreviousMonth");
		String closeYm = DtUtil.addYm(stdDt.substring(0, 6), -1);
		try {
			result.success(pfTargetProcService.closeMonth(closeYm, batchUser()));
		} catch (BizRuleException e) {
			result.fail(closeYm, e.getMessage());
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
