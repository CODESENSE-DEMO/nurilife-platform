package kr.co.nurilife.cpt.sc.batch;

import java.io.InputStream;
import java.io.OutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.sc.service.ScOtpIssueFlow;
import kr.co.nurilife.cpt.sc.service.ScOtpIssueIfRecord;
import kr.co.nurilife.cpt.sc.service.ScOtpIssueProcService;
import kr.co.nurilife.cpt.sc.service.ScOtpIssueService;
import kr.co.nurilife.cpt.sc.service.ScOtpIssueVO;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.DtUtil;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Component;

/**
 * @Class Name : ScOtpIssueBatchJob.java
 * @Description : 인증번호발급 배치 (기한점검/연계/집계)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.24     임재현         최초생성
 * @ 2020.02.03     서준호         CSR-2020-0447 화면 항목 변경
 *
 * @author 누리생명 고객포털 개발팀 (임재현)
 * @since 2018.03.24
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Component("scOtpIssueBatchJob")
public class ScOtpIssueBatchJob {

	private static final Logger LOGGER = LoggerFactory.getLogger(ScOtpIssueBatchJob.class);

	private static final String BATCH_USER_ID = "BATCH";

	@Resource(name = "scOtpIssueService")
	private ScOtpIssueService scOtpIssueService;

	@Resource(name = "scOtpIssueProcService")
	private ScOtpIssueProcService scOtpIssueProcService;

	/** 기한이 지난 미처리 건을 찾아 로그로 남긴다. */
	public BatchResult checkOverdue(String stdDt) throws Exception {
		BatchResult result = new BatchResult("ScOtpIssue.checkOverdue");
		for (ScOtpIssueVO vo : scOtpIssueProcService.retrieveOverdue(stdDt)) {
			LOGGER.warn("[인증번호발급] 기한경과 {} 상태={} 기준일={}", vo.getOtpNo(), ScOtpIssueFlow.RULE.stateName(vo.getStatCd()), vo.getIssueDt());
			result.success();
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 기준일 자료를 연계파일로 내보낸다. */
	public BatchResult exportFile(String stdDt, OutputStream out) throws Exception {
		BatchResult result = new BatchResult("ScOtpIssue.exportFile");
		ScOtpIssueIfRecord record = new ScOtpIssueIfRecord();
		record.write(scOtpIssueProcService.retrieveForExport(stdDt), stdDt, out);
		result.success(record.getTotalCnt());
		LOGGER.info(result.toString());
		return result;
	}

	/** 받은 연계파일을 등록한다. 한 건이 잘못돼도 나머지는 계속 등록한다. */
	public BatchResult importFile(InputStream in) throws Exception {
		BatchResult result = new BatchResult("ScOtpIssue.importFile");
		for (ScOtpIssueVO vo : new ScOtpIssueIfRecord().read(in)) {
			try {
				vo.setRegId(BATCH_USER_ID);
				vo.setUpdId(BATCH_USER_ID);
				scOtpIssueService.registScOtpIssue(vo);
				result.success();
			} catch (BizRuleException e) {
				result.fail(vo.getOtpNo(), e.getMessage());
			} catch (DataAccessException e) {
				LOGGER.error("[인증번호발급] 등록 실패 {}", vo.getOtpNo(), e);
				result.fail(vo.getOtpNo(), "DB 오류");
			}
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 일집계. 전일 마감이 늦게 끝나는 경우를 위해 전일분도 다시 만든다. */
	public BatchResult summarize(String stdDt) throws Exception {
		BatchResult result = new BatchResult("ScOtpIssue.summarize");
		String jobRunNo = "S" + DtUtil.now();
		result.success(scOtpIssueProcService.summarizeDaily(DtUtil.addDays(stdDt, -1), jobRunNo));
		result.success(scOtpIssueProcService.summarizeDaily(stdDt, jobRunNo));
		LOGGER.info(result.toString());
		return result;
	}
}
