package kr.co.nurilife.ccs.vc.batch;

import java.io.InputStream;
import java.io.OutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.vc.service.VcVocOpinionFlow;
import kr.co.nurilife.ccs.vc.service.VcVocOpinionIfRecord;
import kr.co.nurilife.ccs.vc.service.VcVocOpinionProcService;
import kr.co.nurilife.ccs.vc.service.VcVocOpinionService;
import kr.co.nurilife.ccs.vc.service.VcVocOpinionVO;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.DtUtil;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Component;

/**
 * @Class Name : VcVocOpinionBatchJob.java
 * @Description : 고객의소리 배치 (기한점검/연계/집계)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.22     윤태식         최초생성
 * @ 2018.04.09     오지은         CSR-2018-0530 불필요 로그 정리
 * @ 2023.10.18     강민호         CSR-2023-0827 컬럼 추가에 따른 수정
 *
 * @author 누리생명 콜센터시스템 개발팀 (윤태식)
 * @since 2013.09.22
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Component("vcVocOpinionBatchJob")
public class VcVocOpinionBatchJob {

	private static final Logger LOGGER = LoggerFactory.getLogger(VcVocOpinionBatchJob.class);

	private static final String BATCH_USER_ID = "BATCH";

	@Resource(name = "vcVocOpinionService")
	private VcVocOpinionService vcVocOpinionService;

	@Resource(name = "vcVocOpinionProcService")
	private VcVocOpinionProcService vcVocOpinionProcService;

	/** 기한이 지난 미처리 건을 찾아 로그로 남긴다. */
	public BatchResult checkOverdue(String stdDt) throws Exception {
		BatchResult result = new BatchResult("VcVocOpinion.checkOverdue");
		for (VcVocOpinionVO vo : vcVocOpinionProcService.retrieveOverdue(stdDt)) {
			LOGGER.warn("[고객의소리] 기한경과 {} 상태={} 기준일={}", vo.getVocNo(), VcVocOpinionFlow.RULE.stateName(vo.getStatCd()), vo.getReceiveDt());
			result.success();
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 기준일 자료를 연계파일로 내보낸다. */
	public BatchResult exportFile(String stdDt, OutputStream out) throws Exception {
		BatchResult result = new BatchResult("VcVocOpinion.exportFile");
		VcVocOpinionIfRecord record = new VcVocOpinionIfRecord();
		record.write(vcVocOpinionProcService.retrieveForExport(stdDt), stdDt, out);
		result.success(record.getTotalCnt());
		LOGGER.info(result.toString());
		return result;
	}

	/** 받은 연계파일을 등록한다. 한 건이 잘못돼도 나머지는 계속 등록한다. */
	public BatchResult importFile(InputStream in) throws Exception {
		BatchResult result = new BatchResult("VcVocOpinion.importFile");
		for (VcVocOpinionVO vo : new VcVocOpinionIfRecord().read(in)) {
			try {
				vo.setRegId(BATCH_USER_ID);
				vo.setUpdId(BATCH_USER_ID);
				vcVocOpinionService.insertVcVocOpinion(vo);
				result.success();
			} catch (BizRuleException e) {
				result.fail(vo.getVocNo(), e.getMessage());
			} catch (DataAccessException e) {
				LOGGER.error("[고객의소리] 등록 실패 {}", vo.getVocNo(), e);
				result.fail(vo.getVocNo(), "DB 오류");
			}
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 일집계. 전일 마감이 늦게 끝나는 경우를 위해 전일분도 다시 만든다. */
	public BatchResult summarize(String stdDt) throws Exception {
		BatchResult result = new BatchResult("VcVocOpinion.summarize");
		String jobRunNo = "S" + DtUtil.now();
		result.success(vcVocOpinionProcService.summarizeDaily(DtUtil.addDays(stdDt, -1), jobRunNo));
		result.success(vcVocOpinionProcService.summarizeDaily(stdDt, jobRunNo));
		LOGGER.info(result.toString());
		return result;
	}
}
