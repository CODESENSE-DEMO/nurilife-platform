package kr.co.nurilife.fis.tx.batch;

import java.io.InputStream;
import java.io.OutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.fis.tx.service.TxWithholdingFlow;
import kr.co.nurilife.fis.tx.service.TxWithholdingIfRecord;
import kr.co.nurilife.fis.tx.service.TxWithholdingProcService;
import kr.co.nurilife.fis.tx.service.TxWithholdingService;
import kr.co.nurilife.fis.tx.service.TxWithholdingVO;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.vo.LoginVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Component;

/**
 * @Class Name : TxWithholdingBatchJob.java
 * @Description : 원천세 배치 (기한점검/연계/집계)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.11     권혁진         최초생성
 *
 * @author 누리생명 회계·결산시스템 개발팀 (권혁진)
 * @since 2012.04.11
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Component("txWithholdingBatchJob")
public class TxWithholdingBatchJob {

	private static final Logger LOGGER = LoggerFactory.getLogger(TxWithholdingBatchJob.class);

	private static final String BATCH_USER_ID = "BATCH";

	@Resource(name = "txWithholdingService")
	private TxWithholdingService txWithholdingService;

	@Resource(name = "txWithholdingProcService")
	private TxWithholdingProcService txWithholdingProcService;

	/** 기한이 지난 미처리 건을 찾아 로그로 남긴다. */
	public BatchResult checkOverdue(String stdDt) throws Exception {
		BatchResult result = new BatchResult("TxWithholding.checkOverdue");
		for (TxWithholdingVO vo : txWithholdingProcService.retrieveOverdue(stdDt)) {
			LOGGER.warn("[원천세] 기한경과 {} 상태={} 기준일={}", vo.getWithholdNo(), TxWithholdingFlow.RULE.stateName(vo.getStatCd()), vo.getReportDt());
			result.success();
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 기준일 자료를 연계파일로 내보낸다. */
	public BatchResult exportFile(String stdDt, OutputStream out) throws Exception {
		BatchResult result = new BatchResult("TxWithholding.exportFile");
		TxWithholdingIfRecord record = new TxWithholdingIfRecord();
		record.write(txWithholdingProcService.retrieveForExport(stdDt), stdDt, out);
		result.success(record.getTotalCnt());
		LOGGER.info(result.toString());
		return result;
	}

	/** 받은 연계파일을 등록한다. 한 건이 잘못돼도 나머지는 계속 등록한다. */
	public BatchResult importFile(InputStream in) throws Exception {
		BatchResult result = new BatchResult("TxWithholding.importFile");
		for (TxWithholdingVO vo : new TxWithholdingIfRecord().read(in)) {
			try {
				vo.setRegId(BATCH_USER_ID);
				vo.setUpdId(BATCH_USER_ID);
				txWithholdingService.insertTxWithholding(vo);
				result.success();
			} catch (BizRuleException e) {
				result.fail(vo.getWithholdNo(), e.getMessage());
			} catch (DataAccessException e) {
				LOGGER.error("[원천세] 등록 실패 {}", vo.getWithholdNo(), e);
				result.fail(vo.getWithholdNo(), "DB 오류");
			}
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 월마감. 기준일이 속한 달의 전월을 마감한다. */
	public BatchResult closePreviousMonth(String stdDt) throws Exception {
		BatchResult result = new BatchResult("TxWithholding.closePreviousMonth");
		String closeYm = DtUtil.addYm(stdDt.substring(0, 6), -1);
		try {
			result.success(txWithholdingProcService.closeMonth(closeYm, batchUser()));
		} catch (BizRuleException e) {
			result.fail(closeYm, e.getMessage());
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 원천 파일의 건수/금액과 대사한다. */
	public BatchResult reconcileFile(String stdDt, String srcSysCd, InputStream in) throws Exception {
		BatchResult result = new BatchResult("TxWithholding.reconcileFile");
		TxWithholdingIfRecord record = new TxWithholdingIfRecord();
		record.read(in);
		if (txWithholdingProcService.reconcile(stdDt, srcSysCd, record.getTotalCnt(), record.getTotalAmt(), batchUser())) {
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
