package kr.co.nurilife.sfa.ld.batch;

import java.io.InputStream;
import java.io.OutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.ld.service.LdReferralFlow;
import kr.co.nurilife.sfa.ld.service.LdReferralIfRecord;
import kr.co.nurilife.sfa.ld.service.LdReferralProcService;
import kr.co.nurilife.sfa.ld.service.LdReferralService;
import kr.co.nurilife.sfa.ld.service.LdReferralVO;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.DtUtil;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Component;

/**
 * @Class Name : LdReferralBatchJob.java
 * @Description : 소개 배치 (기한점검/연계/집계)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.07     강민호         최초생성
 *
 * @author 누리생명 영업지원시스템 개발팀 (강민호)
 * @since 2015.07.07
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Component("ldReferralBatchJob")
public class LdReferralBatchJob {

	private static final Logger LOGGER = LoggerFactory.getLogger(LdReferralBatchJob.class);

	private static final String BATCH_USER_ID = "BATCH";

	@Resource(name = "ldReferralService")
	private LdReferralService ldReferralService;

	@Resource(name = "ldReferralProcService")
	private LdReferralProcService ldReferralProcService;

	/** 기한이 지난 미처리 건을 찾아 로그로 남긴다. */
	public BatchResult checkOverdue(String stdDt) throws Exception {
		BatchResult result = new BatchResult("LdReferral.checkOverdue");
		for (LdReferralVO vo : ldReferralProcService.retrieveOverdue(stdDt)) {
			LOGGER.warn("[소개] 기한경과 {} 상태={} 기준일={}", vo.getReferNo(), LdReferralFlow.RULE.stateName(vo.getStatCd()), vo.getReferDt());
			result.success();
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 기준일 자료를 연계파일로 내보낸다. */
	public BatchResult exportFile(String stdDt, OutputStream out) throws Exception {
		BatchResult result = new BatchResult("LdReferral.exportFile");
		LdReferralIfRecord record = new LdReferralIfRecord();
		record.write(ldReferralProcService.retrieveForExport(stdDt), stdDt, out);
		result.success(record.getTotalCnt());
		LOGGER.info(result.toString());
		return result;
	}

	/** 받은 연계파일을 등록한다. 한 건이 잘못돼도 나머지는 계속 등록한다. */
	public BatchResult importFile(InputStream in) throws Exception {
		BatchResult result = new BatchResult("LdReferral.importFile");
		for (LdReferralVO vo : new LdReferralIfRecord().read(in)) {
			try {
				vo.setRegId(BATCH_USER_ID);
				vo.setUpdId(BATCH_USER_ID);
				ldReferralService.registLdReferral(vo);
				result.success();
			} catch (BizRuleException e) {
				result.fail(vo.getReferNo(), e.getMessage());
			} catch (DataAccessException e) {
				LOGGER.error("[소개] 등록 실패 {}", vo.getReferNo(), e);
				result.fail(vo.getReferNo(), "DB 오류");
			}
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 일집계. 전일 마감이 늦게 끝나는 경우를 위해 전일분도 다시 만든다. */
	public BatchResult summarize(String stdDt) throws Exception {
		BatchResult result = new BatchResult("LdReferral.summarize");
		String jobRunNo = "S" + DtUtil.now();
		result.success(ldReferralProcService.summarizeDaily(DtUtil.addDays(stdDt, -1), jobRunNo));
		result.success(ldReferralProcService.summarizeDaily(stdDt, jobRunNo));
		LOGGER.info(result.toString());
		return result;
	}
}
