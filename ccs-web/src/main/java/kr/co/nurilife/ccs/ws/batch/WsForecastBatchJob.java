package kr.co.nurilife.ccs.ws.batch;

import java.io.InputStream;
import java.io.OutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.ws.service.WsForecastFlow;
import kr.co.nurilife.ccs.ws.service.WsForecastIfRecord;
import kr.co.nurilife.ccs.ws.service.WsForecastProcService;
import kr.co.nurilife.ccs.ws.service.WsForecastService;
import kr.co.nurilife.ccs.ws.service.WsForecastVO;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.vo.LoginVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Component;

/**
 * @Class Name : WsForecastBatchJob.java
 * @Description : 콜예측 배치 (기한점검/연계/집계)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.25     강민호         최초생성
 *
 * @author 누리생명 콜센터시스템 개발팀 (강민호)
 * @since 2013.09.25
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Component("wsForecastBatchJob")
public class WsForecastBatchJob {

	private static final Logger LOGGER = LoggerFactory.getLogger(WsForecastBatchJob.class);

	private static final String BATCH_USER_ID = "BATCH";

	@Resource(name = "wsForecastService")
	private WsForecastService wsForecastService;

	@Resource(name = "wsForecastProcService")
	private WsForecastProcService wsForecastProcService;

	/** 기한이 지난 미처리 건을 찾아 로그로 남긴다. */
	public BatchResult checkOverdue(String stdDt) throws Exception {
		BatchResult result = new BatchResult("WsForecast.checkOverdue");
		for (WsForecastVO vo : wsForecastProcService.retrieveOverdue(stdDt)) {
			LOGGER.warn("[콜예측] 기한경과 {} 상태={} 기준일={}", vo.getForecastNo(), WsForecastFlow.RULE.stateName(vo.getStatCd()), vo.getBaseDt());
			result.success();
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 기준일 자료를 연계파일로 내보낸다. */
	public BatchResult exportFile(String stdDt, OutputStream out) throws Exception {
		BatchResult result = new BatchResult("WsForecast.exportFile");
		WsForecastIfRecord record = new WsForecastIfRecord();
		record.write(wsForecastProcService.retrieveForExport(stdDt), stdDt, out);
		result.success(record.getTotalCnt());
		LOGGER.info(result.toString());
		return result;
	}

	/** 받은 연계파일을 등록한다. 한 건이 잘못돼도 나머지는 계속 등록한다. */
	public BatchResult importFile(InputStream in) throws Exception {
		BatchResult result = new BatchResult("WsForecast.importFile");
		for (WsForecastVO vo : new WsForecastIfRecord().read(in)) {
			try {
				vo.setRegId(BATCH_USER_ID);
				vo.setUpdId(BATCH_USER_ID);
				wsForecastService.insertWsForecast(vo);
				result.success();
			} catch (BizRuleException e) {
				result.fail(vo.getForecastNo(), e.getMessage());
			} catch (DataAccessException e) {
				LOGGER.error("[콜예측] 등록 실패 {}", vo.getForecastNo(), e);
				result.fail(vo.getForecastNo(), "DB 오류");
			}
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 일집계. 전일 마감이 늦게 끝나는 경우를 위해 전일분도 다시 만든다. */
	public BatchResult summarize(String stdDt) throws Exception {
		BatchResult result = new BatchResult("WsForecast.summarize");
		String jobRunNo = "S" + DtUtil.now();
		result.success(wsForecastProcService.summarizeDaily(DtUtil.addDays(stdDt, -1), jobRunNo));
		result.success(wsForecastProcService.summarizeDaily(stdDt, jobRunNo));
		LOGGER.info(result.toString());
		return result;
	}

	/** 월마감. 기준일이 속한 달의 전월을 마감한다. */
	public BatchResult closePreviousMonth(String stdDt) throws Exception {
		BatchResult result = new BatchResult("WsForecast.closePreviousMonth");
		String closeYm = DtUtil.addYm(stdDt.substring(0, 6), -1);
		try {
			result.success(wsForecastProcService.closeMonth(closeYm, batchUser()));
		} catch (BizRuleException e) {
			result.fail(closeYm, e.getMessage());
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
