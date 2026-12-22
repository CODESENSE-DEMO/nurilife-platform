package kr.co.nurilife.fis.tx.batch;

import java.io.InputStream;
import java.io.OutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.fis.tx.service.TxVatReportFlow;
import kr.co.nurilife.fis.tx.service.TxVatReportIfRecord;
import kr.co.nurilife.fis.tx.service.TxVatReportProcService;
import kr.co.nurilife.fis.tx.service.TxVatReportService;
import kr.co.nurilife.fis.tx.service.TxVatReportVO;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Component;

/**
 * @Class Name : TxVatReportBatchJob.java
 * @Description : 부가세신고 배치 (기한점검/연계/집계)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.25     장혜린         최초생성
 * @ 2021.11.03     권혁진         CSR-2021-0757 신규 상품 대응
 * @ 2023.02.13     한승우         CSR-2023-0834 상품 개정 반영
 * @ 2023.12.23     윤태식         CSR-2023-0665 개인정보 마스킹 적용
 *
 * @author 누리생명 회계·결산시스템 개발팀 (장혜린)
 * @since 2012.04.25
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Component("txVatReportBatchJob")
public class TxVatReportBatchJob {

	private static final Logger LOGGER = LoggerFactory.getLogger(TxVatReportBatchJob.class);

	private static final String BATCH_USER_ID = "BATCH";

	@Resource(name = "txVatReportService")
	private TxVatReportService txVatReportService;

	@Resource(name = "txVatReportProcService")
	private TxVatReportProcService txVatReportProcService;

	/** 기한이 지난 미처리 건을 찾아 로그로 남긴다. */
	public BatchResult checkOverdue(String stdDt) throws Exception {
		BatchResult result = new BatchResult("TxVatReport.checkOverdue");
		for (TxVatReportVO vo : txVatReportProcService.retrieveOverdue(stdDt)) {
			LOGGER.warn("[부가세신고] 기한경과 {} 상태={} 기준일={}", vo.getVatReportNo(), TxVatReportFlow.RULE.stateName(vo.getStatCd()), vo.getReportDt());
			result.success();
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 기준일 자료를 연계파일로 내보낸다. */
	public BatchResult exportFile(String stdDt, OutputStream out) throws Exception {
		BatchResult result = new BatchResult("TxVatReport.exportFile");
		TxVatReportIfRecord record = new TxVatReportIfRecord();
		record.write(txVatReportProcService.retrieveForExport(stdDt), stdDt, out);
		result.success(record.getTotalCnt());
		LOGGER.info(result.toString());
		return result;
	}

	/** 받은 연계파일을 등록한다. 한 건이 잘못돼도 나머지는 계속 등록한다. */
	public BatchResult importFile(InputStream in) throws Exception {
		BatchResult result = new BatchResult("TxVatReport.importFile");
		for (TxVatReportVO vo : new TxVatReportIfRecord().read(in)) {
			try {
				vo.setRegId(BATCH_USER_ID);
				vo.setUpdId(BATCH_USER_ID);
				txVatReportService.insertTxVatReport(vo);
				result.success();
			} catch (BizRuleException e) {
				result.fail(vo.getVatReportNo(), e.getMessage());
			} catch (DataAccessException e) {
				LOGGER.error("[부가세신고] 등록 실패 {}", vo.getVatReportNo(), e);
				result.fail(vo.getVatReportNo(), "DB 오류");
			}
		}
		LOGGER.info(result.toString());
		return result;
	}
}
