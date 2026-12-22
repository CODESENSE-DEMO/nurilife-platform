package kr.co.nurilife.cpt.mb.batch;

import java.io.InputStream;
import java.io.OutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.mb.service.MbTermsAgreeFlow;
import kr.co.nurilife.cpt.mb.service.MbTermsAgreeIfRecord;
import kr.co.nurilife.cpt.mb.service.MbTermsAgreeProcService;
import kr.co.nurilife.cpt.mb.service.MbTermsAgreeService;
import kr.co.nurilife.cpt.mb.service.MbTermsAgreeVO;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.DtUtil;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Component;

/**
 * @Class Name : MbTermsAgreeBatchJob.java
 * @Description : 약관동의 배치 (기한점검/연계/집계)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.22     조은비         최초생성
 * @ 2020.04.20     신미경         CSR-2020-0089 화면 항목 변경
 * @ 2020.10.14     신미경         CSR-2020-0284 성능 개선(인덱스 힌트 추가)
 * @ 2024.09.08     박지영         CSR-2024-0610 개인정보 마스킹 적용
 * @ 2024.12.11     강민호         CSR-2024-0115 컬럼 추가에 따른 수정
 *
 * @author 누리생명 고객포털 개발팀 (조은비)
 * @since 2018.03.22
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Component("mbTermsAgreeBatchJob")
public class MbTermsAgreeBatchJob {

	private static final Logger LOGGER = LoggerFactory.getLogger(MbTermsAgreeBatchJob.class);

	private static final String BATCH_USER_ID = "BATCH";

	@Resource(name = "mbTermsAgreeService")
	private MbTermsAgreeService mbTermsAgreeService;

	@Resource(name = "mbTermsAgreeProcService")
	private MbTermsAgreeProcService mbTermsAgreeProcService;

	/** 기한이 지난 미처리 건을 찾아 로그로 남긴다. */
	public BatchResult checkOverdue(String stdDt) throws Exception {
		BatchResult result = new BatchResult("MbTermsAgree.checkOverdue");
		for (MbTermsAgreeVO vo : mbTermsAgreeProcService.retrieveOverdue(stdDt)) {
			LOGGER.warn("[약관동의] 기한경과 {} 상태={} 기준일={}", vo.getAgreeNo(), MbTermsAgreeFlow.RULE.stateName(vo.getStatCd()), vo.getAgreeDt());
			result.success();
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 기준일 자료를 연계파일로 내보낸다. */
	public BatchResult exportFile(String stdDt, OutputStream out) throws Exception {
		BatchResult result = new BatchResult("MbTermsAgree.exportFile");
		MbTermsAgreeIfRecord record = new MbTermsAgreeIfRecord();
		record.write(mbTermsAgreeProcService.retrieveForExport(stdDt), stdDt, out);
		result.success(record.getTotalCnt());
		LOGGER.info(result.toString());
		return result;
	}

	/** 받은 연계파일을 등록한다. 한 건이 잘못돼도 나머지는 계속 등록한다. */
	public BatchResult importFile(InputStream in) throws Exception {
		BatchResult result = new BatchResult("MbTermsAgree.importFile");
		for (MbTermsAgreeVO vo : new MbTermsAgreeIfRecord().read(in)) {
			try {
				vo.setRegId(BATCH_USER_ID);
				vo.setUpdId(BATCH_USER_ID);
				mbTermsAgreeService.registMbTermsAgree(vo);
				result.success();
			} catch (BizRuleException e) {
				result.fail(vo.getAgreeNo(), e.getMessage());
			} catch (DataAccessException e) {
				LOGGER.error("[약관동의] 등록 실패 {}", vo.getAgreeNo(), e);
				result.fail(vo.getAgreeNo(), "DB 오류");
			}
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 일집계. 전일 마감이 늦게 끝나는 경우를 위해 전일분도 다시 만든다. */
	public BatchResult summarize(String stdDt) throws Exception {
		BatchResult result = new BatchResult("MbTermsAgree.summarize");
		String jobRunNo = "S" + DtUtil.now();
		result.success(mbTermsAgreeProcService.summarizeDaily(DtUtil.addDays(stdDt, -1), jobRunNo));
		result.success(mbTermsAgreeProcService.summarizeDaily(stdDt, jobRunNo));
		LOGGER.info(result.toString());
		return result;
	}
}
