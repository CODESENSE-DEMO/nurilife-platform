package kr.co.nurilife.ccs.sm.batch;

import java.io.InputStream;
import java.io.OutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.sm.service.SmDmFlow;
import kr.co.nurilife.ccs.sm.service.SmDmIfRecord;
import kr.co.nurilife.ccs.sm.service.SmDmProcService;
import kr.co.nurilife.ccs.sm.service.SmDmService;
import kr.co.nurilife.ccs.sm.service.SmDmTrgtVO;
import kr.co.nurilife.ccs.sm.service.SmDmVO;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.vo.LoginVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Component;

/**
 * @Class Name : SmDmBatchJob.java
 * @Description : 우편발송 배치 (기한점검/연계/집계)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.25     최동욱         최초생성
 *
 * @author 누리생명 콜센터시스템 개발팀 (최동욱)
 * @since 2013.09.25
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Component("smDmBatchJob")
public class SmDmBatchJob {

	private static final Logger LOGGER = LoggerFactory.getLogger(SmDmBatchJob.class);

	private static final String BATCH_USER_ID = "BATCH";

	/** 대상 테이블에는 요약만 남기고 상세는 로그/오류 테이블에서 본다 */
	private static final String ERROR_REASON = "업무규칙 위반";

	@Resource(name = "smDmService")
	private SmDmService smDmService;

	@Resource(name = "smDmProcService")
	private SmDmProcService smDmProcService;

	/** 기한이 지난 미처리 건을 찾아 로그로 남긴다. */
	public BatchResult checkOverdue(String stdDt) throws Exception {
		BatchResult result = new BatchResult("SmDm.checkOverdue");
		for (SmDmVO vo : smDmProcService.retrieveOverdue(stdDt)) {
			LOGGER.warn("[우편발송] 기한경과 {} 상태={} 기준일={}", vo.getDmNo(), SmDmFlow.RULE.stateName(vo.getStatCd()), vo.getSendDt());
			result.success();
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 기준일 자료를 연계파일로 내보낸다. */
	public BatchResult exportFile(String stdDt, OutputStream out) throws Exception {
		BatchResult result = new BatchResult("SmDm.exportFile");
		SmDmIfRecord record = new SmDmIfRecord();
		record.write(smDmProcService.retrieveForExport(stdDt), stdDt, out);
		result.success(record.getTotalCnt());
		LOGGER.info(result.toString());
		return result;
	}

	/** 받은 연계파일을 등록한다. 한 건이 잘못돼도 나머지는 계속 등록한다. */
	public BatchResult importFile(InputStream in) throws Exception {
		BatchResult result = new BatchResult("SmDm.importFile");
		for (SmDmVO vo : new SmDmIfRecord().read(in)) {
			try {
				vo.setRegId(BATCH_USER_ID);
				vo.setUpdId(BATCH_USER_ID);
				smDmService.insertSmDm(vo);
				result.success();
			} catch (BizRuleException e) {
				result.fail(vo.getDmNo(), e.getMessage());
			} catch (DataAccessException e) {
				LOGGER.error("[우편발송] 등록 실패 {}", vo.getDmNo(), e);
				result.fail(vo.getDmNo(), "DB 오류");
			}
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 일집계. 전일 마감이 늦게 끝나는 경우를 위해 전일분도 다시 만든다. */
	public BatchResult summarize(String stdDt) throws Exception {
		BatchResult result = new BatchResult("SmDm.summarize");
		String jobRunNo = "S" + DtUtil.now();
		result.success(smDmProcService.summarizeDaily(DtUtil.addDays(stdDt, -1), jobRunNo));
		result.success(smDmProcService.summarizeDaily(stdDt, jobRunNo));
		LOGGER.info(result.toString());
		return result;
	}

	/** 대상을 뽑아 한 건씩 상담원배정 처리한다. 건마다 트랜잭션이 따로라 실패한 건만 남는다. */
	public BatchResult processTarget(String stdDt) throws Exception {
		BatchResult result = new BatchResult("SmDm.processTarget");
		smDmProcService.extractTarget(stdDt, batchUser());
		for (SmDmTrgtVO target : smDmProcService.retrieveOpenTarget(stdDt)) {
			try {
				smDmProcService.allocate(target.getTrgtNo(), batchUser(), "일괄처리 " + stdDt);
				smDmProcService.recordTarget(target, "01", null);
				result.success();
			} catch (BizRuleException e) {
				smDmProcService.recordTarget(target, "02", ERROR_REASON);
				result.fail(target.getTrgtNo(), e.getMessage());
			}
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 원천 파일의 건수/금액과 대사한다. */
	public BatchResult reconcileFile(String stdDt, String srcSysCd, InputStream in) throws Exception {
		BatchResult result = new BatchResult("SmDm.reconcileFile");
		SmDmIfRecord record = new SmDmIfRecord();
		record.read(in);
		if (smDmProcService.reconcile(stdDt, srcSysCd, record.getTotalCnt(), record.getTotalAmt(), batchUser())) {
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
