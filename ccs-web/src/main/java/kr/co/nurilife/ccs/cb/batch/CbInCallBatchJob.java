package kr.co.nurilife.ccs.cb.batch;

import java.io.InputStream;
import java.io.OutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.cb.service.CbInCallFlow;
import kr.co.nurilife.ccs.cb.service.CbInCallIfRecord;
import kr.co.nurilife.ccs.cb.service.CbInCallProcService;
import kr.co.nurilife.ccs.cb.service.CbInCallService;
import kr.co.nurilife.ccs.cb.service.CbInCallVO;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.DtUtil;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Component;

/**
 * @Class Name : CbInCallBatchJob.java
 * @Description : 인바운드콜 배치 (기한점검/연계/집계)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.05     권혁진         최초생성
 * @ 2017.03.06     장혜린         CSR-2017-0362 신규 상품 대응
 *
 * @author 누리생명 콜센터시스템 개발팀 (권혁진)
 * @since 2013.09.05
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Component("cbInCallBatchJob")
public class CbInCallBatchJob {

	private static final Logger LOGGER = LoggerFactory.getLogger(CbInCallBatchJob.class);

	private static final String BATCH_USER_ID = "BATCH";

	@Resource(name = "cbInCallService")
	private CbInCallService cbInCallService;

	@Resource(name = "cbInCallProcService")
	private CbInCallProcService cbInCallProcService;

	/** 기한이 지난 미처리 건을 찾아 로그로 남긴다. */
	public BatchResult checkOverdue(String stdDt) throws Exception {
		BatchResult result = new BatchResult("CbInCall.checkOverdue");
		for (CbInCallVO vo : cbInCallProcService.retrieveOverdue(stdDt)) {
			LOGGER.warn("[인바운드콜] 기한경과 {} 상태={} 기준일={}", vo.getCallNo(), CbInCallFlow.RULE.stateName(vo.getStatCd()), vo.getCallDt());
			result.success();
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 기준일 자료를 연계파일로 내보낸다. */
	public BatchResult exportFile(String stdDt, OutputStream out) throws Exception {
		BatchResult result = new BatchResult("CbInCall.exportFile");
		CbInCallIfRecord record = new CbInCallIfRecord();
		record.write(cbInCallProcService.retrieveForExport(stdDt), stdDt, out);
		result.success(record.getTotalCnt());
		LOGGER.info(result.toString());
		return result;
	}

	/** 받은 연계파일을 등록한다. 한 건이 잘못돼도 나머지는 계속 등록한다. */
	public BatchResult importFile(InputStream in) throws Exception {
		BatchResult result = new BatchResult("CbInCall.importFile");
		for (CbInCallVO vo : new CbInCallIfRecord().read(in)) {
			try {
				vo.setRegId(BATCH_USER_ID);
				vo.setUpdId(BATCH_USER_ID);
				cbInCallService.insertCbInCall(vo);
				result.success();
			} catch (BizRuleException e) {
				result.fail(vo.getCallNo(), e.getMessage());
			} catch (DataAccessException e) {
				LOGGER.error("[인바운드콜] 등록 실패 {}", vo.getCallNo(), e);
				result.fail(vo.getCallNo(), "DB 오류");
			}
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 일집계. 전일 마감이 늦게 끝나는 경우를 위해 전일분도 다시 만든다. */
	public BatchResult summarize(String stdDt) throws Exception {
		BatchResult result = new BatchResult("CbInCall.summarize");
		String jobRunNo = "S" + DtUtil.now();
		result.success(cbInCallProcService.summarizeDaily(DtUtil.addDays(stdDt, -1), jobRunNo));
		result.success(cbInCallProcService.summarizeDaily(stdDt, jobRunNo));
		LOGGER.info(result.toString());
		return result;
	}
}
