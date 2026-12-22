package kr.co.nurilife.cpt.rq.batch;

import java.io.InputStream;
import java.io.OutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.rq.service.RqReservationFlow;
import kr.co.nurilife.cpt.rq.service.RqReservationIfRecord;
import kr.co.nurilife.cpt.rq.service.RqReservationProcService;
import kr.co.nurilife.cpt.rq.service.RqReservationService;
import kr.co.nurilife.cpt.rq.service.RqReservationVO;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.DtUtil;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Component;

/**
 * @Class Name : RqReservationBatchJob.java
 * @Description : 상담예약 배치 (기한점검/연계/집계)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.25     한승우         최초생성
 * @ 2022.10.26     조은비         CSR-2022-0724 조회조건 추가
 * @ 2023.05.05     장혜린         CSR-2023-0222 불필요 로그 정리
 *
 * @author 누리생명 고객포털 개발팀 (한승우)
 * @since 2018.03.25
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Component("rqReservationBatchJob")
public class RqReservationBatchJob {

	private static final Logger LOGGER = LoggerFactory.getLogger(RqReservationBatchJob.class);

	private static final String BATCH_USER_ID = "BATCH";

	@Resource(name = "rqReservationService")
	private RqReservationService rqReservationService;

	@Resource(name = "rqReservationProcService")
	private RqReservationProcService rqReservationProcService;

	/** 기한이 지난 미처리 건을 찾아 로그로 남긴다. */
	public BatchResult checkOverdue(String stdDt) throws Exception {
		BatchResult result = new BatchResult("RqReservation.checkOverdue");
		for (RqReservationVO vo : rqReservationProcService.retrieveOverdue(stdDt)) {
			LOGGER.warn("[상담예약] 기한경과 {} 상태={} 기준일={}", vo.getReserveNo(), RqReservationFlow.RULE.stateName(vo.getStatCd()), vo.getReserveDt());
			result.success();
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 기준일 자료를 연계파일로 내보낸다. */
	public BatchResult exportFile(String stdDt, OutputStream out) throws Exception {
		BatchResult result = new BatchResult("RqReservation.exportFile");
		RqReservationIfRecord record = new RqReservationIfRecord();
		record.write(rqReservationProcService.retrieveForExport(stdDt), stdDt, out);
		result.success(record.getTotalCnt());
		LOGGER.info(result.toString());
		return result;
	}

	/** 받은 연계파일을 등록한다. 한 건이 잘못돼도 나머지는 계속 등록한다. */
	public BatchResult importFile(InputStream in) throws Exception {
		BatchResult result = new BatchResult("RqReservation.importFile");
		for (RqReservationVO vo : new RqReservationIfRecord().read(in)) {
			try {
				vo.setRegId(BATCH_USER_ID);
				vo.setUpdId(BATCH_USER_ID);
				rqReservationService.registRqReservation(vo);
				result.success();
			} catch (BizRuleException e) {
				result.fail(vo.getReserveNo(), e.getMessage());
			} catch (DataAccessException e) {
				LOGGER.error("[상담예약] 등록 실패 {}", vo.getReserveNo(), e);
				result.fail(vo.getReserveNo(), "DB 오류");
			}
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 일집계. 전일 마감이 늦게 끝나는 경우를 위해 전일분도 다시 만든다. */
	public BatchResult summarize(String stdDt) throws Exception {
		BatchResult result = new BatchResult("RqReservation.summarize");
		String jobRunNo = "S" + DtUtil.now();
		result.success(rqReservationProcService.summarizeDaily(DtUtil.addDays(stdDt, -1), jobRunNo));
		result.success(rqReservationProcService.summarizeDaily(stdDt, jobRunNo));
		LOGGER.info(result.toString());
		return result;
	}
}
