package kr.co.nurilife.fis.iv.batch;

import java.io.InputStream;
import java.io.OutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.fis.iv.service.IvLoanFlow;
import kr.co.nurilife.fis.iv.service.IvLoanIfRecord;
import kr.co.nurilife.fis.iv.service.IvLoanProcService;
import kr.co.nurilife.fis.iv.service.IvLoanService;
import kr.co.nurilife.fis.iv.service.IvLoanVO;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.vo.LoginVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Component;

/**
 * @Class Name : IvLoanBatchJob.java
 * @Description : 대출자산 배치 (기한점검/연계/집계)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.19     강민호         최초생성
 * @ 2019.05.02     신미경         CSR-2019-0183 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 회계·결산시스템 개발팀 (강민호)
 * @since 2012.04.19
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Component("ivLoanBatchJob")
public class IvLoanBatchJob {

	private static final Logger LOGGER = LoggerFactory.getLogger(IvLoanBatchJob.class);

	private static final String BATCH_USER_ID = "BATCH";

	@Resource(name = "ivLoanService")
	private IvLoanService ivLoanService;

	@Resource(name = "ivLoanProcService")
	private IvLoanProcService ivLoanProcService;

	/** 기한이 지난 미처리 건을 찾아 로그로 남긴다. */
	public BatchResult checkOverdue(String stdDt) throws Exception {
		BatchResult result = new BatchResult("IvLoan.checkOverdue");
		for (IvLoanVO vo : ivLoanProcService.retrieveOverdue(stdDt)) {
			LOGGER.warn("[대출자산] 기한경과 {} 상태={} 기준일={}", vo.getLoanNo(), IvLoanFlow.RULE.stateName(vo.getStatCd()), vo.getExecDt());
			result.success();
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 기준일 자료를 연계파일로 내보낸다. */
	public BatchResult exportFile(String stdDt, OutputStream out) throws Exception {
		BatchResult result = new BatchResult("IvLoan.exportFile");
		IvLoanIfRecord record = new IvLoanIfRecord();
		record.write(ivLoanProcService.retrieveForExport(stdDt), stdDt, out);
		result.success(record.getTotalCnt());
		LOGGER.info(result.toString());
		return result;
	}

	/** 받은 연계파일을 등록한다. 한 건이 잘못돼도 나머지는 계속 등록한다. */
	public BatchResult importFile(InputStream in) throws Exception {
		BatchResult result = new BatchResult("IvLoan.importFile");
		for (IvLoanVO vo : new IvLoanIfRecord().read(in)) {
			try {
				vo.setRegId(BATCH_USER_ID);
				vo.setUpdId(BATCH_USER_ID);
				ivLoanService.insertIvLoan(vo);
				result.success();
			} catch (BizRuleException e) {
				result.fail(vo.getLoanNo(), e.getMessage());
			} catch (DataAccessException e) {
				LOGGER.error("[대출자산] 등록 실패 {}", vo.getLoanNo(), e);
				result.fail(vo.getLoanNo(), "DB 오류");
			}
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 월마감. 기준일이 속한 달의 전월을 마감한다. */
	public BatchResult closePreviousMonth(String stdDt) throws Exception {
		BatchResult result = new BatchResult("IvLoan.closePreviousMonth");
		String closeYm = DtUtil.addYm(stdDt.substring(0, 6), -1);
		try {
			result.success(ivLoanProcService.closeMonth(closeYm, batchUser()));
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
