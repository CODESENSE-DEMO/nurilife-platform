package kr.co.nurilife.cpt.sc.batch;

import java.io.InputStream;
import java.io.OutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.sc.service.ScFraudAlertFlow;
import kr.co.nurilife.cpt.sc.service.ScFraudAlertIfRecord;
import kr.co.nurilife.cpt.sc.service.ScFraudAlertProcService;
import kr.co.nurilife.cpt.sc.service.ScFraudAlertService;
import kr.co.nurilife.cpt.sc.service.ScFraudAlertVO;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Component;

/**
 * @Class Name : ScFraudAlertBatchJob.java
 * @Description : 이상거래탐지 배치 (기한점검/연계/집계)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.02     강민호         최초생성
 * @ 2021.12.16     장혜린         CSR-2021-0231 차세대 전환 대응
 * @ 2024.10.15     한승우         CSR-2024-0518 상품 개정 반영
 *
 * @author 누리생명 고객포털 개발팀 (강민호)
 * @since 2018.03.02
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Component("scFraudAlertBatchJob")
public class ScFraudAlertBatchJob {

	private static final Logger LOGGER = LoggerFactory.getLogger(ScFraudAlertBatchJob.class);

	private static final String BATCH_USER_ID = "BATCH";

	@Resource(name = "scFraudAlertService")
	private ScFraudAlertService scFraudAlertService;

	@Resource(name = "scFraudAlertProcService")
	private ScFraudAlertProcService scFraudAlertProcService;

	/** 기한이 지난 미처리 건을 찾아 로그로 남긴다. */
	public BatchResult checkOverdue(String stdDt) throws Exception {
		BatchResult result = new BatchResult("ScFraudAlert.checkOverdue");
		for (ScFraudAlertVO vo : scFraudAlertProcService.retrieveOverdue(stdDt)) {
			LOGGER.warn("[이상거래탐지] 기한경과 {} 상태={} 기준일={}", vo.getAlertNo(), ScFraudAlertFlow.RULE.stateName(vo.getStatCd()), vo.getDetectDt());
			result.success();
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 기준일 자료를 연계파일로 내보낸다. */
	public BatchResult exportFile(String stdDt, OutputStream out) throws Exception {
		BatchResult result = new BatchResult("ScFraudAlert.exportFile");
		ScFraudAlertIfRecord record = new ScFraudAlertIfRecord();
		record.write(scFraudAlertProcService.retrieveForExport(stdDt), stdDt, out);
		result.success(record.getTotalCnt());
		LOGGER.info(result.toString());
		return result;
	}

	/** 받은 연계파일을 등록한다. 한 건이 잘못돼도 나머지는 계속 등록한다. */
	public BatchResult importFile(InputStream in) throws Exception {
		BatchResult result = new BatchResult("ScFraudAlert.importFile");
		for (ScFraudAlertVO vo : new ScFraudAlertIfRecord().read(in)) {
			try {
				vo.setRegId(BATCH_USER_ID);
				vo.setUpdId(BATCH_USER_ID);
				scFraudAlertService.registScFraudAlert(vo);
				result.success();
			} catch (BizRuleException e) {
				result.fail(vo.getAlertNo(), e.getMessage());
			} catch (DataAccessException e) {
				LOGGER.error("[이상거래탐지] 등록 실패 {}", vo.getAlertNo(), e);
				result.fail(vo.getAlertNo(), "DB 오류");
			}
		}
		LOGGER.info(result.toString());
		return result;
	}
}
