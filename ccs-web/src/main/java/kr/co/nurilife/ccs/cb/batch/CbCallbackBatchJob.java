package kr.co.nurilife.ccs.cb.batch;

import java.io.InputStream;
import java.io.OutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.cb.service.CbCallbackFlow;
import kr.co.nurilife.ccs.cb.service.CbCallbackIfRecord;
import kr.co.nurilife.ccs.cb.service.CbCallbackProcService;
import kr.co.nurilife.ccs.cb.service.CbCallbackService;
import kr.co.nurilife.ccs.cb.service.CbCallbackTrgtVO;
import kr.co.nurilife.ccs.cb.service.CbCallbackVO;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.vo.LoginVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Component;

/**
 * @Class Name : CbCallbackBatchJob.java
 * @Description : 콜백 배치 (기한점검/연계/집계)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.16     이정민         최초생성
 *
 * @author 누리생명 콜센터시스템 개발팀 (이정민)
 * @since 2013.09.16
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Component("cbCallbackBatchJob")
public class CbCallbackBatchJob {

	private static final Logger LOGGER = LoggerFactory.getLogger(CbCallbackBatchJob.class);

	private static final String BATCH_USER_ID = "BATCH";

	/** 대상 테이블에는 요약만 남기고 상세는 로그/오류 테이블에서 본다 */
	private static final String ERROR_REASON = "업무규칙 위반";

	@Resource(name = "cbCallbackService")
	private CbCallbackService cbCallbackService;

	@Resource(name = "cbCallbackProcService")
	private CbCallbackProcService cbCallbackProcService;

	/** 기한이 지난 미처리 건을 찾아 로그로 남긴다. */
	public BatchResult checkOverdue(String stdDt) throws Exception {
		BatchResult result = new BatchResult("CbCallback.checkOverdue");
		for (CbCallbackVO vo : cbCallbackProcService.retrieveOverdue(stdDt)) {
			LOGGER.warn("[콜백] 기한경과 {} 상태={} 기준일={}", vo.getCallbackNo(), CbCallbackFlow.RULE.stateName(vo.getStatCd()), vo.getReqDt());
			result.success();
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 기준일 자료를 연계파일로 내보낸다. */
	public BatchResult exportFile(String stdDt, OutputStream out) throws Exception {
		BatchResult result = new BatchResult("CbCallback.exportFile");
		CbCallbackIfRecord record = new CbCallbackIfRecord();
		record.write(cbCallbackProcService.retrieveForExport(stdDt), stdDt, out);
		result.success(record.getTotalCnt());
		LOGGER.info(result.toString());
		return result;
	}

	/** 받은 연계파일을 등록한다. 한 건이 잘못돼도 나머지는 계속 등록한다. */
	public BatchResult importFile(InputStream in) throws Exception {
		BatchResult result = new BatchResult("CbCallback.importFile");
		for (CbCallbackVO vo : new CbCallbackIfRecord().read(in)) {
			try {
				vo.setRegId(BATCH_USER_ID);
				vo.setUpdId(BATCH_USER_ID);
				cbCallbackService.insertCbCallback(vo);
				result.success();
			} catch (BizRuleException e) {
				result.fail(vo.getCallbackNo(), e.getMessage());
			} catch (DataAccessException e) {
				LOGGER.error("[콜백] 등록 실패 {}", vo.getCallbackNo(), e);
				result.fail(vo.getCallbackNo(), "DB 오류");
			}
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 일집계. 전일 마감이 늦게 끝나는 경우를 위해 전일분도 다시 만든다. */
	public BatchResult summarize(String stdDt) throws Exception {
		BatchResult result = new BatchResult("CbCallback.summarize");
		String jobRunNo = "S" + DtUtil.now();
		result.success(cbCallbackProcService.summarizeDaily(DtUtil.addDays(stdDt, -1), jobRunNo));
		result.success(cbCallbackProcService.summarizeDaily(stdDt, jobRunNo));
		LOGGER.info(result.toString());
		return result;
	}

	/** 대상을 뽑아 한 건씩 상담원배정 처리한다. 건마다 트랜잭션이 따로라 실패한 건만 남는다. */
	public BatchResult processTarget(String stdDt) throws Exception {
		BatchResult result = new BatchResult("CbCallback.processTarget");
		cbCallbackProcService.extractTarget(stdDt, batchUser());
		for (CbCallbackTrgtVO target : cbCallbackProcService.retrieveOpenTarget(stdDt)) {
			try {
				cbCallbackProcService.allocate(target.getTrgtNo(), batchUser(), "일괄처리 " + stdDt);
				cbCallbackProcService.recordTarget(target, "01", null);
				result.success();
			} catch (BizRuleException e) {
				cbCallbackProcService.recordTarget(target, "02", ERROR_REASON);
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
