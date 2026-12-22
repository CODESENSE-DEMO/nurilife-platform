package kr.co.nurilife.ccs.qa.batch;

import java.io.InputStream;
import java.io.OutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.qa.service.QaRecordingFlow;
import kr.co.nurilife.ccs.qa.service.QaRecordingIfRecord;
import kr.co.nurilife.ccs.qa.service.QaRecordingProcService;
import kr.co.nurilife.ccs.qa.service.QaRecordingService;
import kr.co.nurilife.ccs.qa.service.QaRecordingTrgtVO;
import kr.co.nurilife.ccs.qa.service.QaRecordingVO;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.vo.LoginVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Component;

/**
 * @Class Name : QaRecordingBatchJob.java
 * @Description : 녹취 배치 (기한점검/연계/집계)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.13     오지은         최초생성
 * @ 2018.04.14     서준호         CSR-2018-0494 정렬순서 변경
 *
 * @author 누리생명 콜센터시스템 개발팀 (오지은)
 * @since 2013.09.13
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Component("qaRecordingBatchJob")
public class QaRecordingBatchJob {

	private static final Logger LOGGER = LoggerFactory.getLogger(QaRecordingBatchJob.class);

	private static final String BATCH_USER_ID = "BATCH";

	/** 대상 테이블에는 요약만 남기고 상세는 로그/오류 테이블에서 본다 */
	private static final String ERROR_REASON = "업무규칙 위반";

	@Resource(name = "qaRecordingService")
	private QaRecordingService qaRecordingService;

	@Resource(name = "qaRecordingProcService")
	private QaRecordingProcService qaRecordingProcService;

	/** 기한이 지난 미처리 건을 찾아 로그로 남긴다. */
	public BatchResult checkOverdue(String stdDt) throws Exception {
		BatchResult result = new BatchResult("QaRecording.checkOverdue");
		for (QaRecordingVO vo : qaRecordingProcService.retrieveOverdue(stdDt)) {
			LOGGER.warn("[녹취] 기한경과 {} 상태={} 기준일={}", vo.getRecordNo(), QaRecordingFlow.RULE.stateName(vo.getStatCd()), vo.getRecordDt());
			result.success();
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 기준일 자료를 연계파일로 내보낸다. */
	public BatchResult exportFile(String stdDt, OutputStream out) throws Exception {
		BatchResult result = new BatchResult("QaRecording.exportFile");
		QaRecordingIfRecord record = new QaRecordingIfRecord();
		record.write(qaRecordingProcService.retrieveForExport(stdDt), stdDt, out);
		result.success(record.getTotalCnt());
		LOGGER.info(result.toString());
		return result;
	}

	/** 받은 연계파일을 등록한다. 한 건이 잘못돼도 나머지는 계속 등록한다. */
	public BatchResult importFile(InputStream in) throws Exception {
		BatchResult result = new BatchResult("QaRecording.importFile");
		for (QaRecordingVO vo : new QaRecordingIfRecord().read(in)) {
			try {
				vo.setRegId(BATCH_USER_ID);
				vo.setUpdId(BATCH_USER_ID);
				qaRecordingService.insertQaRecording(vo);
				result.success();
			} catch (BizRuleException e) {
				result.fail(vo.getRecordNo(), e.getMessage());
			} catch (DataAccessException e) {
				LOGGER.error("[녹취] 등록 실패 {}", vo.getRecordNo(), e);
				result.fail(vo.getRecordNo(), "DB 오류");
			}
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 대상을 뽑아 한 건씩 상담원배정 처리한다. 건마다 트랜잭션이 따로라 실패한 건만 남는다. */
	public BatchResult processTarget(String stdDt) throws Exception {
		BatchResult result = new BatchResult("QaRecording.processTarget");
		qaRecordingProcService.extractTarget(stdDt, batchUser());
		for (QaRecordingTrgtVO target : qaRecordingProcService.retrieveOpenTarget(stdDt)) {
			try {
				qaRecordingProcService.allocate(target.getTrgtNo(), batchUser(), "일괄처리 " + stdDt);
				qaRecordingProcService.recordTarget(target, "01", null);
				result.success();
			} catch (BizRuleException e) {
				qaRecordingProcService.recordTarget(target, "02", ERROR_REASON);
				qaRecordingProcService.recordError(target.getTrgtNo(), "BATCH", e.getMessage(), batchUser());
				result.fail(target.getTrgtNo(), e.getMessage());
			}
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
