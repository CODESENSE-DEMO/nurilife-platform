package kr.co.nurilife.fis.gl.batch;

import java.io.InputStream;
import java.io.OutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.fis.gl.service.GlClosingFlow;
import kr.co.nurilife.fis.gl.service.GlClosingIfRecord;
import kr.co.nurilife.fis.gl.service.GlClosingProcService;
import kr.co.nurilife.fis.gl.service.GlClosingService;
import kr.co.nurilife.fis.gl.service.GlClosingVO;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.vo.LoginVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Component;

/**
 * @Class Name : GlClosingBatchJob.java
 * @Description : 결산작업 배치 (기한점검/연계/집계)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.08     이정민         최초생성
 *
 * @author 누리생명 회계·결산시스템 개발팀 (이정민)
 * @since 2012.04.08
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Component("glClosingBatchJob")
public class GlClosingBatchJob {

	private static final Logger LOGGER = LoggerFactory.getLogger(GlClosingBatchJob.class);

	private static final String BATCH_USER_ID = "BATCH";

	@Resource(name = "glClosingService")
	private GlClosingService glClosingService;

	@Resource(name = "glClosingProcService")
	private GlClosingProcService glClosingProcService;

	/** 기한이 지난 미처리 건을 찾아 로그로 남긴다. */
	public BatchResult checkOverdue(String stdDt) throws Exception {
		BatchResult result = new BatchResult("GlClosing.checkOverdue");
		for (GlClosingVO vo : glClosingProcService.retrieveOverdue(stdDt)) {
			LOGGER.warn("[결산작업] 기한경과 {} 상태={} 기준일={}", vo.getClosingNo(), GlClosingFlow.RULE.stateName(vo.getStatCd()), vo.getPlanDt());
			result.success();
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 기준일 자료를 연계파일로 내보낸다. */
	public BatchResult exportFile(String stdDt, OutputStream out) throws Exception {
		BatchResult result = new BatchResult("GlClosing.exportFile");
		GlClosingIfRecord record = new GlClosingIfRecord();
		record.write(glClosingProcService.retrieveForExport(stdDt), stdDt, out);
		result.success(record.getTotalCnt());
		LOGGER.info(result.toString());
		return result;
	}

	/** 받은 연계파일을 등록한다. 한 건이 잘못돼도 나머지는 계속 등록한다. */
	public BatchResult importFile(InputStream in) throws Exception {
		BatchResult result = new BatchResult("GlClosing.importFile");
		for (GlClosingVO vo : new GlClosingIfRecord().read(in)) {
			try {
				vo.setRegId(BATCH_USER_ID);
				vo.setUpdId(BATCH_USER_ID);
				glClosingService.insertGlClosing(vo);
				result.success();
			} catch (BizRuleException e) {
				result.fail(vo.getClosingNo(), e.getMessage());
			} catch (DataAccessException e) {
				LOGGER.error("[결산작업] 등록 실패 {}", vo.getClosingNo(), e);
				result.fail(vo.getClosingNo(), "DB 오류");
			}
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 원천 파일의 건수/금액과 대사한다. */
	public BatchResult reconcileFile(String stdDt, String srcSysCd, InputStream in) throws Exception {
		BatchResult result = new BatchResult("GlClosing.reconcileFile");
		GlClosingIfRecord record = new GlClosingIfRecord();
		record.read(in);
		if (glClosingProcService.reconcile(stdDt, srcSysCd, record.getTotalCnt(), record.getTotalAmt(), batchUser())) {
			result.success();
		} else {
			result.fail(stdDt, "원천(" + srcSysCd + ")과 건수 또는 금액이 다릅니다.");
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
