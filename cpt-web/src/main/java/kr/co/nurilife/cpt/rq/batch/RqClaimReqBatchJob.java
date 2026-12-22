package kr.co.nurilife.cpt.rq.batch;

import java.io.InputStream;
import java.io.OutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.rq.service.RqClaimReqFlow;
import kr.co.nurilife.cpt.rq.service.RqClaimReqIfRecord;
import kr.co.nurilife.cpt.rq.service.RqClaimReqProcService;
import kr.co.nurilife.cpt.rq.service.RqClaimReqService;
import kr.co.nurilife.cpt.rq.service.RqClaimReqVO;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Component;

/**
 * @Class Name : RqClaimReqBatchJob.java
 * @Description : 보험금청구 배치 (기한점검/연계/집계)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.23     윤태식         최초생성
 *
 * @author 누리생명 고객포털 개발팀 (윤태식)
 * @since 2018.03.23
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Component("rqClaimReqBatchJob")
public class RqClaimReqBatchJob {

	private static final Logger LOGGER = LoggerFactory.getLogger(RqClaimReqBatchJob.class);

	private static final String BATCH_USER_ID = "BATCH";

	@Resource(name = "rqClaimReqService")
	private RqClaimReqService rqClaimReqService;

	@Resource(name = "rqClaimReqProcService")
	private RqClaimReqProcService rqClaimReqProcService;

	/** 기한이 지난 미처리 건을 찾아 로그로 남긴다. */
	public BatchResult checkOverdue(String stdDt) throws Exception {
		BatchResult result = new BatchResult("RqClaimReq.checkOverdue");
		for (RqClaimReqVO vo : rqClaimReqProcService.retrieveOverdue(stdDt)) {
			LOGGER.warn("[보험금청구] 기한경과 {} 상태={} 기준일={}", vo.getClaimReqNo(), RqClaimReqFlow.RULE.stateName(vo.getStatCd()), vo.getAccidentDt());
			result.success();
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 기준일 자료를 연계파일로 내보낸다. */
	public BatchResult exportFile(String stdDt, OutputStream out) throws Exception {
		BatchResult result = new BatchResult("RqClaimReq.exportFile");
		RqClaimReqIfRecord record = new RqClaimReqIfRecord();
		record.write(rqClaimReqProcService.retrieveForExport(stdDt), stdDt, out);
		result.success(record.getTotalCnt());
		LOGGER.info(result.toString());
		return result;
	}

	/** 받은 연계파일을 등록한다. 한 건이 잘못돼도 나머지는 계속 등록한다. */
	public BatchResult importFile(InputStream in) throws Exception {
		BatchResult result = new BatchResult("RqClaimReq.importFile");
		for (RqClaimReqVO vo : new RqClaimReqIfRecord().read(in)) {
			try {
				vo.setRegId(BATCH_USER_ID);
				vo.setUpdId(BATCH_USER_ID);
				rqClaimReqService.registRqClaimReq(vo);
				result.success();
			} catch (BizRuleException e) {
				result.fail(vo.getClaimReqNo(), e.getMessage());
			} catch (DataAccessException e) {
				LOGGER.error("[보험금청구] 등록 실패 {}", vo.getClaimReqNo(), e);
				result.fail(vo.getClaimReqNo(), "DB 오류");
			}
		}
		LOGGER.info(result.toString());
		return result;
	}
}
