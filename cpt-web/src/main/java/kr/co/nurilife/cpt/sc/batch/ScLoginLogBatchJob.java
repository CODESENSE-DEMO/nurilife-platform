package kr.co.nurilife.cpt.sc.batch;

import java.io.InputStream;
import java.io.OutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.sc.service.ScLoginLogFlow;
import kr.co.nurilife.cpt.sc.service.ScLoginLogIfRecord;
import kr.co.nurilife.cpt.sc.service.ScLoginLogProcService;
import kr.co.nurilife.cpt.sc.service.ScLoginLogService;
import kr.co.nurilife.cpt.sc.service.ScLoginLogTrgtVO;
import kr.co.nurilife.cpt.sc.service.ScLoginLogVO;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.vo.LoginVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Component;

/**
 * @Class Name : ScLoginLogBatchJob.java
 * @Description : 로그인기록 배치 (기한점검/연계/집계)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.19     이정민         최초생성
 * @ 2021.10.13     정수진         CSR-2021-0205 차세대 전환 대응
 * @ 2021.11.08     황보람         CSR-2021-0711 성능 개선(인덱스 힌트 추가)
 * @ 2022.12.21     조은비         CSR-2022-0481 차세대 전환 대응
 * @ 2024.01.01     강민호         CSR-2024-0882 화면 항목 변경
 *
 * @author 누리생명 고객포털 개발팀 (이정민)
 * @since 2018.03.19
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Component("scLoginLogBatchJob")
public class ScLoginLogBatchJob {

	private static final Logger LOGGER = LoggerFactory.getLogger(ScLoginLogBatchJob.class);

	private static final String BATCH_USER_ID = "BATCH";

	/** 대상 테이블에는 요약만 남기고 상세는 로그/오류 테이블에서 본다 */
	private static final String ERROR_REASON = "업무규칙 위반";

	@Resource(name = "scLoginLogService")
	private ScLoginLogService scLoginLogService;

	@Resource(name = "scLoginLogProcService")
	private ScLoginLogProcService scLoginLogProcService;

	/** 기한이 지난 미처리 건을 찾아 로그로 남긴다. */
	public BatchResult checkOverdue(String stdDt) throws Exception {
		BatchResult result = new BatchResult("ScLoginLog.checkOverdue");
		for (ScLoginLogVO vo : scLoginLogProcService.retrieveOverdue(stdDt)) {
			LOGGER.warn("[로그인기록] 기한경과 {} 상태={} 기준일={}", vo.getLoginLogNo(), ScLoginLogFlow.RULE.stateName(vo.getStatCd()), vo.getLoginDt());
			result.success();
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 기준일 자료를 연계파일로 내보낸다. */
	public BatchResult exportFile(String stdDt, OutputStream out) throws Exception {
		BatchResult result = new BatchResult("ScLoginLog.exportFile");
		ScLoginLogIfRecord record = new ScLoginLogIfRecord();
		record.write(scLoginLogProcService.retrieveForExport(stdDt), stdDt, out);
		result.success(record.getTotalCnt());
		LOGGER.info(result.toString());
		return result;
	}

	/** 받은 연계파일을 등록한다. 한 건이 잘못돼도 나머지는 계속 등록한다. */
	public BatchResult importFile(InputStream in) throws Exception {
		BatchResult result = new BatchResult("ScLoginLog.importFile");
		for (ScLoginLogVO vo : new ScLoginLogIfRecord().read(in)) {
			try {
				vo.setRegId(BATCH_USER_ID);
				vo.setUpdId(BATCH_USER_ID);
				scLoginLogService.registScLoginLog(vo);
				result.success();
			} catch (BizRuleException e) {
				result.fail(vo.getLoginLogNo(), e.getMessage());
			} catch (DataAccessException e) {
				LOGGER.error("[로그인기록] 등록 실패 {}", vo.getLoginLogNo(), e);
				result.fail(vo.getLoginLogNo(), "DB 오류");
			}
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 일집계. 전일 마감이 늦게 끝나는 경우를 위해 전일분도 다시 만든다. */
	public BatchResult summarize(String stdDt) throws Exception {
		BatchResult result = new BatchResult("ScLoginLog.summarize");
		String jobRunNo = "S" + DtUtil.now();
		result.success(scLoginLogProcService.summarizeDaily(DtUtil.addDays(stdDt, -1), jobRunNo));
		result.success(scLoginLogProcService.summarizeDaily(stdDt, jobRunNo));
		LOGGER.info(result.toString());
		return result;
	}

	/** 대상을 뽑아 한 건씩 본인확인 처리한다. 건마다 트랜잭션이 따로라 실패한 건만 남는다. */
	public BatchResult processTarget(String stdDt) throws Exception {
		BatchResult result = new BatchResult("ScLoginLog.processTarget");
		scLoginLogProcService.extractTarget(stdDt, batchUser());
		for (ScLoginLogTrgtVO target : scLoginLogProcService.retrieveOpenTarget(stdDt)) {
			try {
				scLoginLogProcService.verify(target.getTrgtNo(), batchUser(), "일괄처리 " + stdDt);
				scLoginLogProcService.recordTarget(target, "01", null);
				result.success();
			} catch (BizRuleException e) {
				scLoginLogProcService.recordTarget(target, "02", ERROR_REASON);
				scLoginLogProcService.recordError(target.getTrgtNo(), "BATCH", e.getMessage(), batchUser());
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
