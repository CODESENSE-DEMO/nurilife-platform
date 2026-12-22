package kr.co.nurilife.dws.st.batch;

import java.io.InputStream;
import java.io.OutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.dws.st.service.StEtlJobFlow;
import kr.co.nurilife.dws.st.service.StEtlJobIfRecord;
import kr.co.nurilife.dws.st.service.StEtlJobProcService;
import kr.co.nurilife.dws.st.service.StEtlJobService;
import kr.co.nurilife.dws.st.service.StEtlJobTrgtVO;
import kr.co.nurilife.dws.st.service.StEtlJobVO;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.vo.LoginVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Component;

/**
 * @Class Name : StEtlJobBatchJob.java
 * @Description : 적재작업 배치 (기한점검/연계/집계)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.27     윤태식         최초생성
 * @ 2020.05.09     한승우         CSR-2020-0141 운영 오류 수정
 * @ 2021.05.28     김성훈         CSR-2021-0287 컬럼 추가에 따른 수정
 * @ 2024.10.03     이정민         CSR-2024-0859 페이징 오류 수정
 *
 * @author 누리생명 정보계시스템 개발팀 (윤태식)
 * @since 2017.01.27
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Component("stEtlJobBatchJob")
public class StEtlJobBatchJob {

	private static final Logger LOGGER = LoggerFactory.getLogger(StEtlJobBatchJob.class);

	private static final String BATCH_USER_ID = "BATCH";

	/** 대상 테이블에는 요약만 남기고 상세는 로그/오류 테이블에서 본다 */
	private static final String ERROR_REASON = "업무규칙 위반";

	@Resource(name = "stEtlJobService")
	private StEtlJobService stEtlJobService;

	@Resource(name = "stEtlJobProcService")
	private StEtlJobProcService stEtlJobProcService;

	/** 기한이 지난 미처리 건을 찾아 로그로 남긴다. */
	public BatchResult checkOverdue(String stdDt) throws Exception {
		BatchResult result = new BatchResult("StEtlJob.checkOverdue");
		for (StEtlJobVO vo : stEtlJobProcService.retrieveOverdue(stdDt)) {
			LOGGER.warn("[적재작업] 기한경과 {} 상태={} 기준일={}", vo.getEtlJobNo(), StEtlJobFlow.RULE.stateName(vo.getStatCd()), vo.getBaseDt());
			result.success();
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 기준일 자료를 연계파일로 내보낸다. */
	public BatchResult exportFile(String stdDt, OutputStream out) throws Exception {
		BatchResult result = new BatchResult("StEtlJob.exportFile");
		StEtlJobIfRecord record = new StEtlJobIfRecord();
		record.write(stEtlJobProcService.retrieveForExport(stdDt), stdDt, out);
		result.success(record.getTotalCnt());
		LOGGER.info(result.toString());
		return result;
	}

	/** 받은 연계파일을 등록한다. 한 건이 잘못돼도 나머지는 계속 등록한다. */
	public BatchResult importFile(InputStream in) throws Exception {
		BatchResult result = new BatchResult("StEtlJob.importFile");
		for (StEtlJobVO vo : new StEtlJobIfRecord().read(in)) {
			try {
				vo.setRegId(BATCH_USER_ID);
				vo.setUpdId(BATCH_USER_ID);
				stEtlJobService.registStEtlJob(vo);
				result.success();
			} catch (BizRuleException e) {
				result.fail(vo.getEtlJobNo(), e.getMessage());
			} catch (DataAccessException e) {
				LOGGER.error("[적재작업] 등록 실패 {}", vo.getEtlJobNo(), e);
				result.fail(vo.getEtlJobNo(), "DB 오류");
			}
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 일집계. 전일 마감이 늦게 끝나는 경우를 위해 전일분도 다시 만든다. */
	public BatchResult summarize(String stdDt) throws Exception {
		BatchResult result = new BatchResult("StEtlJob.summarize");
		String jobRunNo = "S" + DtUtil.now();
		result.success(stEtlJobProcService.summarizeDaily(DtUtil.addDays(stdDt, -1), jobRunNo));
		result.success(stEtlJobProcService.summarizeDaily(stdDt, jobRunNo));
		LOGGER.info(result.toString());
		return result;
	}

	/** 대상을 뽑아 한 건씩 추출 처리한다. 건마다 트랜잭션이 따로라 실패한 건만 남는다. */
	public BatchResult processTarget(String stdDt) throws Exception {
		BatchResult result = new BatchResult("StEtlJob.processTarget");
		stEtlJobProcService.extractTarget(stdDt, batchUser());
		for (StEtlJobTrgtVO target : stEtlJobProcService.retrieveOpenTarget(stdDt)) {
			try {
				stEtlJobProcService.extract(target.getTrgtNo(), batchUser(), "일괄처리 " + stdDt);
				stEtlJobProcService.recordTarget(target, "01", null);
				result.success();
			} catch (BizRuleException e) {
				stEtlJobProcService.recordTarget(target, "02", ERROR_REASON);
				stEtlJobProcService.recordError(target.getTrgtNo(), "BATCH", e.getMessage(), batchUser());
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
