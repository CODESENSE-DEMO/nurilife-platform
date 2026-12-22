package kr.co.nurilife.cpt.rq.batch;

import java.io.InputStream;
import java.io.OutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.rq.service.RqInquiryFlow;
import kr.co.nurilife.cpt.rq.service.RqInquiryIfRecord;
import kr.co.nurilife.cpt.rq.service.RqInquiryProcService;
import kr.co.nurilife.cpt.rq.service.RqInquiryService;
import kr.co.nurilife.cpt.rq.service.RqInquiryVO;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Component;

/**
 * @Class Name : RqInquiryBatchJob.java
 * @Description : 온라인문의 배치 (기한점검/연계/집계)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.14     신미경         최초생성
 *
 * @author 누리생명 고객포털 개발팀 (신미경)
 * @since 2018.03.14
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Component("rqInquiryBatchJob")
public class RqInquiryBatchJob {

	private static final Logger LOGGER = LoggerFactory.getLogger(RqInquiryBatchJob.class);

	private static final String BATCH_USER_ID = "BATCH";

	@Resource(name = "rqInquiryService")
	private RqInquiryService rqInquiryService;

	@Resource(name = "rqInquiryProcService")
	private RqInquiryProcService rqInquiryProcService;

	/** 기한이 지난 미처리 건을 찾아 로그로 남긴다. */
	public BatchResult checkOverdue(String stdDt) throws Exception {
		BatchResult result = new BatchResult("RqInquiry.checkOverdue");
		for (RqInquiryVO vo : rqInquiryProcService.retrieveOverdue(stdDt)) {
			LOGGER.warn("[온라인문의] 기한경과 {} 상태={} 기준일={}", vo.getInquiryNo(), RqInquiryFlow.RULE.stateName(vo.getStatCd()), vo.getInquiryDt());
			result.success();
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 기준일 자료를 연계파일로 내보낸다. */
	public BatchResult exportFile(String stdDt, OutputStream out) throws Exception {
		BatchResult result = new BatchResult("RqInquiry.exportFile");
		RqInquiryIfRecord record = new RqInquiryIfRecord();
		record.write(rqInquiryProcService.retrieveForExport(stdDt), stdDt, out);
		result.success(record.getTotalCnt());
		LOGGER.info(result.toString());
		return result;
	}

	/** 받은 연계파일을 등록한다. 한 건이 잘못돼도 나머지는 계속 등록한다. */
	public BatchResult importFile(InputStream in) throws Exception {
		BatchResult result = new BatchResult("RqInquiry.importFile");
		for (RqInquiryVO vo : new RqInquiryIfRecord().read(in)) {
			try {
				vo.setRegId(BATCH_USER_ID);
				vo.setUpdId(BATCH_USER_ID);
				rqInquiryService.registRqInquiry(vo);
				result.success();
			} catch (BizRuleException e) {
				result.fail(vo.getInquiryNo(), e.getMessage());
			} catch (DataAccessException e) {
				LOGGER.error("[온라인문의] 등록 실패 {}", vo.getInquiryNo(), e);
				result.fail(vo.getInquiryNo(), "DB 오류");
			}
		}
		LOGGER.info(result.toString());
		return result;
	}
}
