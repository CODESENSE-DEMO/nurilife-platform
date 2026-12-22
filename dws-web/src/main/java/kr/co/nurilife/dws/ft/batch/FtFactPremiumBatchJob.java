package kr.co.nurilife.dws.ft.batch;

import java.io.InputStream;
import java.io.OutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.dws.ft.service.FtFactPremiumFlow;
import kr.co.nurilife.dws.ft.service.FtFactPremiumIfRecord;
import kr.co.nurilife.dws.ft.service.FtFactPremiumProcService;
import kr.co.nurilife.dws.ft.service.FtFactPremiumService;
import kr.co.nurilife.dws.ft.service.FtFactPremiumVO;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.vo.LoginVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Component;

/**
 * @Class Name : FtFactPremiumBatchJob.java
 * @Description : 수입보험료팩트 배치 (기한점검/연계/집계)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.22     권혁진         최초생성
 * @ 2018.10.16     장혜린         CSR-2018-0451 검색조건 기본값 변경
 * @ 2022.02.16     황보람         CSR-2022-0135 컬럼 추가에 따른 수정
 * @ 2022.06.27     서준호         CSR-2022-0082 검색조건 기본값 변경
 *
 * @author 누리생명 정보계시스템 개발팀 (권혁진)
 * @since 2017.01.22
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Component("ftFactPremiumBatchJob")
public class FtFactPremiumBatchJob {

	private static final Logger LOGGER = LoggerFactory.getLogger(FtFactPremiumBatchJob.class);

	private static final String BATCH_USER_ID = "BATCH";

	@Resource(name = "ftFactPremiumService")
	private FtFactPremiumService ftFactPremiumService;

	@Resource(name = "ftFactPremiumProcService")
	private FtFactPremiumProcService ftFactPremiumProcService;

	/** 기한이 지난 미처리 건을 찾아 로그로 남긴다. */
	public BatchResult checkOverdue(String stdDt) throws Exception {
		BatchResult result = new BatchResult("FtFactPremium.checkOverdue");
		for (FtFactPremiumVO vo : ftFactPremiumProcService.retrieveOverdue(stdDt)) {
			LOGGER.warn("[수입보험료팩트] 기한경과 {} 상태={} 기준일={}", vo.getFactPremNo(), FtFactPremiumFlow.RULE.stateName(vo.getStatCd()), vo.getBaseDt());
			result.success();
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 기준일 자료를 연계파일로 내보낸다. */
	public BatchResult exportFile(String stdDt, OutputStream out) throws Exception {
		BatchResult result = new BatchResult("FtFactPremium.exportFile");
		FtFactPremiumIfRecord record = new FtFactPremiumIfRecord();
		record.write(ftFactPremiumProcService.retrieveForExport(stdDt), stdDt, out);
		result.success(record.getTotalCnt());
		LOGGER.info(result.toString());
		return result;
	}

	/** 받은 연계파일을 등록한다. 한 건이 잘못돼도 나머지는 계속 등록한다. */
	public BatchResult importFile(InputStream in) throws Exception {
		BatchResult result = new BatchResult("FtFactPremium.importFile");
		for (FtFactPremiumVO vo : new FtFactPremiumIfRecord().read(in)) {
			try {
				vo.setRegId(BATCH_USER_ID);
				vo.setUpdId(BATCH_USER_ID);
				ftFactPremiumService.registFtFactPremium(vo);
				result.success();
			} catch (BizRuleException e) {
				result.fail(vo.getFactPremNo(), e.getMessage());
			} catch (DataAccessException e) {
				LOGGER.error("[수입보험료팩트] 등록 실패 {}", vo.getFactPremNo(), e);
				result.fail(vo.getFactPremNo(), "DB 오류");
			}
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 일집계. 전일 마감이 늦게 끝나는 경우를 위해 전일분도 다시 만든다. */
	public BatchResult summarize(String stdDt) throws Exception {
		BatchResult result = new BatchResult("FtFactPremium.summarize");
		String jobRunNo = "S" + DtUtil.now();
		result.success(ftFactPremiumProcService.summarizeDaily(DtUtil.addDays(stdDt, -1), jobRunNo));
		result.success(ftFactPremiumProcService.summarizeDaily(stdDt, jobRunNo));
		LOGGER.info(result.toString());
		return result;
	}

	/** 월마감. 기준일이 속한 달의 전월을 마감한다. */
	public BatchResult closePreviousMonth(String stdDt) throws Exception {
		BatchResult result = new BatchResult("FtFactPremium.closePreviousMonth");
		String closeYm = DtUtil.addYm(stdDt.substring(0, 6), -1);
		try {
			result.success(ftFactPremiumProcService.closeMonth(closeYm, batchUser()));
		} catch (BizRuleException e) {
			result.fail(closeYm, e.getMessage());
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 원천 파일의 건수/금액과 대사한다. */
	public BatchResult reconcileFile(String stdDt, String srcSysCd, InputStream in) throws Exception {
		BatchResult result = new BatchResult("FtFactPremium.reconcileFile");
		FtFactPremiumIfRecord record = new FtFactPremiumIfRecord();
		record.read(in);
		if (ftFactPremiumProcService.reconcile(stdDt, srcSysCd, record.getTotalCnt(), record.getTotalAmt(), batchUser())) {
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
