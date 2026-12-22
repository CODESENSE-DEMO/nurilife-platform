package kr.co.nurilife.ccs.cb.batch;

import java.io.InputStream;
import java.io.OutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.cb.service.CbIvrFlowFlow;
import kr.co.nurilife.ccs.cb.service.CbIvrFlowIfRecord;
import kr.co.nurilife.ccs.cb.service.CbIvrFlowProcService;
import kr.co.nurilife.ccs.cb.service.CbIvrFlowService;
import kr.co.nurilife.ccs.cb.service.CbIvrFlowVO;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Component;

/**
 * @Class Name : CbIvrFlowBatchJob.java
 * @Description : ARS시나리오 배치 (기한점검/연계/집계)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.12     조은비         최초생성
 * @ 2014.11.27     한승우         CSR-2014-0353 정렬순서 변경
 * @ 2015.12.11     조은비         CSR-2015-0570 권한 체크 추가
 * @ 2021.07.04     윤태식         CSR-2021-0311 컬럼 추가에 따른 수정
 * @ 2023.04.13     박지영         CSR-2023-0059 권한 체크 추가
 *
 * @author 누리생명 콜센터시스템 개발팀 (조은비)
 * @since 2013.09.12
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Component("cbIvrFlowBatchJob")
public class CbIvrFlowBatchJob {

	private static final Logger LOGGER = LoggerFactory.getLogger(CbIvrFlowBatchJob.class);

	private static final String BATCH_USER_ID = "BATCH";

	@Resource(name = "cbIvrFlowService")
	private CbIvrFlowService cbIvrFlowService;

	@Resource(name = "cbIvrFlowProcService")
	private CbIvrFlowProcService cbIvrFlowProcService;

	/** 기한이 지난 미처리 건을 찾아 로그로 남긴다. */
	public BatchResult checkOverdue(String stdDt) throws Exception {
		BatchResult result = new BatchResult("CbIvrFlow.checkOverdue");
		for (CbIvrFlowVO vo : cbIvrFlowProcService.retrieveOverdue(stdDt)) {
			LOGGER.warn("[ARS시나리오] 기한경과 {} 상태={} 기준일={}", vo.getIvrFlowNo(), CbIvrFlowFlow.RULE.stateName(vo.getStatCd()), vo.getApplyStartDt());
			result.success();
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 기준일 자료를 연계파일로 내보낸다. */
	public BatchResult exportFile(String stdDt, OutputStream out) throws Exception {
		BatchResult result = new BatchResult("CbIvrFlow.exportFile");
		CbIvrFlowIfRecord record = new CbIvrFlowIfRecord();
		record.write(cbIvrFlowProcService.retrieveForExport(stdDt), stdDt, out);
		result.success(record.getTotalCnt());
		LOGGER.info(result.toString());
		return result;
	}

	/** 받은 연계파일을 등록한다. 한 건이 잘못돼도 나머지는 계속 등록한다. */
	public BatchResult importFile(InputStream in) throws Exception {
		BatchResult result = new BatchResult("CbIvrFlow.importFile");
		for (CbIvrFlowVO vo : new CbIvrFlowIfRecord().read(in)) {
			try {
				vo.setRegId(BATCH_USER_ID);
				vo.setUpdId(BATCH_USER_ID);
				cbIvrFlowService.insertCbIvrFlow(vo);
				result.success();
			} catch (BizRuleException e) {
				result.fail(vo.getIvrFlowNo(), e.getMessage());
			} catch (DataAccessException e) {
				LOGGER.error("[ARS시나리오] 등록 실패 {}", vo.getIvrFlowNo(), e);
				result.fail(vo.getIvrFlowNo(), "DB 오류");
			}
		}
		LOGGER.info(result.toString());
		return result;
	}
}
