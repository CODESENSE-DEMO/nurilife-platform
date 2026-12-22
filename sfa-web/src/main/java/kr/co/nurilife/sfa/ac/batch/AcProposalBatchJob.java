package kr.co.nurilife.sfa.ac.batch;

import java.io.InputStream;
import java.io.OutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.ac.service.AcProposalFlow;
import kr.co.nurilife.sfa.ac.service.AcProposalIfRecord;
import kr.co.nurilife.sfa.ac.service.AcProposalProcService;
import kr.co.nurilife.sfa.ac.service.AcProposalService;
import kr.co.nurilife.sfa.ac.service.AcProposalVO;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Component;

/**
 * @Class Name : AcProposalBatchJob.java
 * @Description : 가입설계 배치 (기한점검/연계/집계)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.26     임재현         최초생성
 * @ 2022.03.07     강민호         CSR-2022-0479 검색조건 기본값 변경
 * @ 2022.11.05     신미경         CSR-2022-0293 신규 상품 대응
 * @ 2023.01.04     한승우         CSR-2023-0299 예외처리 보완
 *
 * @author 누리생명 영업지원시스템 개발팀 (임재현)
 * @since 2015.07.26
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Component("acProposalBatchJob")
public class AcProposalBatchJob {

	private static final Logger LOGGER = LoggerFactory.getLogger(AcProposalBatchJob.class);

	private static final String BATCH_USER_ID = "BATCH";

	@Resource(name = "acProposalService")
	private AcProposalService acProposalService;

	@Resource(name = "acProposalProcService")
	private AcProposalProcService acProposalProcService;

	/** 기한이 지난 미처리 건을 찾아 로그로 남긴다. */
	public BatchResult checkOverdue(String stdDt) throws Exception {
		BatchResult result = new BatchResult("AcProposal.checkOverdue");
		for (AcProposalVO vo : acProposalProcService.retrieveOverdue(stdDt)) {
			LOGGER.warn("[가입설계] 기한경과 {} 상태={} 기준일={}", vo.getProposalNo(), AcProposalFlow.RULE.stateName(vo.getStatCd()), vo.getProposalDt());
			result.success();
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 기준일 자료를 연계파일로 내보낸다. */
	public BatchResult exportFile(String stdDt, OutputStream out) throws Exception {
		BatchResult result = new BatchResult("AcProposal.exportFile");
		AcProposalIfRecord record = new AcProposalIfRecord();
		record.write(acProposalProcService.retrieveForExport(stdDt), stdDt, out);
		result.success(record.getTotalCnt());
		LOGGER.info(result.toString());
		return result;
	}

	/** 받은 연계파일을 등록한다. 한 건이 잘못돼도 나머지는 계속 등록한다. */
	public BatchResult importFile(InputStream in) throws Exception {
		BatchResult result = new BatchResult("AcProposal.importFile");
		for (AcProposalVO vo : new AcProposalIfRecord().read(in)) {
			try {
				vo.setRegId(BATCH_USER_ID);
				vo.setUpdId(BATCH_USER_ID);
				acProposalService.registAcProposal(vo);
				result.success();
			} catch (BizRuleException e) {
				result.fail(vo.getProposalNo(), e.getMessage());
			} catch (DataAccessException e) {
				LOGGER.error("[가입설계] 등록 실패 {}", vo.getProposalNo(), e);
				result.fail(vo.getProposalNo(), "DB 오류");
			}
		}
		LOGGER.info(result.toString());
		return result;
	}
}
