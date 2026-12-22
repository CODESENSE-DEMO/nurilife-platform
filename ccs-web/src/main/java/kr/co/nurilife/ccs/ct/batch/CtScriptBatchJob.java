package kr.co.nurilife.ccs.ct.batch;

import java.io.InputStream;
import java.io.OutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.ct.service.CtScriptFlow;
import kr.co.nurilife.ccs.ct.service.CtScriptIfRecord;
import kr.co.nurilife.ccs.ct.service.CtScriptProcService;
import kr.co.nurilife.ccs.ct.service.CtScriptService;
import kr.co.nurilife.ccs.ct.service.CtScriptVO;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Component;

/**
 * @Class Name : CtScriptBatchJob.java
 * @Description : 상담스크립트 배치 (기한점검/연계/집계)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.12     서준호         최초생성
 * @ 2018.12.11     임재현         CSR-2018-0393 검색조건 기본값 변경
 * @ 2024.07.14     조은비         CSR-2024-0893 불필요 로그 정리
 *
 * @author 누리생명 콜센터시스템 개발팀 (서준호)
 * @since 2013.09.12
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Component("ctScriptBatchJob")
public class CtScriptBatchJob {

	private static final Logger LOGGER = LoggerFactory.getLogger(CtScriptBatchJob.class);

	private static final String BATCH_USER_ID = "BATCH";

	@Resource(name = "ctScriptService")
	private CtScriptService ctScriptService;

	@Resource(name = "ctScriptProcService")
	private CtScriptProcService ctScriptProcService;

	/** 기한이 지난 미처리 건을 찾아 로그로 남긴다. */
	public BatchResult checkOverdue(String stdDt) throws Exception {
		BatchResult result = new BatchResult("CtScript.checkOverdue");
		for (CtScriptVO vo : ctScriptProcService.retrieveOverdue(stdDt)) {
			LOGGER.warn("[상담스크립트] 기한경과 {} 상태={} 기준일={}", vo.getScriptNo(), CtScriptFlow.RULE.stateName(vo.getStatCd()), vo.getApplyStartDt());
			result.success();
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 기준일 자료를 연계파일로 내보낸다. */
	public BatchResult exportFile(String stdDt, OutputStream out) throws Exception {
		BatchResult result = new BatchResult("CtScript.exportFile");
		CtScriptIfRecord record = new CtScriptIfRecord();
		record.write(ctScriptProcService.retrieveForExport(stdDt), stdDt, out);
		result.success(record.getTotalCnt());
		LOGGER.info(result.toString());
		return result;
	}

	/** 받은 연계파일을 등록한다. 한 건이 잘못돼도 나머지는 계속 등록한다. */
	public BatchResult importFile(InputStream in) throws Exception {
		BatchResult result = new BatchResult("CtScript.importFile");
		for (CtScriptVO vo : new CtScriptIfRecord().read(in)) {
			try {
				vo.setRegId(BATCH_USER_ID);
				vo.setUpdId(BATCH_USER_ID);
				ctScriptService.insertCtScript(vo);
				result.success();
			} catch (BizRuleException e) {
				result.fail(vo.getScriptNo(), e.getMessage());
			} catch (DataAccessException e) {
				LOGGER.error("[상담스크립트] 등록 실패 {}", vo.getScriptNo(), e);
				result.fail(vo.getScriptNo(), "DB 오류");
			}
		}
		LOGGER.info(result.toString());
		return result;
	}
}
