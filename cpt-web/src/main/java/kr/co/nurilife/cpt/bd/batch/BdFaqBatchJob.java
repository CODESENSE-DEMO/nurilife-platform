package kr.co.nurilife.cpt.bd.batch;

import java.io.InputStream;
import java.io.OutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.bd.service.BdFaqFlow;
import kr.co.nurilife.cpt.bd.service.BdFaqIfRecord;
import kr.co.nurilife.cpt.bd.service.BdFaqProcService;
import kr.co.nurilife.cpt.bd.service.BdFaqService;
import kr.co.nurilife.cpt.bd.service.BdFaqVO;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.DtUtil;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Component;

/**
 * @Class Name : BdFaqBatchJob.java
 * @Description : 자주묻는질문 배치 (기한점검/연계/집계)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.14     이정민         최초생성
 * @ 2019.05.02     황보람         CSR-2019-0688 권한 체크 추가
 * @ 2020.11.17     권혁진         CSR-2020-0131 신규 상품 대응
 * @ 2024.03.06     정수진         CSR-2024-0322 컬럼 추가에 따른 수정
 *
 * @author 누리생명 고객포털 개발팀 (이정민)
 * @since 2018.03.14
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Component("bdFaqBatchJob")
public class BdFaqBatchJob {

	private static final Logger LOGGER = LoggerFactory.getLogger(BdFaqBatchJob.class);

	private static final String BATCH_USER_ID = "BATCH";

	@Resource(name = "bdFaqService")
	private BdFaqService bdFaqService;

	@Resource(name = "bdFaqProcService")
	private BdFaqProcService bdFaqProcService;

	/** 기한이 지난 미처리 건을 찾아 로그로 남긴다. */
	public BatchResult checkOverdue(String stdDt) throws Exception {
		BatchResult result = new BatchResult("BdFaq.checkOverdue");
		for (BdFaqVO vo : bdFaqProcService.retrieveOverdue(stdDt)) {
			LOGGER.warn("[자주묻는질문] 기한경과 {} 상태={} 기준일={}", vo.getFaqNo(), BdFaqFlow.RULE.stateName(vo.getStatCd()), vo.getApplyDt());
			result.success();
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 기준일 자료를 연계파일로 내보낸다. */
	public BatchResult exportFile(String stdDt, OutputStream out) throws Exception {
		BatchResult result = new BatchResult("BdFaq.exportFile");
		BdFaqIfRecord record = new BdFaqIfRecord();
		record.write(bdFaqProcService.retrieveForExport(stdDt), stdDt, out);
		result.success(record.getTotalCnt());
		LOGGER.info(result.toString());
		return result;
	}

	/** 받은 연계파일을 등록한다. 한 건이 잘못돼도 나머지는 계속 등록한다. */
	public BatchResult importFile(InputStream in) throws Exception {
		BatchResult result = new BatchResult("BdFaq.importFile");
		for (BdFaqVO vo : new BdFaqIfRecord().read(in)) {
			try {
				vo.setRegId(BATCH_USER_ID);
				vo.setUpdId(BATCH_USER_ID);
				bdFaqService.registBdFaq(vo);
				result.success();
			} catch (BizRuleException e) {
				result.fail(vo.getFaqNo(), e.getMessage());
			} catch (DataAccessException e) {
				LOGGER.error("[자주묻는질문] 등록 실패 {}", vo.getFaqNo(), e);
				result.fail(vo.getFaqNo(), "DB 오류");
			}
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 일집계. 전일 마감이 늦게 끝나는 경우를 위해 전일분도 다시 만든다. */
	public BatchResult summarize(String stdDt) throws Exception {
		BatchResult result = new BatchResult("BdFaq.summarize");
		String jobRunNo = "S" + DtUtil.now();
		result.success(bdFaqProcService.summarizeDaily(DtUtil.addDays(stdDt, -1), jobRunNo));
		result.success(bdFaqProcService.summarizeDaily(stdDt, jobRunNo));
		LOGGER.info(result.toString());
		return result;
	}
}
