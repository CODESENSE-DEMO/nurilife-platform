package kr.co.nurilife.dws.ft.batch;

import java.io.InputStream;
import java.io.OutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.dws.ft.service.FtFactClaimFlow;
import kr.co.nurilife.dws.ft.service.FtFactClaimIfRecord;
import kr.co.nurilife.dws.ft.service.FtFactClaimProcService;
import kr.co.nurilife.dws.ft.service.FtFactClaimService;
import kr.co.nurilife.dws.ft.service.FtFactClaimVO;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.vo.LoginVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Component;

/**
 * @Class Name : FtFactClaimBatchJob.java
 * @Description : 보험금팩트 배치 (기한점검/연계/집계)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.23     권혁진         최초생성
 * @ 2019.07.07     조은비         CSR-2019-0188 상품 개정 반영
 * @ 2022.07.10     권혁진         CSR-2022-0559 권한 체크 추가
 * @ 2024.01.23     강민호         CSR-2024-0385 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 정보계시스템 개발팀 (권혁진)
 * @since 2017.01.23
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Component("ftFactClaimBatchJob")
public class FtFactClaimBatchJob {

	private static final Logger LOGGER = LoggerFactory.getLogger(FtFactClaimBatchJob.class);

	private static final String BATCH_USER_ID = "BATCH";

	@Resource(name = "ftFactClaimService")
	private FtFactClaimService ftFactClaimService;

	@Resource(name = "ftFactClaimProcService")
	private FtFactClaimProcService ftFactClaimProcService;

	/** 기한이 지난 미처리 건을 찾아 로그로 남긴다. */
	public BatchResult checkOverdue(String stdDt) throws Exception {
		BatchResult result = new BatchResult("FtFactClaim.checkOverdue");
		for (FtFactClaimVO vo : ftFactClaimProcService.retrieveOverdue(stdDt)) {
			LOGGER.warn("[보험금팩트] 기한경과 {} 상태={} 기준일={}", vo.getFactClaimNo(), FtFactClaimFlow.RULE.stateName(vo.getStatCd()), vo.getBaseDt());
			result.success();
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 기준일 자료를 연계파일로 내보낸다. */
	public BatchResult exportFile(String stdDt, OutputStream out) throws Exception {
		BatchResult result = new BatchResult("FtFactClaim.exportFile");
		FtFactClaimIfRecord record = new FtFactClaimIfRecord();
		record.write(ftFactClaimProcService.retrieveForExport(stdDt), stdDt, out);
		result.success(record.getTotalCnt());
		LOGGER.info(result.toString());
		return result;
	}

	/** 받은 연계파일을 등록한다. 한 건이 잘못돼도 나머지는 계속 등록한다. */
	public BatchResult importFile(InputStream in) throws Exception {
		BatchResult result = new BatchResult("FtFactClaim.importFile");
		for (FtFactClaimVO vo : new FtFactClaimIfRecord().read(in)) {
			try {
				vo.setRegId(BATCH_USER_ID);
				vo.setUpdId(BATCH_USER_ID);
				ftFactClaimService.registFtFactClaim(vo);
				result.success();
			} catch (BizRuleException e) {
				result.fail(vo.getFactClaimNo(), e.getMessage());
			} catch (DataAccessException e) {
				LOGGER.error("[보험금팩트] 등록 실패 {}", vo.getFactClaimNo(), e);
				result.fail(vo.getFactClaimNo(), "DB 오류");
			}
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 일집계. 전일 마감이 늦게 끝나는 경우를 위해 전일분도 다시 만든다. */
	public BatchResult summarize(String stdDt) throws Exception {
		BatchResult result = new BatchResult("FtFactClaim.summarize");
		String jobRunNo = "S" + DtUtil.now();
		result.success(ftFactClaimProcService.summarizeDaily(DtUtil.addDays(stdDt, -1), jobRunNo));
		result.success(ftFactClaimProcService.summarizeDaily(stdDt, jobRunNo));
		LOGGER.info(result.toString());
		return result;
	}

	/** 월마감. 기준일이 속한 달의 전월을 마감한다. */
	public BatchResult closePreviousMonth(String stdDt) throws Exception {
		BatchResult result = new BatchResult("FtFactClaim.closePreviousMonth");
		String closeYm = DtUtil.addYm(stdDt.substring(0, 6), -1);
		try {
			result.success(ftFactClaimProcService.closeMonth(closeYm, batchUser()));
		} catch (BizRuleException e) {
			result.fail(closeYm, e.getMessage());
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 원천 파일의 건수/금액과 대사한다. */
	public BatchResult reconcileFile(String stdDt, String srcSysCd, InputStream in) throws Exception {
		BatchResult result = new BatchResult("FtFactClaim.reconcileFile");
		FtFactClaimIfRecord record = new FtFactClaimIfRecord();
		record.read(in);
		if (ftFactClaimProcService.reconcile(stdDt, srcSysCd, record.getTotalCnt(), record.getTotalAmt(), batchUser())) {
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
