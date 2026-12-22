package kr.co.nurilife.fis.ap.batch;

import java.io.InputStream;
import java.io.OutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.fis.ap.service.ApTransferFileFlow;
import kr.co.nurilife.fis.ap.service.ApTransferFileIfRecord;
import kr.co.nurilife.fis.ap.service.ApTransferFileProcService;
import kr.co.nurilife.fis.ap.service.ApTransferFileService;
import kr.co.nurilife.fis.ap.service.ApTransferFileVO;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.vo.LoginVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Component;

/**
 * @Class Name : ApTransferFileBatchJob.java
 * @Description : 이체파일 배치 (기한점검/연계/집계)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.14     정수진         최초생성
 * @ 2024.06.13     서준호         CSR-2024-0715 화면 항목 변경
 *
 * @author 누리생명 회계·결산시스템 개발팀 (정수진)
 * @since 2012.04.14
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Component("apTransferFileBatchJob")
public class ApTransferFileBatchJob {

	private static final Logger LOGGER = LoggerFactory.getLogger(ApTransferFileBatchJob.class);

	private static final String BATCH_USER_ID = "BATCH";

	@Resource(name = "apTransferFileService")
	private ApTransferFileService apTransferFileService;

	@Resource(name = "apTransferFileProcService")
	private ApTransferFileProcService apTransferFileProcService;

	/** 기한이 지난 미처리 건을 찾아 로그로 남긴다. */
	public BatchResult checkOverdue(String stdDt) throws Exception {
		BatchResult result = new BatchResult("ApTransferFile.checkOverdue");
		for (ApTransferFileVO vo : apTransferFileProcService.retrieveOverdue(stdDt)) {
			LOGGER.warn("[이체파일] 기한경과 {} 상태={} 기준일={}", vo.getTransferNo(), ApTransferFileFlow.RULE.stateName(vo.getStatCd()), vo.getTransferDt());
			result.success();
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 기준일 자료를 연계파일로 내보낸다. */
	public BatchResult exportFile(String stdDt, OutputStream out) throws Exception {
		BatchResult result = new BatchResult("ApTransferFile.exportFile");
		ApTransferFileIfRecord record = new ApTransferFileIfRecord();
		record.write(apTransferFileProcService.retrieveForExport(stdDt), stdDt, out);
		result.success(record.getTotalCnt());
		LOGGER.info(result.toString());
		return result;
	}

	/** 받은 연계파일을 등록한다. 한 건이 잘못돼도 나머지는 계속 등록한다. */
	public BatchResult importFile(InputStream in) throws Exception {
		BatchResult result = new BatchResult("ApTransferFile.importFile");
		for (ApTransferFileVO vo : new ApTransferFileIfRecord().read(in)) {
			try {
				vo.setRegId(BATCH_USER_ID);
				vo.setUpdId(BATCH_USER_ID);
				apTransferFileService.insertApTransferFile(vo);
				result.success();
			} catch (BizRuleException e) {
				result.fail(vo.getTransferNo(), e.getMessage());
			} catch (DataAccessException e) {
				LOGGER.error("[이체파일] 등록 실패 {}", vo.getTransferNo(), e);
				result.fail(vo.getTransferNo(), "DB 오류");
			}
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 원천 파일의 건수/금액과 대사한다. */
	public BatchResult reconcileFile(String stdDt, String srcSysCd, InputStream in) throws Exception {
		BatchResult result = new BatchResult("ApTransferFile.reconcileFile");
		ApTransferFileIfRecord record = new ApTransferFileIfRecord();
		record.read(in);
		if (apTransferFileProcService.reconcile(stdDt, srcSysCd, record.getTotalCnt(), record.getTotalAmt(), batchUser())) {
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
