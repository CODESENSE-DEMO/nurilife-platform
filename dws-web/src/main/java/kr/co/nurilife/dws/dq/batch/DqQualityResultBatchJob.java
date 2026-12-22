package kr.co.nurilife.dws.dq.batch;

import java.io.InputStream;
import java.io.OutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.dws.dq.service.DqQualityResultFlow;
import kr.co.nurilife.dws.dq.service.DqQualityResultIfRecord;
import kr.co.nurilife.dws.dq.service.DqQualityResultProcService;
import kr.co.nurilife.dws.dq.service.DqQualityResultService;
import kr.co.nurilife.dws.dq.service.DqQualityResultVO;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Component;

/**
 * @Class Name : DqQualityResultBatchJob.java
 * @Description : 품질점검결과 배치 (기한점검/연계/집계)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.11     오지은         최초생성
 * @ 2019.04.12     장혜린         CSR-2019-0145 정렬순서 변경
 * @ 2019.06.13     신미경         CSR-2019-0782 불필요 로그 정리
 * @ 2022.05.03     최동욱         CSR-2022-0219 검색조건 기본값 변경
 * @ 2024.09.16     신미경         CSR-2024-0721 차세대 전환 대응
 *
 * @author 누리생명 정보계시스템 개발팀 (오지은)
 * @since 2017.01.11
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Component("dqQualityResultBatchJob")
public class DqQualityResultBatchJob {

	private static final Logger LOGGER = LoggerFactory.getLogger(DqQualityResultBatchJob.class);

	private static final String BATCH_USER_ID = "BATCH";

	@Resource(name = "dqQualityResultService")
	private DqQualityResultService dqQualityResultService;

	@Resource(name = "dqQualityResultProcService")
	private DqQualityResultProcService dqQualityResultProcService;

	/** 기한이 지난 미처리 건을 찾아 로그로 남긴다. */
	public BatchResult checkOverdue(String stdDt) throws Exception {
		BatchResult result = new BatchResult("DqQualityResult.checkOverdue");
		for (DqQualityResultVO vo : dqQualityResultProcService.retrieveOverdue(stdDt)) {
			LOGGER.warn("[품질점검결과] 기한경과 {} 상태={} 기준일={}", vo.getDqResultNo(), DqQualityResultFlow.RULE.stateName(vo.getStatCd()), vo.getCheckDt());
			result.success();
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 기준일 자료를 연계파일로 내보낸다. */
	public BatchResult exportFile(String stdDt, OutputStream out) throws Exception {
		BatchResult result = new BatchResult("DqQualityResult.exportFile");
		DqQualityResultIfRecord record = new DqQualityResultIfRecord();
		record.write(dqQualityResultProcService.retrieveForExport(stdDt), stdDt, out);
		result.success(record.getTotalCnt());
		LOGGER.info(result.toString());
		return result;
	}

	/** 받은 연계파일을 등록한다. 한 건이 잘못돼도 나머지는 계속 등록한다. */
	public BatchResult importFile(InputStream in) throws Exception {
		BatchResult result = new BatchResult("DqQualityResult.importFile");
		for (DqQualityResultVO vo : new DqQualityResultIfRecord().read(in)) {
			try {
				vo.setRegId(BATCH_USER_ID);
				vo.setUpdId(BATCH_USER_ID);
				dqQualityResultService.registDqQualityResult(vo);
				result.success();
			} catch (BizRuleException e) {
				result.fail(vo.getDqResultNo(), e.getMessage());
			} catch (DataAccessException e) {
				LOGGER.error("[품질점검결과] 등록 실패 {}", vo.getDqResultNo(), e);
				result.fail(vo.getDqResultNo(), "DB 오류");
			}
		}
		LOGGER.info(result.toString());
		return result;
	}
}
