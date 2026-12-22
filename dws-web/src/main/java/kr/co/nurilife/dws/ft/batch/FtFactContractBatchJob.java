package kr.co.nurilife.dws.ft.batch;

import java.io.InputStream;
import java.io.OutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.dws.ft.service.FtFactContractFlow;
import kr.co.nurilife.dws.ft.service.FtFactContractIfRecord;
import kr.co.nurilife.dws.ft.service.FtFactContractProcService;
import kr.co.nurilife.dws.ft.service.FtFactContractService;
import kr.co.nurilife.dws.ft.service.FtFactContractVO;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.vo.LoginVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Component;

/**
 * @Class Name : FtFactContractBatchJob.java
 * @Description : 계약팩트 배치 (기한점검/연계/집계)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.20     장혜린         최초생성
 * @ 2021.02.07     서준호         CSR-2021-0089 페이징 오류 수정
 * @ 2021.07.17     황보람         CSR-2021-0523 컬럼 추가에 따른 수정
 * @ 2023.10.21     황보람         CSR-2023-0148 권한 체크 추가
 *
 * @author 누리생명 정보계시스템 개발팀 (장혜린)
 * @since 2017.01.20
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Component("ftFactContractBatchJob")
public class FtFactContractBatchJob {

	private static final Logger LOGGER = LoggerFactory.getLogger(FtFactContractBatchJob.class);

	private static final String BATCH_USER_ID = "BATCH";

	@Resource(name = "ftFactContractService")
	private FtFactContractService ftFactContractService;

	@Resource(name = "ftFactContractProcService")
	private FtFactContractProcService ftFactContractProcService;

	/** 기한이 지난 미처리 건을 찾아 로그로 남긴다. */
	public BatchResult checkOverdue(String stdDt) throws Exception {
		BatchResult result = new BatchResult("FtFactContract.checkOverdue");
		for (FtFactContractVO vo : ftFactContractProcService.retrieveOverdue(stdDt)) {
			LOGGER.warn("[계약팩트] 기한경과 {} 상태={} 기준일={}", vo.getFactContNo(), FtFactContractFlow.RULE.stateName(vo.getStatCd()), vo.getBaseDt());
			result.success();
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 기준일 자료를 연계파일로 내보낸다. */
	public BatchResult exportFile(String stdDt, OutputStream out) throws Exception {
		BatchResult result = new BatchResult("FtFactContract.exportFile");
		FtFactContractIfRecord record = new FtFactContractIfRecord();
		record.write(ftFactContractProcService.retrieveForExport(stdDt), stdDt, out);
		result.success(record.getTotalCnt());
		LOGGER.info(result.toString());
		return result;
	}

	/** 받은 연계파일을 등록한다. 한 건이 잘못돼도 나머지는 계속 등록한다. */
	public BatchResult importFile(InputStream in) throws Exception {
		BatchResult result = new BatchResult("FtFactContract.importFile");
		for (FtFactContractVO vo : new FtFactContractIfRecord().read(in)) {
			try {
				vo.setRegId(BATCH_USER_ID);
				vo.setUpdId(BATCH_USER_ID);
				ftFactContractService.registFtFactContract(vo);
				result.success();
			} catch (BizRuleException e) {
				result.fail(vo.getFactContNo(), e.getMessage());
			} catch (DataAccessException e) {
				LOGGER.error("[계약팩트] 등록 실패 {}", vo.getFactContNo(), e);
				result.fail(vo.getFactContNo(), "DB 오류");
			}
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 일집계. 전일 마감이 늦게 끝나는 경우를 위해 전일분도 다시 만든다. */
	public BatchResult summarize(String stdDt) throws Exception {
		BatchResult result = new BatchResult("FtFactContract.summarize");
		String jobRunNo = "S" + DtUtil.now();
		result.success(ftFactContractProcService.summarizeDaily(DtUtil.addDays(stdDt, -1), jobRunNo));
		result.success(ftFactContractProcService.summarizeDaily(stdDt, jobRunNo));
		LOGGER.info(result.toString());
		return result;
	}

	/** 월마감. 기준일이 속한 달의 전월을 마감한다. */
	public BatchResult closePreviousMonth(String stdDt) throws Exception {
		BatchResult result = new BatchResult("FtFactContract.closePreviousMonth");
		String closeYm = DtUtil.addYm(stdDt.substring(0, 6), -1);
		try {
			result.success(ftFactContractProcService.closeMonth(closeYm, batchUser()));
		} catch (BizRuleException e) {
			result.fail(closeYm, e.getMessage());
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 원천 파일의 건수/금액과 대사한다. */
	public BatchResult reconcileFile(String stdDt, String srcSysCd, InputStream in) throws Exception {
		BatchResult result = new BatchResult("FtFactContract.reconcileFile");
		FtFactContractIfRecord record = new FtFactContractIfRecord();
		record.read(in);
		if (ftFactContractProcService.reconcile(stdDt, srcSysCd, record.getTotalCnt(), record.getTotalAmt(), batchUser())) {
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
