package kr.co.nurilife.dws.dm.batch;

import java.io.InputStream;
import java.io.OutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.dws.dm.service.DmDimCustomerFlow;
import kr.co.nurilife.dws.dm.service.DmDimCustomerIfRecord;
import kr.co.nurilife.dws.dm.service.DmDimCustomerProcService;
import kr.co.nurilife.dws.dm.service.DmDimCustomerService;
import kr.co.nurilife.dws.dm.service.DmDimCustomerVO;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.vo.LoginVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Component;

/**
 * @Class Name : DmDimCustomerBatchJob.java
 * @Description : 고객차원 배치 (기한점검/연계/집계)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.13     서준호         최초생성
 * @ 2019.01.07     한승우         CSR-2019-0452 성능 개선(인덱스 힌트 추가)
 * @ 2023.10.26     서준호         CSR-2023-0218 예외처리 보완
 *
 * @author 누리생명 정보계시스템 개발팀 (서준호)
 * @since 2017.01.13
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Component("dmDimCustomerBatchJob")
public class DmDimCustomerBatchJob {

	private static final Logger LOGGER = LoggerFactory.getLogger(DmDimCustomerBatchJob.class);

	private static final String BATCH_USER_ID = "BATCH";

	@Resource(name = "dmDimCustomerService")
	private DmDimCustomerService dmDimCustomerService;

	@Resource(name = "dmDimCustomerProcService")
	private DmDimCustomerProcService dmDimCustomerProcService;

	/** 기한이 지난 미처리 건을 찾아 로그로 남긴다. */
	public BatchResult checkOverdue(String stdDt) throws Exception {
		BatchResult result = new BatchResult("DmDimCustomer.checkOverdue");
		for (DmDimCustomerVO vo : dmDimCustomerProcService.retrieveOverdue(stdDt)) {
			LOGGER.warn("[고객차원] 기한경과 {} 상태={} 기준일={}", vo.getCustKey(), DmDimCustomerFlow.RULE.stateName(vo.getStatCd()), vo.getValidStartDt());
			result.success();
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 기준일 자료를 연계파일로 내보낸다. */
	public BatchResult exportFile(String stdDt, OutputStream out) throws Exception {
		BatchResult result = new BatchResult("DmDimCustomer.exportFile");
		DmDimCustomerIfRecord record = new DmDimCustomerIfRecord();
		record.write(dmDimCustomerProcService.retrieveForExport(stdDt), stdDt, out);
		result.success(record.getTotalCnt());
		LOGGER.info(result.toString());
		return result;
	}

	/** 받은 연계파일을 등록한다. 한 건이 잘못돼도 나머지는 계속 등록한다. */
	public BatchResult importFile(InputStream in) throws Exception {
		BatchResult result = new BatchResult("DmDimCustomer.importFile");
		for (DmDimCustomerVO vo : new DmDimCustomerIfRecord().read(in)) {
			try {
				vo.setRegId(BATCH_USER_ID);
				vo.setUpdId(BATCH_USER_ID);
				dmDimCustomerService.registDmDimCustomer(vo);
				result.success();
			} catch (BizRuleException e) {
				result.fail(vo.getCustKey(), e.getMessage());
			} catch (DataAccessException e) {
				LOGGER.error("[고객차원] 등록 실패 {}", vo.getCustKey(), e);
				result.fail(vo.getCustKey(), "DB 오류");
			}
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 일집계. 전일 마감이 늦게 끝나는 경우를 위해 전일분도 다시 만든다. */
	public BatchResult summarize(String stdDt) throws Exception {
		BatchResult result = new BatchResult("DmDimCustomer.summarize");
		String jobRunNo = "S" + DtUtil.now();
		result.success(dmDimCustomerProcService.summarizeDaily(DtUtil.addDays(stdDt, -1), jobRunNo));
		result.success(dmDimCustomerProcService.summarizeDaily(stdDt, jobRunNo));
		LOGGER.info(result.toString());
		return result;
	}

	/** 원천 파일의 건수/금액과 대사한다. */
	public BatchResult reconcileFile(String stdDt, String srcSysCd, InputStream in) throws Exception {
		BatchResult result = new BatchResult("DmDimCustomer.reconcileFile");
		DmDimCustomerIfRecord record = new DmDimCustomerIfRecord();
		record.read(in);
		if (dmDimCustomerProcService.reconcile(stdDt, srcSysCd, record.getTotalCnt(), record.getTotalAmt(), batchUser())) {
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
