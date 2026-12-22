package kr.co.nurilife.fis.tx.batch;

import java.io.InputStream;
import java.io.OutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.fis.tx.service.TxTaxInvoiceFlow;
import kr.co.nurilife.fis.tx.service.TxTaxInvoiceIfRecord;
import kr.co.nurilife.fis.tx.service.TxTaxInvoiceProcService;
import kr.co.nurilife.fis.tx.service.TxTaxInvoiceService;
import kr.co.nurilife.fis.tx.service.TxTaxInvoiceVO;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.vo.LoginVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Component;

/**
 * @Class Name : TxTaxInvoiceBatchJob.java
 * @Description : 세금계산서 배치 (기한점검/연계/집계)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.04     윤태식         최초생성
 * @ 2018.03.22     정수진         CSR-2018-0744 권한 체크 추가
 *
 * @author 누리생명 회계·결산시스템 개발팀 (윤태식)
 * @since 2012.04.04
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Component("txTaxInvoiceBatchJob")
public class TxTaxInvoiceBatchJob {

	private static final Logger LOGGER = LoggerFactory.getLogger(TxTaxInvoiceBatchJob.class);

	private static final String BATCH_USER_ID = "BATCH";

	@Resource(name = "txTaxInvoiceService")
	private TxTaxInvoiceService txTaxInvoiceService;

	@Resource(name = "txTaxInvoiceProcService")
	private TxTaxInvoiceProcService txTaxInvoiceProcService;

	/** 기한이 지난 미처리 건을 찾아 로그로 남긴다. */
	public BatchResult checkOverdue(String stdDt) throws Exception {
		BatchResult result = new BatchResult("TxTaxInvoice.checkOverdue");
		for (TxTaxInvoiceVO vo : txTaxInvoiceProcService.retrieveOverdue(stdDt)) {
			LOGGER.warn("[세금계산서] 기한경과 {} 상태={} 기준일={}", vo.getInvoiceNo(), TxTaxInvoiceFlow.RULE.stateName(vo.getStatCd()), vo.getWriteDt());
			result.success();
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 기준일 자료를 연계파일로 내보낸다. */
	public BatchResult exportFile(String stdDt, OutputStream out) throws Exception {
		BatchResult result = new BatchResult("TxTaxInvoice.exportFile");
		TxTaxInvoiceIfRecord record = new TxTaxInvoiceIfRecord();
		record.write(txTaxInvoiceProcService.retrieveForExport(stdDt), stdDt, out);
		result.success(record.getTotalCnt());
		LOGGER.info(result.toString());
		return result;
	}

	/** 받은 연계파일을 등록한다. 한 건이 잘못돼도 나머지는 계속 등록한다. */
	public BatchResult importFile(InputStream in) throws Exception {
		BatchResult result = new BatchResult("TxTaxInvoice.importFile");
		for (TxTaxInvoiceVO vo : new TxTaxInvoiceIfRecord().read(in)) {
			try {
				vo.setRegId(BATCH_USER_ID);
				vo.setUpdId(BATCH_USER_ID);
				txTaxInvoiceService.insertTxTaxInvoice(vo);
				result.success();
			} catch (BizRuleException e) {
				result.fail(vo.getInvoiceNo(), e.getMessage());
			} catch (DataAccessException e) {
				LOGGER.error("[세금계산서] 등록 실패 {}", vo.getInvoiceNo(), e);
				result.fail(vo.getInvoiceNo(), "DB 오류");
			}
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 원천 파일의 건수/금액과 대사한다. */
	public BatchResult reconcileFile(String stdDt, String srcSysCd, InputStream in) throws Exception {
		BatchResult result = new BatchResult("TxTaxInvoice.reconcileFile");
		TxTaxInvoiceIfRecord record = new TxTaxInvoiceIfRecord();
		record.read(in);
		if (txTaxInvoiceProcService.reconcile(stdDt, srcSysCd, record.getTotalCnt(), record.getTotalAmt(), batchUser())) {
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
