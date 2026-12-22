package kr.co.nurilife.cpt.my.batch;

import java.io.InputStream;
import java.io.OutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.my.service.MyCertIssueFlow;
import kr.co.nurilife.cpt.my.service.MyCertIssueIfRecord;
import kr.co.nurilife.cpt.my.service.MyCertIssueProcService;
import kr.co.nurilife.cpt.my.service.MyCertIssueService;
import kr.co.nurilife.cpt.my.service.MyCertIssueVO;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.DtUtil;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Component;

/**
 * @Class Name : MyCertIssueBatchJob.java
 * @Description : 증명서발급 배치 (기한점검/연계/집계)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.12     임재현         최초생성
 * @ 2021.01.21     신미경         CSR-2021-0055 신규 상품 대응
 *
 * @author 누리생명 고객포털 개발팀 (임재현)
 * @since 2018.03.12
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Component("myCertIssueBatchJob")
public class MyCertIssueBatchJob {

	private static final Logger LOGGER = LoggerFactory.getLogger(MyCertIssueBatchJob.class);

	private static final String BATCH_USER_ID = "BATCH";

	@Resource(name = "myCertIssueService")
	private MyCertIssueService myCertIssueService;

	@Resource(name = "myCertIssueProcService")
	private MyCertIssueProcService myCertIssueProcService;

	/** 기한이 지난 미처리 건을 찾아 로그로 남긴다. */
	public BatchResult checkOverdue(String stdDt) throws Exception {
		BatchResult result = new BatchResult("MyCertIssue.checkOverdue");
		for (MyCertIssueVO vo : myCertIssueProcService.retrieveOverdue(stdDt)) {
			LOGGER.warn("[증명서발급] 기한경과 {} 상태={} 기준일={}", vo.getCertNo(), MyCertIssueFlow.RULE.stateName(vo.getStatCd()), vo.getIssueDt());
			result.success();
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 기준일 자료를 연계파일로 내보낸다. */
	public BatchResult exportFile(String stdDt, OutputStream out) throws Exception {
		BatchResult result = new BatchResult("MyCertIssue.exportFile");
		MyCertIssueIfRecord record = new MyCertIssueIfRecord();
		record.write(myCertIssueProcService.retrieveForExport(stdDt), stdDt, out);
		result.success(record.getTotalCnt());
		LOGGER.info(result.toString());
		return result;
	}

	/** 받은 연계파일을 등록한다. 한 건이 잘못돼도 나머지는 계속 등록한다. */
	public BatchResult importFile(InputStream in) throws Exception {
		BatchResult result = new BatchResult("MyCertIssue.importFile");
		for (MyCertIssueVO vo : new MyCertIssueIfRecord().read(in)) {
			try {
				vo.setRegId(BATCH_USER_ID);
				vo.setUpdId(BATCH_USER_ID);
				myCertIssueService.registMyCertIssue(vo);
				result.success();
			} catch (BizRuleException e) {
				result.fail(vo.getCertNo(), e.getMessage());
			} catch (DataAccessException e) {
				LOGGER.error("[증명서발급] 등록 실패 {}", vo.getCertNo(), e);
				result.fail(vo.getCertNo(), "DB 오류");
			}
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 일집계. 전일 마감이 늦게 끝나는 경우를 위해 전일분도 다시 만든다. */
	public BatchResult summarize(String stdDt) throws Exception {
		BatchResult result = new BatchResult("MyCertIssue.summarize");
		String jobRunNo = "S" + DtUtil.now();
		result.success(myCertIssueProcService.summarizeDaily(DtUtil.addDays(stdDt, -1), jobRunNo));
		result.success(myCertIssueProcService.summarizeDaily(stdDt, jobRunNo));
		LOGGER.info(result.toString());
		return result;
	}
}
