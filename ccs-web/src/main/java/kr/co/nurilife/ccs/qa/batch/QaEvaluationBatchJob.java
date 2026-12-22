package kr.co.nurilife.ccs.qa.batch;

import java.io.InputStream;
import java.io.OutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.qa.service.QaEvaluationFlow;
import kr.co.nurilife.ccs.qa.service.QaEvaluationIfRecord;
import kr.co.nurilife.ccs.qa.service.QaEvaluationProcService;
import kr.co.nurilife.ccs.qa.service.QaEvaluationService;
import kr.co.nurilife.ccs.qa.service.QaEvaluationVO;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.vo.LoginVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Component;

/**
 * @Class Name : QaEvaluationBatchJob.java
 * @Description : 상담품질평가 배치 (기한점검/연계/집계)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.21     최동욱         최초생성
 *
 * @author 누리생명 콜센터시스템 개발팀 (최동욱)
 * @since 2013.09.21
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Component("qaEvaluationBatchJob")
public class QaEvaluationBatchJob {

	private static final Logger LOGGER = LoggerFactory.getLogger(QaEvaluationBatchJob.class);

	private static final String BATCH_USER_ID = "BATCH";

	@Resource(name = "qaEvaluationService")
	private QaEvaluationService qaEvaluationService;

	@Resource(name = "qaEvaluationProcService")
	private QaEvaluationProcService qaEvaluationProcService;

	/** 기한이 지난 미처리 건을 찾아 로그로 남긴다. */
	public BatchResult checkOverdue(String stdDt) throws Exception {
		BatchResult result = new BatchResult("QaEvaluation.checkOverdue");
		for (QaEvaluationVO vo : qaEvaluationProcService.retrieveOverdue(stdDt)) {
			LOGGER.warn("[상담품질평가] 기한경과 {} 상태={} 기준일={}", vo.getEvalNo(), QaEvaluationFlow.RULE.stateName(vo.getStatCd()), vo.getEvalDt());
			result.success();
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 기준일 자료를 연계파일로 내보낸다. */
	public BatchResult exportFile(String stdDt, OutputStream out) throws Exception {
		BatchResult result = new BatchResult("QaEvaluation.exportFile");
		QaEvaluationIfRecord record = new QaEvaluationIfRecord();
		record.write(qaEvaluationProcService.retrieveForExport(stdDt), stdDt, out);
		result.success(record.getTotalCnt());
		LOGGER.info(result.toString());
		return result;
	}

	/** 받은 연계파일을 등록한다. 한 건이 잘못돼도 나머지는 계속 등록한다. */
	public BatchResult importFile(InputStream in) throws Exception {
		BatchResult result = new BatchResult("QaEvaluation.importFile");
		for (QaEvaluationVO vo : new QaEvaluationIfRecord().read(in)) {
			try {
				vo.setRegId(BATCH_USER_ID);
				vo.setUpdId(BATCH_USER_ID);
				qaEvaluationService.insertQaEvaluation(vo);
				result.success();
			} catch (BizRuleException e) {
				result.fail(vo.getEvalNo(), e.getMessage());
			} catch (DataAccessException e) {
				LOGGER.error("[상담품질평가] 등록 실패 {}", vo.getEvalNo(), e);
				result.fail(vo.getEvalNo(), "DB 오류");
			}
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 월마감. 기준일이 속한 달의 전월을 마감한다. */
	public BatchResult closePreviousMonth(String stdDt) throws Exception {
		BatchResult result = new BatchResult("QaEvaluation.closePreviousMonth");
		String closeYm = DtUtil.addYm(stdDt.substring(0, 6), -1);
		try {
			result.success(qaEvaluationProcService.closeMonth(closeYm, batchUser()));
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
