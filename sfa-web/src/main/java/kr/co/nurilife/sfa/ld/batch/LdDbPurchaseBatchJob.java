package kr.co.nurilife.sfa.ld.batch;

import java.io.InputStream;
import java.io.OutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.ld.service.LdDbPurchaseFlow;
import kr.co.nurilife.sfa.ld.service.LdDbPurchaseIfRecord;
import kr.co.nurilife.sfa.ld.service.LdDbPurchaseProcService;
import kr.co.nurilife.sfa.ld.service.LdDbPurchaseService;
import kr.co.nurilife.sfa.ld.service.LdDbPurchaseVO;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.vo.LoginVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Component;

/**
 * @Class Name : LdDbPurchaseBatchJob.java
 * @Description : DB구매 배치 (기한점검/연계/집계)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.05     조은비         최초생성
 * @ 2018.10.15     장혜린         CSR-2018-0458 화면 항목 변경
 * @ 2019.02.16     이정민         CSR-2019-0895 예외처리 보완
 *
 * @author 누리생명 영업지원시스템 개발팀 (조은비)
 * @since 2015.07.05
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Component("ldDbPurchaseBatchJob")
public class LdDbPurchaseBatchJob {

	private static final Logger LOGGER = LoggerFactory.getLogger(LdDbPurchaseBatchJob.class);

	private static final String BATCH_USER_ID = "BATCH";

	@Resource(name = "ldDbPurchaseService")
	private LdDbPurchaseService ldDbPurchaseService;

	@Resource(name = "ldDbPurchaseProcService")
	private LdDbPurchaseProcService ldDbPurchaseProcService;

	/** 기한이 지난 미처리 건을 찾아 로그로 남긴다. */
	public BatchResult checkOverdue(String stdDt) throws Exception {
		BatchResult result = new BatchResult("LdDbPurchase.checkOverdue");
		for (LdDbPurchaseVO vo : ldDbPurchaseProcService.retrieveOverdue(stdDt)) {
			LOGGER.warn("[DB구매] 기한경과 {} 상태={} 기준일={}", vo.getPurchaseNo(), LdDbPurchaseFlow.RULE.stateName(vo.getStatCd()), vo.getPurchaseDt());
			result.success();
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 기준일 자료를 연계파일로 내보낸다. */
	public BatchResult exportFile(String stdDt, OutputStream out) throws Exception {
		BatchResult result = new BatchResult("LdDbPurchase.exportFile");
		LdDbPurchaseIfRecord record = new LdDbPurchaseIfRecord();
		record.write(ldDbPurchaseProcService.retrieveForExport(stdDt), stdDt, out);
		result.success(record.getTotalCnt());
		LOGGER.info(result.toString());
		return result;
	}

	/** 받은 연계파일을 등록한다. 한 건이 잘못돼도 나머지는 계속 등록한다. */
	public BatchResult importFile(InputStream in) throws Exception {
		BatchResult result = new BatchResult("LdDbPurchase.importFile");
		for (LdDbPurchaseVO vo : new LdDbPurchaseIfRecord().read(in)) {
			try {
				vo.setRegId(BATCH_USER_ID);
				vo.setUpdId(BATCH_USER_ID);
				ldDbPurchaseService.registLdDbPurchase(vo);
				result.success();
			} catch (BizRuleException e) {
				result.fail(vo.getPurchaseNo(), e.getMessage());
			} catch (DataAccessException e) {
				LOGGER.error("[DB구매] 등록 실패 {}", vo.getPurchaseNo(), e);
				result.fail(vo.getPurchaseNo(), "DB 오류");
			}
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 원천 파일의 건수/금액과 대사한다. */
	public BatchResult reconcileFile(String stdDt, String srcSysCd, InputStream in) throws Exception {
		BatchResult result = new BatchResult("LdDbPurchase.reconcileFile");
		LdDbPurchaseIfRecord record = new LdDbPurchaseIfRecord();
		record.read(in);
		if (ldDbPurchaseProcService.reconcile(stdDt, srcSysCd, record.getTotalCnt(), record.getTotalAmt(), batchUser())) {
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
