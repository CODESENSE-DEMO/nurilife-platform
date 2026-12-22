package kr.co.nurilife.dws.ft.batch;

import java.io.InputStream;
import java.io.OutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.dws.ft.service.FtFactAgentFlow;
import kr.co.nurilife.dws.ft.service.FtFactAgentIfRecord;
import kr.co.nurilife.dws.ft.service.FtFactAgentProcService;
import kr.co.nurilife.dws.ft.service.FtFactAgentService;
import kr.co.nurilife.dws.ft.service.FtFactAgentVO;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.vo.LoginVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Component;

/**
 * @Class Name : FtFactAgentBatchJob.java
 * @Description : 설계사실적팩트 배치 (기한점검/연계/집계)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.02     오지은         최초생성
 * @ 2022.03.11     오지은         CSR-2022-0656 운영 오류 수정
 * @ 2022.08.17     임재현         CSR-2022-0846 조회조건 추가
 * @ 2022.11.10     조은비         CSR-2022-0589 화면 항목 변경
 *
 * @author 누리생명 정보계시스템 개발팀 (오지은)
 * @since 2017.01.02
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Component("ftFactAgentBatchJob")
public class FtFactAgentBatchJob {

	private static final Logger LOGGER = LoggerFactory.getLogger(FtFactAgentBatchJob.class);

	private static final String BATCH_USER_ID = "BATCH";

	@Resource(name = "ftFactAgentService")
	private FtFactAgentService ftFactAgentService;

	@Resource(name = "ftFactAgentProcService")
	private FtFactAgentProcService ftFactAgentProcService;

	/** 기한이 지난 미처리 건을 찾아 로그로 남긴다. */
	public BatchResult checkOverdue(String stdDt) throws Exception {
		BatchResult result = new BatchResult("FtFactAgent.checkOverdue");
		for (FtFactAgentVO vo : ftFactAgentProcService.retrieveOverdue(stdDt)) {
			LOGGER.warn("[설계사실적팩트] 기한경과 {} 상태={} 기준일={}", vo.getFactAgentNo(), FtFactAgentFlow.RULE.stateName(vo.getStatCd()), vo.getBaseDt());
			result.success();
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 기준일 자료를 연계파일로 내보낸다. */
	public BatchResult exportFile(String stdDt, OutputStream out) throws Exception {
		BatchResult result = new BatchResult("FtFactAgent.exportFile");
		FtFactAgentIfRecord record = new FtFactAgentIfRecord();
		record.write(ftFactAgentProcService.retrieveForExport(stdDt), stdDt, out);
		result.success(record.getTotalCnt());
		LOGGER.info(result.toString());
		return result;
	}

	/** 받은 연계파일을 등록한다. 한 건이 잘못돼도 나머지는 계속 등록한다. */
	public BatchResult importFile(InputStream in) throws Exception {
		BatchResult result = new BatchResult("FtFactAgent.importFile");
		for (FtFactAgentVO vo : new FtFactAgentIfRecord().read(in)) {
			try {
				vo.setRegId(BATCH_USER_ID);
				vo.setUpdId(BATCH_USER_ID);
				ftFactAgentService.registFtFactAgent(vo);
				result.success();
			} catch (BizRuleException e) {
				result.fail(vo.getFactAgentNo(), e.getMessage());
			} catch (DataAccessException e) {
				LOGGER.error("[설계사실적팩트] 등록 실패 {}", vo.getFactAgentNo(), e);
				result.fail(vo.getFactAgentNo(), "DB 오류");
			}
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 일집계. 전일 마감이 늦게 끝나는 경우를 위해 전일분도 다시 만든다. */
	public BatchResult summarize(String stdDt) throws Exception {
		BatchResult result = new BatchResult("FtFactAgent.summarize");
		String jobRunNo = "S" + DtUtil.now();
		result.success(ftFactAgentProcService.summarizeDaily(DtUtil.addDays(stdDt, -1), jobRunNo));
		result.success(ftFactAgentProcService.summarizeDaily(stdDt, jobRunNo));
		LOGGER.info(result.toString());
		return result;
	}

	/** 월마감. 기준일이 속한 달의 전월을 마감한다. */
	public BatchResult closePreviousMonth(String stdDt) throws Exception {
		BatchResult result = new BatchResult("FtFactAgent.closePreviousMonth");
		String closeYm = DtUtil.addYm(stdDt.substring(0, 6), -1);
		try {
			result.success(ftFactAgentProcService.closeMonth(closeYm, batchUser()));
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
