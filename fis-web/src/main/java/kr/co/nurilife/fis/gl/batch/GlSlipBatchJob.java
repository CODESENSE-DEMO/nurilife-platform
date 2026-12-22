package kr.co.nurilife.fis.gl.batch;

import java.io.InputStream;
import java.io.OutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.fis.gl.service.GlSlipFlow;
import kr.co.nurilife.fis.gl.service.GlSlipIfRecord;
import kr.co.nurilife.fis.gl.service.GlSlipProcService;
import kr.co.nurilife.fis.gl.service.GlSlipService;
import kr.co.nurilife.fis.gl.service.GlSlipVO;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.DtUtil;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Component;

/**
 * @Class Name : GlSlipBatchJob.java
 * @Description : 회계전표 배치 (기한점검/연계/집계)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.15     장혜린         최초생성
 * @ 2014.03.01     최동욱         CSR-2014-0332 운영 오류 수정
 *
 * @author 누리생명 회계·결산시스템 개발팀 (장혜린)
 * @since 2012.04.15
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Component("glSlipBatchJob")
public class GlSlipBatchJob {

	private static final Logger LOGGER = LoggerFactory.getLogger(GlSlipBatchJob.class);

	private static final String BATCH_USER_ID = "BATCH";

	@Resource(name = "glSlipService")
	private GlSlipService glSlipService;

	@Resource(name = "glSlipProcService")
	private GlSlipProcService glSlipProcService;

	/** 기한이 지난 미처리 건을 찾아 로그로 남긴다. */
	public BatchResult checkOverdue(String stdDt) throws Exception {
		BatchResult result = new BatchResult("GlSlip.checkOverdue");
		for (GlSlipVO vo : glSlipProcService.retrieveOverdue(stdDt)) {
			LOGGER.warn("[회계전표] 기한경과 {} 상태={} 기준일={}", vo.getSlipNo(), GlSlipFlow.RULE.stateName(vo.getStatCd()), vo.getSlipDt());
			result.success();
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 기준일 자료를 연계파일로 내보낸다. */
	public BatchResult exportFile(String stdDt, OutputStream out) throws Exception {
		BatchResult result = new BatchResult("GlSlip.exportFile");
		GlSlipIfRecord record = new GlSlipIfRecord();
		record.write(glSlipProcService.retrieveForExport(stdDt), stdDt, out);
		result.success(record.getTotalCnt());
		LOGGER.info(result.toString());
		return result;
	}

	/** 받은 연계파일을 등록한다. 한 건이 잘못돼도 나머지는 계속 등록한다. */
	public BatchResult importFile(InputStream in) throws Exception {
		BatchResult result = new BatchResult("GlSlip.importFile");
		for (GlSlipVO vo : new GlSlipIfRecord().read(in)) {
			try {
				vo.setRegId(BATCH_USER_ID);
				vo.setUpdId(BATCH_USER_ID);
				glSlipService.insertGlSlip(vo);
				result.success();
			} catch (BizRuleException e) {
				result.fail(vo.getSlipNo(), e.getMessage());
			} catch (DataAccessException e) {
				LOGGER.error("[회계전표] 등록 실패 {}", vo.getSlipNo(), e);
				result.fail(vo.getSlipNo(), "DB 오류");
			}
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 일집계. 전일 마감이 늦게 끝나는 경우를 위해 전일분도 다시 만든다. */
	public BatchResult summarize(String stdDt) throws Exception {
		BatchResult result = new BatchResult("GlSlip.summarize");
		String jobRunNo = "S" + DtUtil.now();
		result.success(glSlipProcService.summarizeDaily(DtUtil.addDays(stdDt, -1), jobRunNo));
		result.success(glSlipProcService.summarizeDaily(stdDt, jobRunNo));
		LOGGER.info(result.toString());
		return result;
	}
}
