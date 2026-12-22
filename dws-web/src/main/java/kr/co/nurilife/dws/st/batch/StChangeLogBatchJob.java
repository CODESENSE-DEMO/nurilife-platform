package kr.co.nurilife.dws.st.batch;

import java.io.InputStream;
import java.io.OutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.dws.st.service.StChangeLogFlow;
import kr.co.nurilife.dws.st.service.StChangeLogIfRecord;
import kr.co.nurilife.dws.st.service.StChangeLogProcService;
import kr.co.nurilife.dws.st.service.StChangeLogService;
import kr.co.nurilife.dws.st.service.StChangeLogTrgtVO;
import kr.co.nurilife.dws.st.service.StChangeLogVO;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.vo.LoginVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Component;

/**
 * @Class Name : StChangeLogBatchJob.java
 * @Description : 변경분수집 배치 (기한점검/연계/집계)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.01     임재현         최초생성
 * @ 2019.08.02     강민호         CSR-2019-0505 화면 항목 변경
 *
 * @author 누리생명 정보계시스템 개발팀 (임재현)
 * @since 2017.01.01
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Component("stChangeLogBatchJob")
public class StChangeLogBatchJob {

	private static final Logger LOGGER = LoggerFactory.getLogger(StChangeLogBatchJob.class);

	private static final String BATCH_USER_ID = "BATCH";

	/** 대상 테이블에는 요약만 남기고 상세는 로그/오류 테이블에서 본다 */
	private static final String ERROR_REASON = "업무규칙 위반";

	@Resource(name = "stChangeLogService")
	private StChangeLogService stChangeLogService;

	@Resource(name = "stChangeLogProcService")
	private StChangeLogProcService stChangeLogProcService;

	/** 기한이 지난 미처리 건을 찾아 로그로 남긴다. */
	public BatchResult checkOverdue(String stdDt) throws Exception {
		BatchResult result = new BatchResult("StChangeLog.checkOverdue");
		for (StChangeLogVO vo : stChangeLogProcService.retrieveOverdue(stdDt)) {
			LOGGER.warn("[변경분수집] 기한경과 {} 상태={} 기준일={}", vo.getChangeLogNo(), StChangeLogFlow.RULE.stateName(vo.getStatCd()), vo.getCaptureDt());
			result.success();
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 기준일 자료를 연계파일로 내보낸다. */
	public BatchResult exportFile(String stdDt, OutputStream out) throws Exception {
		BatchResult result = new BatchResult("StChangeLog.exportFile");
		StChangeLogIfRecord record = new StChangeLogIfRecord();
		record.write(stChangeLogProcService.retrieveForExport(stdDt), stdDt, out);
		result.success(record.getTotalCnt());
		LOGGER.info(result.toString());
		return result;
	}

	/** 받은 연계파일을 등록한다. 한 건이 잘못돼도 나머지는 계속 등록한다. */
	public BatchResult importFile(InputStream in) throws Exception {
		BatchResult result = new BatchResult("StChangeLog.importFile");
		for (StChangeLogVO vo : new StChangeLogIfRecord().read(in)) {
			try {
				vo.setRegId(BATCH_USER_ID);
				vo.setUpdId(BATCH_USER_ID);
				stChangeLogService.registStChangeLog(vo);
				result.success();
			} catch (BizRuleException e) {
				result.fail(vo.getChangeLogNo(), e.getMessage());
			} catch (DataAccessException e) {
				LOGGER.error("[변경분수집] 등록 실패 {}", vo.getChangeLogNo(), e);
				result.fail(vo.getChangeLogNo(), "DB 오류");
			}
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 대상을 뽑아 한 건씩 추출 처리한다. 건마다 트랜잭션이 따로라 실패한 건만 남는다. */
	public BatchResult processTarget(String stdDt) throws Exception {
		BatchResult result = new BatchResult("StChangeLog.processTarget");
		stChangeLogProcService.extractTarget(stdDt, batchUser());
		for (StChangeLogTrgtVO target : stChangeLogProcService.retrieveOpenTarget(stdDt)) {
			try {
				stChangeLogProcService.extract(target.getTrgtNo(), batchUser(), "일괄처리 " + stdDt);
				stChangeLogProcService.recordTarget(target, "01", null);
				result.success();
			} catch (BizRuleException e) {
				stChangeLogProcService.recordTarget(target, "02", ERROR_REASON);
				stChangeLogProcService.recordError(target.getTrgtNo(), "BATCH", e.getMessage(), batchUser());
				result.fail(target.getTrgtNo(), e.getMessage());
			}
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 원천 파일의 건수/금액과 대사한다. */
	public BatchResult reconcileFile(String stdDt, String srcSysCd, InputStream in) throws Exception {
		BatchResult result = new BatchResult("StChangeLog.reconcileFile");
		StChangeLogIfRecord record = new StChangeLogIfRecord();
		record.read(in);
		if (stChangeLogProcService.reconcile(stdDt, srcSysCd, record.getTotalCnt(), record.getTotalAmt(), batchUser())) {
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
