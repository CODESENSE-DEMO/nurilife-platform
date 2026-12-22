package kr.co.nurilife.sfa.ac.batch;

import java.io.InputStream;
import java.io.OutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.ac.service.AcVisitFlow;
import kr.co.nurilife.sfa.ac.service.AcVisitIfRecord;
import kr.co.nurilife.sfa.ac.service.AcVisitProcService;
import kr.co.nurilife.sfa.ac.service.AcVisitService;
import kr.co.nurilife.sfa.ac.service.AcVisitVO;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.DtUtil;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Component;

/**
 * @Class Name : AcVisitBatchJob.java
 * @Description : 방문활동 배치 (기한점검/연계/집계)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.08     강민호         최초생성
 * @ 2016.11.05     최동욱         CSR-2016-0336 검색조건 기본값 변경
 * @ 2017.10.14     박지영         CSR-2017-0457 금감원 지적사항 반영
 * @ 2018.08.12     서준호         CSR-2018-0746 금감원 지적사항 반영
 * @ 2023.07.04     최동욱         CSR-2023-0382 검색조건 기본값 변경
 *
 * @author 누리생명 영업지원시스템 개발팀 (강민호)
 * @since 2015.07.08
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Component("acVisitBatchJob")
public class AcVisitBatchJob {

	private static final Logger LOGGER = LoggerFactory.getLogger(AcVisitBatchJob.class);

	private static final String BATCH_USER_ID = "BATCH";

	@Resource(name = "acVisitService")
	private AcVisitService acVisitService;

	@Resource(name = "acVisitProcService")
	private AcVisitProcService acVisitProcService;

	/** 기한이 지난 미처리 건을 찾아 로그로 남긴다. */
	public BatchResult checkOverdue(String stdDt) throws Exception {
		BatchResult result = new BatchResult("AcVisit.checkOverdue");
		for (AcVisitVO vo : acVisitProcService.retrieveOverdue(stdDt)) {
			LOGGER.warn("[방문활동] 기한경과 {} 상태={} 기준일={}", vo.getVisitNo(), AcVisitFlow.RULE.stateName(vo.getStatCd()), vo.getVisitDt());
			result.success();
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 기준일 자료를 연계파일로 내보낸다. */
	public BatchResult exportFile(String stdDt, OutputStream out) throws Exception {
		BatchResult result = new BatchResult("AcVisit.exportFile");
		AcVisitIfRecord record = new AcVisitIfRecord();
		record.write(acVisitProcService.retrieveForExport(stdDt), stdDt, out);
		result.success(record.getTotalCnt());
		LOGGER.info(result.toString());
		return result;
	}

	/** 받은 연계파일을 등록한다. 한 건이 잘못돼도 나머지는 계속 등록한다. */
	public BatchResult importFile(InputStream in) throws Exception {
		BatchResult result = new BatchResult("AcVisit.importFile");
		for (AcVisitVO vo : new AcVisitIfRecord().read(in)) {
			try {
				vo.setRegId(BATCH_USER_ID);
				vo.setUpdId(BATCH_USER_ID);
				acVisitService.registAcVisit(vo);
				result.success();
			} catch (BizRuleException e) {
				result.fail(vo.getVisitNo(), e.getMessage());
			} catch (DataAccessException e) {
				LOGGER.error("[방문활동] 등록 실패 {}", vo.getVisitNo(), e);
				result.fail(vo.getVisitNo(), "DB 오류");
			}
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 일집계. 전일 마감이 늦게 끝나는 경우를 위해 전일분도 다시 만든다. */
	public BatchResult summarize(String stdDt) throws Exception {
		BatchResult result = new BatchResult("AcVisit.summarize");
		String jobRunNo = "S" + DtUtil.now();
		result.success(acVisitProcService.summarizeDaily(DtUtil.addDays(stdDt, -1), jobRunNo));
		result.success(acVisitProcService.summarizeDaily(stdDt, jobRunNo));
		LOGGER.info(result.toString());
		return result;
	}
}
