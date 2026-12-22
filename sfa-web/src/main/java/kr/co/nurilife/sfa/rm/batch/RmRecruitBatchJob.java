package kr.co.nurilife.sfa.rm.batch;

import java.io.InputStream;
import java.io.OutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.rm.service.RmRecruitFlow;
import kr.co.nurilife.sfa.rm.service.RmRecruitIfRecord;
import kr.co.nurilife.sfa.rm.service.RmRecruitProcService;
import kr.co.nurilife.sfa.rm.service.RmRecruitService;
import kr.co.nurilife.sfa.rm.service.RmRecruitVO;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Component;

/**
 * @Class Name : RmRecruitBatchJob.java
 * @Description : 위촉 배치 (기한점검/연계/집계)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.22     조은비         최초생성
 *
 * @author 누리생명 영업지원시스템 개발팀 (조은비)
 * @since 2015.07.22
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Component("rmRecruitBatchJob")
public class RmRecruitBatchJob {

	private static final Logger LOGGER = LoggerFactory.getLogger(RmRecruitBatchJob.class);

	private static final String BATCH_USER_ID = "BATCH";

	@Resource(name = "rmRecruitService")
	private RmRecruitService rmRecruitService;

	@Resource(name = "rmRecruitProcService")
	private RmRecruitProcService rmRecruitProcService;

	/** 기한이 지난 미처리 건을 찾아 로그로 남긴다. */
	public BatchResult checkOverdue(String stdDt) throws Exception {
		BatchResult result = new BatchResult("RmRecruit.checkOverdue");
		for (RmRecruitVO vo : rmRecruitProcService.retrieveOverdue(stdDt)) {
			LOGGER.warn("[위촉] 기한경과 {} 상태={} 기준일={}", vo.getRecruitNo(), RmRecruitFlow.RULE.stateName(vo.getStatCd()), vo.getApplyDt());
			result.success();
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 기준일 자료를 연계파일로 내보낸다. */
	public BatchResult exportFile(String stdDt, OutputStream out) throws Exception {
		BatchResult result = new BatchResult("RmRecruit.exportFile");
		RmRecruitIfRecord record = new RmRecruitIfRecord();
		record.write(rmRecruitProcService.retrieveForExport(stdDt), stdDt, out);
		result.success(record.getTotalCnt());
		LOGGER.info(result.toString());
		return result;
	}

	/** 받은 연계파일을 등록한다. 한 건이 잘못돼도 나머지는 계속 등록한다. */
	public BatchResult importFile(InputStream in) throws Exception {
		BatchResult result = new BatchResult("RmRecruit.importFile");
		for (RmRecruitVO vo : new RmRecruitIfRecord().read(in)) {
			try {
				vo.setRegId(BATCH_USER_ID);
				vo.setUpdId(BATCH_USER_ID);
				rmRecruitService.registRmRecruit(vo);
				result.success();
			} catch (BizRuleException e) {
				result.fail(vo.getRecruitNo(), e.getMessage());
			} catch (DataAccessException e) {
				LOGGER.error("[위촉] 등록 실패 {}", vo.getRecruitNo(), e);
				result.fail(vo.getRecruitNo(), "DB 오류");
			}
		}
		LOGGER.info(result.toString());
		return result;
	}
}
