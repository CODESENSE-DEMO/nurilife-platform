package kr.co.nurilife.dws.rp.batch;

import java.io.InputStream;
import java.io.OutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.dws.rp.service.RpReportFlow;
import kr.co.nurilife.dws.rp.service.RpReportIfRecord;
import kr.co.nurilife.dws.rp.service.RpReportProcService;
import kr.co.nurilife.dws.rp.service.RpReportService;
import kr.co.nurilife.dws.rp.service.RpReportVO;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Component;

/**
 * @Class Name : RpReportBatchJob.java
 * @Description : 정형보고서 배치 (기한점검/연계/집계)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.14     오지은         최초생성
 * @ 2019.04.27     박지영         CSR-2019-0310 신규 상품 대응
 *
 * @author 누리생명 정보계시스템 개발팀 (오지은)
 * @since 2017.01.14
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Component("rpReportBatchJob")
public class RpReportBatchJob {

	private static final Logger LOGGER = LoggerFactory.getLogger(RpReportBatchJob.class);

	private static final String BATCH_USER_ID = "BATCH";

	@Resource(name = "rpReportService")
	private RpReportService rpReportService;

	@Resource(name = "rpReportProcService")
	private RpReportProcService rpReportProcService;

	/** 기한이 지난 미처리 건을 찾아 로그로 남긴다. */
	public BatchResult checkOverdue(String stdDt) throws Exception {
		BatchResult result = new BatchResult("RpReport.checkOverdue");
		for (RpReportVO vo : rpReportProcService.retrieveOverdue(stdDt)) {
			LOGGER.warn("[정형보고서] 기한경과 {} 상태={} 기준일={}", vo.getReportNo(), RpReportFlow.RULE.stateName(vo.getStatCd()), vo.getPublishDt());
			result.success();
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 기준일 자료를 연계파일로 내보낸다. */
	public BatchResult exportFile(String stdDt, OutputStream out) throws Exception {
		BatchResult result = new BatchResult("RpReport.exportFile");
		RpReportIfRecord record = new RpReportIfRecord();
		record.write(rpReportProcService.retrieveForExport(stdDt), stdDt, out);
		result.success(record.getTotalCnt());
		LOGGER.info(result.toString());
		return result;
	}

	/** 받은 연계파일을 등록한다. 한 건이 잘못돼도 나머지는 계속 등록한다. */
	public BatchResult importFile(InputStream in) throws Exception {
		BatchResult result = new BatchResult("RpReport.importFile");
		for (RpReportVO vo : new RpReportIfRecord().read(in)) {
			try {
				vo.setRegId(BATCH_USER_ID);
				vo.setUpdId(BATCH_USER_ID);
				rpReportService.registRpReport(vo);
				result.success();
			} catch (BizRuleException e) {
				result.fail(vo.getReportNo(), e.getMessage());
			} catch (DataAccessException e) {
				LOGGER.error("[정형보고서] 등록 실패 {}", vo.getReportNo(), e);
				result.fail(vo.getReportNo(), "DB 오류");
			}
		}
		LOGGER.info(result.toString());
		return result;
	}
}
