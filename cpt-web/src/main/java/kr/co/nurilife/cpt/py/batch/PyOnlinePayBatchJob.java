package kr.co.nurilife.cpt.py.batch;

import java.io.InputStream;
import java.io.OutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.py.service.PyOnlinePayFlow;
import kr.co.nurilife.cpt.py.service.PyOnlinePayIfRecord;
import kr.co.nurilife.cpt.py.service.PyOnlinePayProcService;
import kr.co.nurilife.cpt.py.service.PyOnlinePayService;
import kr.co.nurilife.cpt.py.service.PyOnlinePayVO;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.vo.LoginVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Component;

/**
 * @Class Name : PyOnlinePayBatchJob.java
 * @Description : 온라인납입 배치 (기한점검/연계/집계)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.03     이정민         최초생성
 * @ 2022.09.15     박지영         CSR-2022-0320 신규 상품 대응
 * @ 2024.09.15     정수진         CSR-2024-0270 금감원 지적사항 반영
 *
 * @author 누리생명 고객포털 개발팀 (이정민)
 * @since 2018.03.03
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Component("pyOnlinePayBatchJob")
public class PyOnlinePayBatchJob {

	private static final Logger LOGGER = LoggerFactory.getLogger(PyOnlinePayBatchJob.class);

	private static final String BATCH_USER_ID = "BATCH";

	@Resource(name = "pyOnlinePayService")
	private PyOnlinePayService pyOnlinePayService;

	@Resource(name = "pyOnlinePayProcService")
	private PyOnlinePayProcService pyOnlinePayProcService;

	/** 기한이 지난 미처리 건을 찾아 로그로 남긴다. */
	public BatchResult checkOverdue(String stdDt) throws Exception {
		BatchResult result = new BatchResult("PyOnlinePay.checkOverdue");
		for (PyOnlinePayVO vo : pyOnlinePayProcService.retrieveOverdue(stdDt)) {
			LOGGER.warn("[온라인납입] 기한경과 {} 상태={} 기준일={}", vo.getOnlinePayNo(), PyOnlinePayFlow.RULE.stateName(vo.getStatCd()), vo.getPayDt());
			result.success();
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 기준일 자료를 연계파일로 내보낸다. */
	public BatchResult exportFile(String stdDt, OutputStream out) throws Exception {
		BatchResult result = new BatchResult("PyOnlinePay.exportFile");
		PyOnlinePayIfRecord record = new PyOnlinePayIfRecord();
		record.write(pyOnlinePayProcService.retrieveForExport(stdDt), stdDt, out);
		result.success(record.getTotalCnt());
		LOGGER.info(result.toString());
		return result;
	}

	/** 받은 연계파일을 등록한다. 한 건이 잘못돼도 나머지는 계속 등록한다. */
	public BatchResult importFile(InputStream in) throws Exception {
		BatchResult result = new BatchResult("PyOnlinePay.importFile");
		for (PyOnlinePayVO vo : new PyOnlinePayIfRecord().read(in)) {
			try {
				vo.setRegId(BATCH_USER_ID);
				vo.setUpdId(BATCH_USER_ID);
				pyOnlinePayService.registPyOnlinePay(vo);
				result.success();
			} catch (BizRuleException e) {
				result.fail(vo.getOnlinePayNo(), e.getMessage());
			} catch (DataAccessException e) {
				LOGGER.error("[온라인납입] 등록 실패 {}", vo.getOnlinePayNo(), e);
				result.fail(vo.getOnlinePayNo(), "DB 오류");
			}
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 일집계. 전일 마감이 늦게 끝나는 경우를 위해 전일분도 다시 만든다. */
	public BatchResult summarize(String stdDt) throws Exception {
		BatchResult result = new BatchResult("PyOnlinePay.summarize");
		String jobRunNo = "S" + DtUtil.now();
		result.success(pyOnlinePayProcService.summarizeDaily(DtUtil.addDays(stdDt, -1), jobRunNo));
		result.success(pyOnlinePayProcService.summarizeDaily(stdDt, jobRunNo));
		LOGGER.info(result.toString());
		return result;
	}

	/** 원천 파일의 건수/금액과 대사한다. */
	public BatchResult reconcileFile(String stdDt, String srcSysCd, InputStream in) throws Exception {
		BatchResult result = new BatchResult("PyOnlinePay.reconcileFile");
		PyOnlinePayIfRecord record = new PyOnlinePayIfRecord();
		record.read(in);
		if (pyOnlinePayProcService.reconcile(stdDt, srcSysCd, record.getTotalCnt(), record.getTotalAmt(), batchUser())) {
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
