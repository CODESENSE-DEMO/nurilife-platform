package kr.co.nurilife.ccs.ws.batch;

import java.io.InputStream;
import java.io.OutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.ws.service.WsWorkPlanFlow;
import kr.co.nurilife.ccs.ws.service.WsWorkPlanIfRecord;
import kr.co.nurilife.ccs.ws.service.WsWorkPlanProcService;
import kr.co.nurilife.ccs.ws.service.WsWorkPlanService;
import kr.co.nurilife.ccs.ws.service.WsWorkPlanVO;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.DtUtil;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Component;

/**
 * @Class Name : WsWorkPlanBatchJob.java
 * @Description : 근무계획 배치 (기한점검/연계/집계)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.24     최동욱         최초생성
 * @ 2016.06.16     최동욱         CSR-2016-0611 성능 개선(인덱스 힌트 추가)
 * @ 2020.06.10     권혁진         CSR-2020-0850 차세대 전환 대응
 *
 * @author 누리생명 콜센터시스템 개발팀 (최동욱)
 * @since 2013.09.24
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Component("wsWorkPlanBatchJob")
public class WsWorkPlanBatchJob {

	private static final Logger LOGGER = LoggerFactory.getLogger(WsWorkPlanBatchJob.class);

	private static final String BATCH_USER_ID = "BATCH";

	@Resource(name = "wsWorkPlanService")
	private WsWorkPlanService wsWorkPlanService;

	@Resource(name = "wsWorkPlanProcService")
	private WsWorkPlanProcService wsWorkPlanProcService;

	/** 기한이 지난 미처리 건을 찾아 로그로 남긴다. */
	public BatchResult checkOverdue(String stdDt) throws Exception {
		BatchResult result = new BatchResult("WsWorkPlan.checkOverdue");
		for (WsWorkPlanVO vo : wsWorkPlanProcService.retrieveOverdue(stdDt)) {
			LOGGER.warn("[근무계획] 기한경과 {} 상태={} 기준일={}", vo.getWorkPlanNo(), WsWorkPlanFlow.RULE.stateName(vo.getStatCd()), vo.getWorkDt());
			result.success();
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 기준일 자료를 연계파일로 내보낸다. */
	public BatchResult exportFile(String stdDt, OutputStream out) throws Exception {
		BatchResult result = new BatchResult("WsWorkPlan.exportFile");
		WsWorkPlanIfRecord record = new WsWorkPlanIfRecord();
		record.write(wsWorkPlanProcService.retrieveForExport(stdDt), stdDt, out);
		result.success(record.getTotalCnt());
		LOGGER.info(result.toString());
		return result;
	}

	/** 받은 연계파일을 등록한다. 한 건이 잘못돼도 나머지는 계속 등록한다. */
	public BatchResult importFile(InputStream in) throws Exception {
		BatchResult result = new BatchResult("WsWorkPlan.importFile");
		for (WsWorkPlanVO vo : new WsWorkPlanIfRecord().read(in)) {
			try {
				vo.setRegId(BATCH_USER_ID);
				vo.setUpdId(BATCH_USER_ID);
				wsWorkPlanService.insertWsWorkPlan(vo);
				result.success();
			} catch (BizRuleException e) {
				result.fail(vo.getWorkPlanNo(), e.getMessage());
			} catch (DataAccessException e) {
				LOGGER.error("[근무계획] 등록 실패 {}", vo.getWorkPlanNo(), e);
				result.fail(vo.getWorkPlanNo(), "DB 오류");
			}
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 일집계. 전일 마감이 늦게 끝나는 경우를 위해 전일분도 다시 만든다. */
	public BatchResult summarize(String stdDt) throws Exception {
		BatchResult result = new BatchResult("WsWorkPlan.summarize");
		String jobRunNo = "S" + DtUtil.now();
		result.success(wsWorkPlanProcService.summarizeDaily(DtUtil.addDays(stdDt, -1), jobRunNo));
		result.success(wsWorkPlanProcService.summarizeDaily(stdDt, jobRunNo));
		LOGGER.info(result.toString());
		return result;
	}
}
