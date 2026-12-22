package kr.co.nurilife.fis.gl.batch;

import java.io.InputStream;
import java.io.OutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.fis.gl.service.GlAccountFlow;
import kr.co.nurilife.fis.gl.service.GlAccountIfRecord;
import kr.co.nurilife.fis.gl.service.GlAccountProcService;
import kr.co.nurilife.fis.gl.service.GlAccountService;
import kr.co.nurilife.fis.gl.service.GlAccountVO;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.vo.LoginVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Component;

/**
 * @Class Name : GlAccountBatchJob.java
 * @Description : 계정과목 배치 (기한점검/연계/집계)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.18     최동욱         최초생성
 * @ 2019.05.20     이정민         CSR-2019-0900 권한 체크 추가
 * @ 2021.04.10     정수진         CSR-2021-0310 페이징 오류 수정
 * @ 2023.11.26     박지영         CSR-2023-0879 페이징 오류 수정
 * @ 2023.12.21     박지영         CSR-2023-0840 운영 오류 수정
 *
 * @author 누리생명 회계·결산시스템 개발팀 (최동욱)
 * @since 2012.04.18
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Component("glAccountBatchJob")
public class GlAccountBatchJob {

	private static final Logger LOGGER = LoggerFactory.getLogger(GlAccountBatchJob.class);

	private static final String BATCH_USER_ID = "BATCH";

	@Resource(name = "glAccountService")
	private GlAccountService glAccountService;

	@Resource(name = "glAccountProcService")
	private GlAccountProcService glAccountProcService;

	/** 기한이 지난 미처리 건을 찾아 로그로 남긴다. */
	public BatchResult checkOverdue(String stdDt) throws Exception {
		BatchResult result = new BatchResult("GlAccount.checkOverdue");
		for (GlAccountVO vo : glAccountProcService.retrieveOverdue(stdDt)) {
			LOGGER.warn("[계정과목] 기한경과 {} 상태={} 기준일={}", vo.getAcctCd(), GlAccountFlow.RULE.stateName(vo.getStatCd()), vo.getUseStartDt());
			result.success();
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 기준일 자료를 연계파일로 내보낸다. */
	public BatchResult exportFile(String stdDt, OutputStream out) throws Exception {
		BatchResult result = new BatchResult("GlAccount.exportFile");
		GlAccountIfRecord record = new GlAccountIfRecord();
		record.write(glAccountProcService.retrieveForExport(stdDt), stdDt, out);
		result.success(record.getTotalCnt());
		LOGGER.info(result.toString());
		return result;
	}

	/** 받은 연계파일을 등록한다. 한 건이 잘못돼도 나머지는 계속 등록한다. */
	public BatchResult importFile(InputStream in) throws Exception {
		BatchResult result = new BatchResult("GlAccount.importFile");
		for (GlAccountVO vo : new GlAccountIfRecord().read(in)) {
			try {
				vo.setRegId(BATCH_USER_ID);
				vo.setUpdId(BATCH_USER_ID);
				glAccountService.insertGlAccount(vo);
				result.success();
			} catch (BizRuleException e) {
				result.fail(vo.getAcctCd(), e.getMessage());
			} catch (DataAccessException e) {
				LOGGER.error("[계정과목] 등록 실패 {}", vo.getAcctCd(), e);
				result.fail(vo.getAcctCd(), "DB 오류");
			}
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 월마감. 기준일이 속한 달의 전월을 마감한다. */
	public BatchResult closePreviousMonth(String stdDt) throws Exception {
		BatchResult result = new BatchResult("GlAccount.closePreviousMonth");
		String closeYm = DtUtil.addYm(stdDt.substring(0, 6), -1);
		try {
			result.success(glAccountProcService.closeMonth(closeYm, batchUser()));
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
