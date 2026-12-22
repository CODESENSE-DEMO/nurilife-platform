package kr.co.nurilife.cpt.rq.batch;

import java.io.InputStream;
import java.io.OutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.rq.service.RqSurrenderReqFlow;
import kr.co.nurilife.cpt.rq.service.RqSurrenderReqIfRecord;
import kr.co.nurilife.cpt.rq.service.RqSurrenderReqProcService;
import kr.co.nurilife.cpt.rq.service.RqSurrenderReqService;
import kr.co.nurilife.cpt.rq.service.RqSurrenderReqVO;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Component;

/**
 * @Class Name : RqSurrenderReqBatchJob.java
 * @Description : 해약신청 배치 (기한점검/연계/집계)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.13     조은비         최초생성
 * @ 2020.08.04     정수진         CSR-2020-0127 상품 개정 반영
 * @ 2020.11.02     박지영         CSR-2020-0123 화면 항목 변경
 * @ 2023.01.07     오지은         CSR-2023-0848 조회조건 추가
 * @ 2024.07.07     오지은         CSR-2024-0171 금감원 지적사항 반영
 *
 * @author 누리생명 고객포털 개발팀 (조은비)
 * @since 2018.03.13
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Component("rqSurrenderReqBatchJob")
public class RqSurrenderReqBatchJob {

	private static final Logger LOGGER = LoggerFactory.getLogger(RqSurrenderReqBatchJob.class);

	private static final String BATCH_USER_ID = "BATCH";

	@Resource(name = "rqSurrenderReqService")
	private RqSurrenderReqService rqSurrenderReqService;

	@Resource(name = "rqSurrenderReqProcService")
	private RqSurrenderReqProcService rqSurrenderReqProcService;

	/** 기한이 지난 미처리 건을 찾아 로그로 남긴다. */
	public BatchResult checkOverdue(String stdDt) throws Exception {
		BatchResult result = new BatchResult("RqSurrenderReq.checkOverdue");
		for (RqSurrenderReqVO vo : rqSurrenderReqProcService.retrieveOverdue(stdDt)) {
			LOGGER.warn("[해약신청] 기한경과 {} 상태={} 기준일={}", vo.getSurrReqNo(), RqSurrenderReqFlow.RULE.stateName(vo.getStatCd()), vo.getReqDt());
			result.success();
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 기준일 자료를 연계파일로 내보낸다. */
	public BatchResult exportFile(String stdDt, OutputStream out) throws Exception {
		BatchResult result = new BatchResult("RqSurrenderReq.exportFile");
		RqSurrenderReqIfRecord record = new RqSurrenderReqIfRecord();
		record.write(rqSurrenderReqProcService.retrieveForExport(stdDt), stdDt, out);
		result.success(record.getTotalCnt());
		LOGGER.info(result.toString());
		return result;
	}

	/** 받은 연계파일을 등록한다. 한 건이 잘못돼도 나머지는 계속 등록한다. */
	public BatchResult importFile(InputStream in) throws Exception {
		BatchResult result = new BatchResult("RqSurrenderReq.importFile");
		for (RqSurrenderReqVO vo : new RqSurrenderReqIfRecord().read(in)) {
			try {
				vo.setRegId(BATCH_USER_ID);
				vo.setUpdId(BATCH_USER_ID);
				rqSurrenderReqService.registRqSurrenderReq(vo);
				result.success();
			} catch (BizRuleException e) {
				result.fail(vo.getSurrReqNo(), e.getMessage());
			} catch (DataAccessException e) {
				LOGGER.error("[해약신청] 등록 실패 {}", vo.getSurrReqNo(), e);
				result.fail(vo.getSurrReqNo(), "DB 오류");
			}
		}
		LOGGER.info(result.toString());
		return result;
	}
}
