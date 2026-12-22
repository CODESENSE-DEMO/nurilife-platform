package kr.co.nurilife.ccs.ct.batch;

import java.io.InputStream;
import java.io.OutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.ct.service.CtJobRequestFlow;
import kr.co.nurilife.ccs.ct.service.CtJobRequestIfRecord;
import kr.co.nurilife.ccs.ct.service.CtJobRequestProcService;
import kr.co.nurilife.ccs.ct.service.CtJobRequestService;
import kr.co.nurilife.ccs.ct.service.CtJobRequestTrgtVO;
import kr.co.nurilife.ccs.ct.service.CtJobRequestVO;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.vo.LoginVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Component;

/**
 * @Class Name : CtJobRequestBatchJob.java
 * @Description : 업무의뢰 배치 (기한점검/연계/집계)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.10     서준호         최초생성
 *
 * @author 누리생명 콜센터시스템 개발팀 (서준호)
 * @since 2013.09.10
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Component("ctJobRequestBatchJob")
public class CtJobRequestBatchJob {

	private static final Logger LOGGER = LoggerFactory.getLogger(CtJobRequestBatchJob.class);

	private static final String BATCH_USER_ID = "BATCH";

	/** 대상 테이블에는 요약만 남기고 상세는 로그/오류 테이블에서 본다 */
	private static final String ERROR_REASON = "업무규칙 위반";

	@Resource(name = "ctJobRequestService")
	private CtJobRequestService ctJobRequestService;

	@Resource(name = "ctJobRequestProcService")
	private CtJobRequestProcService ctJobRequestProcService;

	/** 기한이 지난 미처리 건을 찾아 로그로 남긴다. */
	public BatchResult checkOverdue(String stdDt) throws Exception {
		BatchResult result = new BatchResult("CtJobRequest.checkOverdue");
		for (CtJobRequestVO vo : ctJobRequestProcService.retrieveOverdue(stdDt)) {
			LOGGER.warn("[업무의뢰] 기한경과 {} 상태={} 기준일={}", vo.getJobReqNo(), CtJobRequestFlow.RULE.stateName(vo.getStatCd()), vo.getReqDt());
			result.success();
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 기준일 자료를 연계파일로 내보낸다. */
	public BatchResult exportFile(String stdDt, OutputStream out) throws Exception {
		BatchResult result = new BatchResult("CtJobRequest.exportFile");
		CtJobRequestIfRecord record = new CtJobRequestIfRecord();
		record.write(ctJobRequestProcService.retrieveForExport(stdDt), stdDt, out);
		result.success(record.getTotalCnt());
		LOGGER.info(result.toString());
		return result;
	}

	/** 받은 연계파일을 등록한다. 한 건이 잘못돼도 나머지는 계속 등록한다. */
	public BatchResult importFile(InputStream in) throws Exception {
		BatchResult result = new BatchResult("CtJobRequest.importFile");
		for (CtJobRequestVO vo : new CtJobRequestIfRecord().read(in)) {
			try {
				vo.setRegId(BATCH_USER_ID);
				vo.setUpdId(BATCH_USER_ID);
				ctJobRequestService.insertCtJobRequest(vo);
				result.success();
			} catch (BizRuleException e) {
				result.fail(vo.getJobReqNo(), e.getMessage());
			} catch (DataAccessException e) {
				LOGGER.error("[업무의뢰] 등록 실패 {}", vo.getJobReqNo(), e);
				result.fail(vo.getJobReqNo(), "DB 오류");
			}
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 대상을 뽑아 한 건씩 상담원배정 처리한다. 건마다 트랜잭션이 따로라 실패한 건만 남는다. */
	public BatchResult processTarget(String stdDt) throws Exception {
		BatchResult result = new BatchResult("CtJobRequest.processTarget");
		ctJobRequestProcService.extractTarget(stdDt, batchUser());
		for (CtJobRequestTrgtVO target : ctJobRequestProcService.retrieveOpenTarget(stdDt)) {
			try {
				ctJobRequestProcService.allocate(target.getTrgtNo(), batchUser(), "일괄처리 " + stdDt);
				ctJobRequestProcService.recordTarget(target, "01", null);
				result.success();
			} catch (BizRuleException e) {
				ctJobRequestProcService.recordTarget(target, "02", ERROR_REASON);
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
