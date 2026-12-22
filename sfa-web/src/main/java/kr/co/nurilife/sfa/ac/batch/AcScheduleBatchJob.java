package kr.co.nurilife.sfa.ac.batch;

import java.io.InputStream;
import java.io.OutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.ac.service.AcScheduleFlow;
import kr.co.nurilife.sfa.ac.service.AcScheduleIfRecord;
import kr.co.nurilife.sfa.ac.service.AcScheduleProcService;
import kr.co.nurilife.sfa.ac.service.AcScheduleService;
import kr.co.nurilife.sfa.ac.service.AcScheduleVO;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.DtUtil;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Component;

/**
 * @Class Name : AcScheduleBatchJob.java
 * @Description : 영업일정 배치 (기한점검/연계/집계)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.13     정수진         최초생성
 * @ 2017.03.16     김성훈         CSR-2017-0162 검색조건 기본값 변경
 * @ 2019.11.03     윤태식         CSR-2019-0705 상품 개정 반영
 * @ 2020.01.17     박지영         CSR-2020-0415 신규 상품 대응
 * @ 2022.10.03     최동욱         CSR-2022-0289 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 영업지원시스템 개발팀 (정수진)
 * @since 2015.07.13
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Component("acScheduleBatchJob")
public class AcScheduleBatchJob {

	private static final Logger LOGGER = LoggerFactory.getLogger(AcScheduleBatchJob.class);

	private static final String BATCH_USER_ID = "BATCH";

	@Resource(name = "acScheduleService")
	private AcScheduleService acScheduleService;

	@Resource(name = "acScheduleProcService")
	private AcScheduleProcService acScheduleProcService;

	/** 기한이 지난 미처리 건을 찾아 로그로 남긴다. */
	public BatchResult checkOverdue(String stdDt) throws Exception {
		BatchResult result = new BatchResult("AcSchedule.checkOverdue");
		for (AcScheduleVO vo : acScheduleProcService.retrieveOverdue(stdDt)) {
			LOGGER.warn("[영업일정] 기한경과 {} 상태={} 기준일={}", vo.getScheduleNo(), AcScheduleFlow.RULE.stateName(vo.getStatCd()), vo.getStartDt());
			result.success();
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 기준일 자료를 연계파일로 내보낸다. */
	public BatchResult exportFile(String stdDt, OutputStream out) throws Exception {
		BatchResult result = new BatchResult("AcSchedule.exportFile");
		AcScheduleIfRecord record = new AcScheduleIfRecord();
		record.write(acScheduleProcService.retrieveForExport(stdDt), stdDt, out);
		result.success(record.getTotalCnt());
		LOGGER.info(result.toString());
		return result;
	}

	/** 받은 연계파일을 등록한다. 한 건이 잘못돼도 나머지는 계속 등록한다. */
	public BatchResult importFile(InputStream in) throws Exception {
		BatchResult result = new BatchResult("AcSchedule.importFile");
		for (AcScheduleVO vo : new AcScheduleIfRecord().read(in)) {
			try {
				vo.setRegId(BATCH_USER_ID);
				vo.setUpdId(BATCH_USER_ID);
				acScheduleService.registAcSchedule(vo);
				result.success();
			} catch (BizRuleException e) {
				result.fail(vo.getScheduleNo(), e.getMessage());
			} catch (DataAccessException e) {
				LOGGER.error("[영업일정] 등록 실패 {}", vo.getScheduleNo(), e);
				result.fail(vo.getScheduleNo(), "DB 오류");
			}
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 일집계. 전일 마감이 늦게 끝나는 경우를 위해 전일분도 다시 만든다. */
	public BatchResult summarize(String stdDt) throws Exception {
		BatchResult result = new BatchResult("AcSchedule.summarize");
		String jobRunNo = "S" + DtUtil.now();
		result.success(acScheduleProcService.summarizeDaily(DtUtil.addDays(stdDt, -1), jobRunNo));
		result.success(acScheduleProcService.summarizeDaily(stdDt, jobRunNo));
		LOGGER.info(result.toString());
		return result;
	}
}
