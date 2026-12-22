package kr.co.nurilife.ccs.cb.batch;

import java.io.InputStream;
import java.io.OutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.cb.service.CbOutCallFlow;
import kr.co.nurilife.ccs.cb.service.CbOutCallIfRecord;
import kr.co.nurilife.ccs.cb.service.CbOutCallProcService;
import kr.co.nurilife.ccs.cb.service.CbOutCallService;
import kr.co.nurilife.ccs.cb.service.CbOutCallTrgtVO;
import kr.co.nurilife.ccs.cb.service.CbOutCallVO;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.vo.LoginVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Component;

/**
 * @Class Name : CbOutCallBatchJob.java
 * @Description : 아웃바운드콜 배치 (기한점검/연계/집계)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.02     박지영         최초생성
 * @ 2014.01.19     김성훈         CSR-2014-0285 정렬순서 변경
 * @ 2014.05.27     강민호         CSR-2014-0144 성능 개선(인덱스 힌트 추가)
 * @ 2015.07.20     이정민         CSR-2015-0584 개인정보 마스킹 적용
 *
 * @author 누리생명 콜센터시스템 개발팀 (박지영)
 * @since 2013.09.02
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Component("cbOutCallBatchJob")
public class CbOutCallBatchJob {

	private static final Logger LOGGER = LoggerFactory.getLogger(CbOutCallBatchJob.class);

	private static final String BATCH_USER_ID = "BATCH";

	/** 대상 테이블에는 요약만 남기고 상세는 로그/오류 테이블에서 본다 */
	private static final String ERROR_REASON = "업무규칙 위반";

	@Resource(name = "cbOutCallService")
	private CbOutCallService cbOutCallService;

	@Resource(name = "cbOutCallProcService")
	private CbOutCallProcService cbOutCallProcService;

	/** 기한이 지난 미처리 건을 찾아 로그로 남긴다. */
	public BatchResult checkOverdue(String stdDt) throws Exception {
		BatchResult result = new BatchResult("CbOutCall.checkOverdue");
		for (CbOutCallVO vo : cbOutCallProcService.retrieveOverdue(stdDt)) {
			LOGGER.warn("[아웃바운드콜] 기한경과 {} 상태={} 기준일={}", vo.getOutCallNo(), CbOutCallFlow.RULE.stateName(vo.getStatCd()), vo.getCallDt());
			result.success();
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 기준일 자료를 연계파일로 내보낸다. */
	public BatchResult exportFile(String stdDt, OutputStream out) throws Exception {
		BatchResult result = new BatchResult("CbOutCall.exportFile");
		CbOutCallIfRecord record = new CbOutCallIfRecord();
		record.write(cbOutCallProcService.retrieveForExport(stdDt), stdDt, out);
		result.success(record.getTotalCnt());
		LOGGER.info(result.toString());
		return result;
	}

	/** 받은 연계파일을 등록한다. 한 건이 잘못돼도 나머지는 계속 등록한다. */
	public BatchResult importFile(InputStream in) throws Exception {
		BatchResult result = new BatchResult("CbOutCall.importFile");
		for (CbOutCallVO vo : new CbOutCallIfRecord().read(in)) {
			try {
				vo.setRegId(BATCH_USER_ID);
				vo.setUpdId(BATCH_USER_ID);
				cbOutCallService.insertCbOutCall(vo);
				result.success();
			} catch (BizRuleException e) {
				result.fail(vo.getOutCallNo(), e.getMessage());
			} catch (DataAccessException e) {
				LOGGER.error("[아웃바운드콜] 등록 실패 {}", vo.getOutCallNo(), e);
				result.fail(vo.getOutCallNo(), "DB 오류");
			}
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 일집계. 전일 마감이 늦게 끝나는 경우를 위해 전일분도 다시 만든다. */
	public BatchResult summarize(String stdDt) throws Exception {
		BatchResult result = new BatchResult("CbOutCall.summarize");
		String jobRunNo = "S" + DtUtil.now();
		result.success(cbOutCallProcService.summarizeDaily(DtUtil.addDays(stdDt, -1), jobRunNo));
		result.success(cbOutCallProcService.summarizeDaily(stdDt, jobRunNo));
		LOGGER.info(result.toString());
		return result;
	}

	/** 대상을 뽑아 한 건씩 상담원배정 처리한다. 건마다 트랜잭션이 따로라 실패한 건만 남는다. */
	public BatchResult processTarget(String stdDt) throws Exception {
		BatchResult result = new BatchResult("CbOutCall.processTarget");
		cbOutCallProcService.extractTarget(stdDt, batchUser());
		for (CbOutCallTrgtVO target : cbOutCallProcService.retrieveOpenTarget(stdDt)) {
			try {
				cbOutCallProcService.allocate(target.getTrgtNo(), batchUser(), "일괄처리 " + stdDt);
				cbOutCallProcService.recordTarget(target, "01", null);
				result.success();
			} catch (BizRuleException e) {
				cbOutCallProcService.recordTarget(target, "02", ERROR_REASON);
				cbOutCallProcService.recordError(target.getTrgtNo(), "BATCH", e.getMessage(), batchUser());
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
