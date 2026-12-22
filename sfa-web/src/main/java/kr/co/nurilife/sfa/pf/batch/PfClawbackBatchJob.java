package kr.co.nurilife.sfa.pf.batch;

import java.io.InputStream;
import java.io.OutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.pf.service.PfClawbackFlow;
import kr.co.nurilife.sfa.pf.service.PfClawbackIfRecord;
import kr.co.nurilife.sfa.pf.service.PfClawbackProcService;
import kr.co.nurilife.sfa.pf.service.PfClawbackService;
import kr.co.nurilife.sfa.pf.service.PfClawbackVO;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.vo.LoginVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Component;

/**
 * @Class Name : PfClawbackBatchJob.java
 * @Description : 환수 배치 (기한점검/연계/집계)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.22     서준호         최초생성
 * @ 2020.11.23     장혜린         CSR-2020-0878 조회조건 추가
 * @ 2023.10.05     최동욱         CSR-2023-0880 운영 오류 수정
 *
 * @author 누리생명 영업지원시스템 개발팀 (서준호)
 * @since 2015.07.22
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Component("pfClawbackBatchJob")
public class PfClawbackBatchJob {

	private static final Logger LOGGER = LoggerFactory.getLogger(PfClawbackBatchJob.class);

	private static final String BATCH_USER_ID = "BATCH";

	@Resource(name = "pfClawbackService")
	private PfClawbackService pfClawbackService;

	@Resource(name = "pfClawbackProcService")
	private PfClawbackProcService pfClawbackProcService;

	/** 기한이 지난 미처리 건을 찾아 로그로 남긴다. */
	public BatchResult checkOverdue(String stdDt) throws Exception {
		BatchResult result = new BatchResult("PfClawback.checkOverdue");
		for (PfClawbackVO vo : pfClawbackProcService.retrieveOverdue(stdDt)) {
			LOGGER.warn("[환수] 기한경과 {} 상태={} 기준일={}", vo.getClawbackNo(), PfClawbackFlow.RULE.stateName(vo.getStatCd()), vo.getOccurDt());
			result.success();
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 기준일 자료를 연계파일로 내보낸다. */
	public BatchResult exportFile(String stdDt, OutputStream out) throws Exception {
		BatchResult result = new BatchResult("PfClawback.exportFile");
		PfClawbackIfRecord record = new PfClawbackIfRecord();
		record.write(pfClawbackProcService.retrieveForExport(stdDt), stdDt, out);
		result.success(record.getTotalCnt());
		LOGGER.info(result.toString());
		return result;
	}

	/** 받은 연계파일을 등록한다. 한 건이 잘못돼도 나머지는 계속 등록한다. */
	public BatchResult importFile(InputStream in) throws Exception {
		BatchResult result = new BatchResult("PfClawback.importFile");
		for (PfClawbackVO vo : new PfClawbackIfRecord().read(in)) {
			try {
				vo.setRegId(BATCH_USER_ID);
				vo.setUpdId(BATCH_USER_ID);
				pfClawbackService.registPfClawback(vo);
				result.success();
			} catch (BizRuleException e) {
				result.fail(vo.getClawbackNo(), e.getMessage());
			} catch (DataAccessException e) {
				LOGGER.error("[환수] 등록 실패 {}", vo.getClawbackNo(), e);
				result.fail(vo.getClawbackNo(), "DB 오류");
			}
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 원천 파일의 건수/금액과 대사한다. */
	public BatchResult reconcileFile(String stdDt, String srcSysCd, InputStream in) throws Exception {
		BatchResult result = new BatchResult("PfClawback.reconcileFile");
		PfClawbackIfRecord record = new PfClawbackIfRecord();
		record.read(in);
		if (pfClawbackProcService.reconcile(stdDt, srcSysCd, record.getTotalCnt(), record.getTotalAmt(), batchUser())) {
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
