package kr.co.nurilife.dws.kp.batch;

import java.io.InputStream;
import java.io.OutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.dws.kp.service.KpPersistencyFlow;
import kr.co.nurilife.dws.kp.service.KpPersistencyIfRecord;
import kr.co.nurilife.dws.kp.service.KpPersistencyProcService;
import kr.co.nurilife.dws.kp.service.KpPersistencyService;
import kr.co.nurilife.dws.kp.service.KpPersistencyVO;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.vo.LoginVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Component;

/**
 * @Class Name : KpPersistencyBatchJob.java
 * @Description : 유지율지표 배치 (기한점검/연계/집계)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.21     윤태식         최초생성
 * @ 2018.01.23     이정민         CSR-2018-0323 컬럼 추가에 따른 수정
 * @ 2019.10.08     조은비         CSR-2019-0827 화면 항목 변경
 * @ 2024.07.06     신미경         CSR-2024-0385 차세대 전환 대응
 *
 * @author 누리생명 정보계시스템 개발팀 (윤태식)
 * @since 2017.01.21
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Component("kpPersistencyBatchJob")
public class KpPersistencyBatchJob {

	private static final Logger LOGGER = LoggerFactory.getLogger(KpPersistencyBatchJob.class);

	private static final String BATCH_USER_ID = "BATCH";

	@Resource(name = "kpPersistencyService")
	private KpPersistencyService kpPersistencyService;

	@Resource(name = "kpPersistencyProcService")
	private KpPersistencyProcService kpPersistencyProcService;

	/** 기한이 지난 미처리 건을 찾아 로그로 남긴다. */
	public BatchResult checkOverdue(String stdDt) throws Exception {
		BatchResult result = new BatchResult("KpPersistency.checkOverdue");
		for (KpPersistencyVO vo : kpPersistencyProcService.retrieveOverdue(stdDt)) {
			LOGGER.warn("[유지율지표] 기한경과 {} 상태={} 기준일={}", vo.getPersistNo(), KpPersistencyFlow.RULE.stateName(vo.getStatCd()), vo.getBaseDt());
			result.success();
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 기준일 자료를 연계파일로 내보낸다. */
	public BatchResult exportFile(String stdDt, OutputStream out) throws Exception {
		BatchResult result = new BatchResult("KpPersistency.exportFile");
		KpPersistencyIfRecord record = new KpPersistencyIfRecord();
		record.write(kpPersistencyProcService.retrieveForExport(stdDt), stdDt, out);
		result.success(record.getTotalCnt());
		LOGGER.info(result.toString());
		return result;
	}

	/** 받은 연계파일을 등록한다. 한 건이 잘못돼도 나머지는 계속 등록한다. */
	public BatchResult importFile(InputStream in) throws Exception {
		BatchResult result = new BatchResult("KpPersistency.importFile");
		for (KpPersistencyVO vo : new KpPersistencyIfRecord().read(in)) {
			try {
				vo.setRegId(BATCH_USER_ID);
				vo.setUpdId(BATCH_USER_ID);
				kpPersistencyService.registKpPersistency(vo);
				result.success();
			} catch (BizRuleException e) {
				result.fail(vo.getPersistNo(), e.getMessage());
			} catch (DataAccessException e) {
				LOGGER.error("[유지율지표] 등록 실패 {}", vo.getPersistNo(), e);
				result.fail(vo.getPersistNo(), "DB 오류");
			}
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 일집계. 전일 마감이 늦게 끝나는 경우를 위해 전일분도 다시 만든다. */
	public BatchResult summarize(String stdDt) throws Exception {
		BatchResult result = new BatchResult("KpPersistency.summarize");
		String jobRunNo = "S" + DtUtil.now();
		result.success(kpPersistencyProcService.summarizeDaily(DtUtil.addDays(stdDt, -1), jobRunNo));
		result.success(kpPersistencyProcService.summarizeDaily(stdDt, jobRunNo));
		LOGGER.info(result.toString());
		return result;
	}

	/** 월마감. 기준일이 속한 달의 전월을 마감한다. */
	public BatchResult closePreviousMonth(String stdDt) throws Exception {
		BatchResult result = new BatchResult("KpPersistency.closePreviousMonth");
		String closeYm = DtUtil.addYm(stdDt.substring(0, 6), -1);
		try {
			result.success(kpPersistencyProcService.closeMonth(closeYm, batchUser()));
		} catch (BizRuleException e) {
			result.fail(closeYm, e.getMessage());
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 원천 파일의 건수/금액과 대사한다. */
	public BatchResult reconcileFile(String stdDt, String srcSysCd, InputStream in) throws Exception {
		BatchResult result = new BatchResult("KpPersistency.reconcileFile");
		KpPersistencyIfRecord record = new KpPersistencyIfRecord();
		record.read(in);
		if (kpPersistencyProcService.reconcile(stdDt, srcSysCd, record.getTotalCnt(), record.getTotalAmt(), batchUser())) {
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
