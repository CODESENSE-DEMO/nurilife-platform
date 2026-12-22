package kr.co.nurilife.dws.dq.batch;

import java.io.InputStream;
import java.io.OutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.dws.dq.service.DqQualityRuleFlow;
import kr.co.nurilife.dws.dq.service.DqQualityRuleIfRecord;
import kr.co.nurilife.dws.dq.service.DqQualityRuleProcService;
import kr.co.nurilife.dws.dq.service.DqQualityRuleService;
import kr.co.nurilife.dws.dq.service.DqQualityRuleVO;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Component;

/**
 * @Class Name : DqQualityRuleBatchJob.java
 * @Description : 품질규칙 배치 (기한점검/연계/집계)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.09     윤태식         최초생성
 * @ 2018.11.15     황보람         CSR-2018-0617 조회조건 추가
 * @ 2022.11.27     오지은         CSR-2022-0236 정렬순서 변경
 *
 * @author 누리생명 정보계시스템 개발팀 (윤태식)
 * @since 2017.01.09
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Component("dqQualityRuleBatchJob")
public class DqQualityRuleBatchJob {

	private static final Logger LOGGER = LoggerFactory.getLogger(DqQualityRuleBatchJob.class);

	private static final String BATCH_USER_ID = "BATCH";

	@Resource(name = "dqQualityRuleService")
	private DqQualityRuleService dqQualityRuleService;

	@Resource(name = "dqQualityRuleProcService")
	private DqQualityRuleProcService dqQualityRuleProcService;

	/** 기한이 지난 미처리 건을 찾아 로그로 남긴다. */
	public BatchResult checkOverdue(String stdDt) throws Exception {
		BatchResult result = new BatchResult("DqQualityRule.checkOverdue");
		for (DqQualityRuleVO vo : dqQualityRuleProcService.retrieveOverdue(stdDt)) {
			LOGGER.warn("[품질규칙] 기한경과 {} 상태={} 기준일={}", vo.getDqRuleNo(), DqQualityRuleFlow.RULE.stateName(vo.getStatCd()), vo.getApplyDt());
			result.success();
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 기준일 자료를 연계파일로 내보낸다. */
	public BatchResult exportFile(String stdDt, OutputStream out) throws Exception {
		BatchResult result = new BatchResult("DqQualityRule.exportFile");
		DqQualityRuleIfRecord record = new DqQualityRuleIfRecord();
		record.write(dqQualityRuleProcService.retrieveForExport(stdDt), stdDt, out);
		result.success(record.getTotalCnt());
		LOGGER.info(result.toString());
		return result;
	}

	/** 받은 연계파일을 등록한다. 한 건이 잘못돼도 나머지는 계속 등록한다. */
	public BatchResult importFile(InputStream in) throws Exception {
		BatchResult result = new BatchResult("DqQualityRule.importFile");
		for (DqQualityRuleVO vo : new DqQualityRuleIfRecord().read(in)) {
			try {
				vo.setRegId(BATCH_USER_ID);
				vo.setUpdId(BATCH_USER_ID);
				dqQualityRuleService.registDqQualityRule(vo);
				result.success();
			} catch (BizRuleException e) {
				result.fail(vo.getDqRuleNo(), e.getMessage());
			} catch (DataAccessException e) {
				LOGGER.error("[품질규칙] 등록 실패 {}", vo.getDqRuleNo(), e);
				result.fail(vo.getDqRuleNo(), "DB 오류");
			}
		}
		LOGGER.info(result.toString());
		return result;
	}
}
