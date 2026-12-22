package kr.co.nurilife.cpt.bd.batch;

import java.io.InputStream;
import java.io.OutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.bd.service.BdBannerFlow;
import kr.co.nurilife.cpt.bd.service.BdBannerIfRecord;
import kr.co.nurilife.cpt.bd.service.BdBannerProcService;
import kr.co.nurilife.cpt.bd.service.BdBannerService;
import kr.co.nurilife.cpt.bd.service.BdBannerVO;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.DtUtil;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Component;

/**
 * @Class Name : BdBannerBatchJob.java
 * @Description : 배너 배치 (기한점검/연계/집계)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.28     김성훈         최초생성
 *
 * @author 누리생명 고객포털 개발팀 (김성훈)
 * @since 2018.03.28
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Component("bdBannerBatchJob")
public class BdBannerBatchJob {

	private static final Logger LOGGER = LoggerFactory.getLogger(BdBannerBatchJob.class);

	private static final String BATCH_USER_ID = "BATCH";

	@Resource(name = "bdBannerService")
	private BdBannerService bdBannerService;

	@Resource(name = "bdBannerProcService")
	private BdBannerProcService bdBannerProcService;

	/** 기한이 지난 미처리 건을 찾아 로그로 남긴다. */
	public BatchResult checkOverdue(String stdDt) throws Exception {
		BatchResult result = new BatchResult("BdBanner.checkOverdue");
		for (BdBannerVO vo : bdBannerProcService.retrieveOverdue(stdDt)) {
			LOGGER.warn("[배너] 기한경과 {} 상태={} 기준일={}", vo.getBannerNo(), BdBannerFlow.RULE.stateName(vo.getStatCd()), vo.getStartDt());
			result.success();
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 기준일 자료를 연계파일로 내보낸다. */
	public BatchResult exportFile(String stdDt, OutputStream out) throws Exception {
		BatchResult result = new BatchResult("BdBanner.exportFile");
		BdBannerIfRecord record = new BdBannerIfRecord();
		record.write(bdBannerProcService.retrieveForExport(stdDt), stdDt, out);
		result.success(record.getTotalCnt());
		LOGGER.info(result.toString());
		return result;
	}

	/** 받은 연계파일을 등록한다. 한 건이 잘못돼도 나머지는 계속 등록한다. */
	public BatchResult importFile(InputStream in) throws Exception {
		BatchResult result = new BatchResult("BdBanner.importFile");
		for (BdBannerVO vo : new BdBannerIfRecord().read(in)) {
			try {
				vo.setRegId(BATCH_USER_ID);
				vo.setUpdId(BATCH_USER_ID);
				bdBannerService.registBdBanner(vo);
				result.success();
			} catch (BizRuleException e) {
				result.fail(vo.getBannerNo(), e.getMessage());
			} catch (DataAccessException e) {
				LOGGER.error("[배너] 등록 실패 {}", vo.getBannerNo(), e);
				result.fail(vo.getBannerNo(), "DB 오류");
			}
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 일집계. 전일 마감이 늦게 끝나는 경우를 위해 전일분도 다시 만든다. */
	public BatchResult summarize(String stdDt) throws Exception {
		BatchResult result = new BatchResult("BdBanner.summarize");
		String jobRunNo = "S" + DtUtil.now();
		result.success(bdBannerProcService.summarizeDaily(DtUtil.addDays(stdDt, -1), jobRunNo));
		result.success(bdBannerProcService.summarizeDaily(stdDt, jobRunNo));
		LOGGER.info(result.toString());
		return result;
	}
}
