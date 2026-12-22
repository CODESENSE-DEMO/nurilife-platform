package kr.co.nurilife.cpt.rq.batch;

import java.io.InputStream;
import java.io.OutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.rq.service.RqLoanReqFlow;
import kr.co.nurilife.cpt.rq.service.RqLoanReqIfRecord;
import kr.co.nurilife.cpt.rq.service.RqLoanReqProcService;
import kr.co.nurilife.cpt.rq.service.RqLoanReqService;
import kr.co.nurilife.cpt.rq.service.RqLoanReqVO;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Component;

/**
 * @Class Name : RqLoanReqBatchJob.java
 * @Description : 보험계약대출신청 배치 (기한점검/연계/집계)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.27     장혜린         최초생성
 * @ 2019.03.04     김성훈         CSR-2019-0009 컬럼 추가에 따른 수정
 * @ 2022.07.12     김성훈         CSR-2022-0694 운영 오류 수정
 * @ 2023.08.19     정수진         CSR-2023-0778 운영 오류 수정
 *
 * @author 누리생명 고객포털 개발팀 (장혜린)
 * @since 2018.03.27
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Component("rqLoanReqBatchJob")
public class RqLoanReqBatchJob {

	private static final Logger LOGGER = LoggerFactory.getLogger(RqLoanReqBatchJob.class);

	private static final String BATCH_USER_ID = "BATCH";

	@Resource(name = "rqLoanReqService")
	private RqLoanReqService rqLoanReqService;

	@Resource(name = "rqLoanReqProcService")
	private RqLoanReqProcService rqLoanReqProcService;

	/** 기한이 지난 미처리 건을 찾아 로그로 남긴다. */
	public BatchResult checkOverdue(String stdDt) throws Exception {
		BatchResult result = new BatchResult("RqLoanReq.checkOverdue");
		for (RqLoanReqVO vo : rqLoanReqProcService.retrieveOverdue(stdDt)) {
			LOGGER.warn("[보험계약대출신청] 기한경과 {} 상태={} 기준일={}", vo.getLoanReqNo(), RqLoanReqFlow.RULE.stateName(vo.getStatCd()), vo.getReqDt());
			result.success();
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 기준일 자료를 연계파일로 내보낸다. */
	public BatchResult exportFile(String stdDt, OutputStream out) throws Exception {
		BatchResult result = new BatchResult("RqLoanReq.exportFile");
		RqLoanReqIfRecord record = new RqLoanReqIfRecord();
		record.write(rqLoanReqProcService.retrieveForExport(stdDt), stdDt, out);
		result.success(record.getTotalCnt());
		LOGGER.info(result.toString());
		return result;
	}

	/** 받은 연계파일을 등록한다. 한 건이 잘못돼도 나머지는 계속 등록한다. */
	public BatchResult importFile(InputStream in) throws Exception {
		BatchResult result = new BatchResult("RqLoanReq.importFile");
		for (RqLoanReqVO vo : new RqLoanReqIfRecord().read(in)) {
			try {
				vo.setRegId(BATCH_USER_ID);
				vo.setUpdId(BATCH_USER_ID);
				rqLoanReqService.registRqLoanReq(vo);
				result.success();
			} catch (BizRuleException e) {
				result.fail(vo.getLoanReqNo(), e.getMessage());
			} catch (DataAccessException e) {
				LOGGER.error("[보험계약대출신청] 등록 실패 {}", vo.getLoanReqNo(), e);
				result.fail(vo.getLoanReqNo(), "DB 오류");
			}
		}
		LOGGER.info(result.toString());
		return result;
	}
}
