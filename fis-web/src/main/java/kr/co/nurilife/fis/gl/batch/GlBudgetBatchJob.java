package kr.co.nurilife.fis.gl.batch;

import java.io.InputStream;
import java.io.OutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.fis.gl.service.GlBudgetFlow;
import kr.co.nurilife.fis.gl.service.GlBudgetIfRecord;
import kr.co.nurilife.fis.gl.service.GlBudgetProcService;
import kr.co.nurilife.fis.gl.service.GlBudgetService;
import kr.co.nurilife.fis.gl.service.GlBudgetVO;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.vo.LoginVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Component;

/**
 * @Class Name : GlBudgetBatchJob.java
 * @Description : 예산 배치 (기한점검/연계/집계)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.05     조은비         최초생성
 * @ 2016.08.09     김성훈         CSR-2016-0670 권한 체크 추가
 * @ 2020.06.22     권혁진         CSR-2020-0213 권한 체크 추가
 * @ 2020.09.10     임재현         CSR-2020-0314 컬럼 추가에 따른 수정
 * @ 2021.01.06     정수진         CSR-2021-0666 상품 개정 반영
 *
 * @author 누리생명 회계·결산시스템 개발팀 (조은비)
 * @since 2012.04.05
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Component("glBudgetBatchJob")
public class GlBudgetBatchJob {

	private static final Logger LOGGER = LoggerFactory.getLogger(GlBudgetBatchJob.class);

	private static final String BATCH_USER_ID = "BATCH";

	@Resource(name = "glBudgetService")
	private GlBudgetService glBudgetService;

	@Resource(name = "glBudgetProcService")
	private GlBudgetProcService glBudgetProcService;

	/** 기한이 지난 미처리 건을 찾아 로그로 남긴다. */
	public BatchResult checkOverdue(String stdDt) throws Exception {
		BatchResult result = new BatchResult("GlBudget.checkOverdue");
		for (GlBudgetVO vo : glBudgetProcService.retrieveOverdue(stdDt)) {
			LOGGER.warn("[예산] 기한경과 {} 상태={} 기준일={}", vo.getBudgetNo(), GlBudgetFlow.RULE.stateName(vo.getStatCd()), vo.getApplyDt());
			result.success();
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 기준일 자료를 연계파일로 내보낸다. */
	public BatchResult exportFile(String stdDt, OutputStream out) throws Exception {
		BatchResult result = new BatchResult("GlBudget.exportFile");
		GlBudgetIfRecord record = new GlBudgetIfRecord();
		record.write(glBudgetProcService.retrieveForExport(stdDt), stdDt, out);
		result.success(record.getTotalCnt());
		LOGGER.info(result.toString());
		return result;
	}

	/** 받은 연계파일을 등록한다. 한 건이 잘못돼도 나머지는 계속 등록한다. */
	public BatchResult importFile(InputStream in) throws Exception {
		BatchResult result = new BatchResult("GlBudget.importFile");
		for (GlBudgetVO vo : new GlBudgetIfRecord().read(in)) {
			try {
				vo.setRegId(BATCH_USER_ID);
				vo.setUpdId(BATCH_USER_ID);
				glBudgetService.insertGlBudget(vo);
				result.success();
			} catch (BizRuleException e) {
				result.fail(vo.getBudgetNo(), e.getMessage());
			} catch (DataAccessException e) {
				LOGGER.error("[예산] 등록 실패 {}", vo.getBudgetNo(), e);
				result.fail(vo.getBudgetNo(), "DB 오류");
			}
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 월마감. 기준일이 속한 달의 전월을 마감한다. */
	public BatchResult closePreviousMonth(String stdDt) throws Exception {
		BatchResult result = new BatchResult("GlBudget.closePreviousMonth");
		String closeYm = DtUtil.addYm(stdDt.substring(0, 6), -1);
		try {
			result.success(glBudgetProcService.closeMonth(closeYm, batchUser()));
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
