package kr.co.nurilife.ccs.ct.batch;

import java.io.InputStream;
import java.io.OutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.ct.service.CtConsultFlow;
import kr.co.nurilife.ccs.ct.service.CtConsultIfRecord;
import kr.co.nurilife.ccs.ct.service.CtConsultProcService;
import kr.co.nurilife.ccs.ct.service.CtConsultService;
import kr.co.nurilife.ccs.ct.service.CtConsultVO;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Component;

/**
 * @Class Name : CtConsultBatchJob.java
 * @Description : 상담이력 배치 (기한점검/연계/집계)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.09     윤태식         최초생성
 * @ 2016.07.08     신미경         CSR-2016-0518 불필요 로그 정리
 * @ 2019.10.08     김성훈         CSR-2019-0730 성능 개선(인덱스 힌트 추가)
 * @ 2023.01.10     장혜린         CSR-2023-0474 검색조건 기본값 변경
 * @ 2024.05.04     이정민         CSR-2024-0842 불필요 로그 정리
 *
 * @author 누리생명 콜센터시스템 개발팀 (윤태식)
 * @since 2013.09.09
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Component("ctConsultBatchJob")
public class CtConsultBatchJob {

	private static final Logger LOGGER = LoggerFactory.getLogger(CtConsultBatchJob.class);

	private static final String BATCH_USER_ID = "BATCH";

	@Resource(name = "ctConsultService")
	private CtConsultService ctConsultService;

	@Resource(name = "ctConsultProcService")
	private CtConsultProcService ctConsultProcService;

	/** 기한이 지난 미처리 건을 찾아 로그로 남긴다. */
	public BatchResult checkOverdue(String stdDt) throws Exception {
		BatchResult result = new BatchResult("CtConsult.checkOverdue");
		for (CtConsultVO vo : ctConsultProcService.retrieveOverdue(stdDt)) {
			LOGGER.warn("[상담이력] 기한경과 {} 상태={} 기준일={}", vo.getConsultNo(), CtConsultFlow.RULE.stateName(vo.getStatCd()), vo.getConsultDt());
			result.success();
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 기준일 자료를 연계파일로 내보낸다. */
	public BatchResult exportFile(String stdDt, OutputStream out) throws Exception {
		BatchResult result = new BatchResult("CtConsult.exportFile");
		CtConsultIfRecord record = new CtConsultIfRecord();
		record.write(ctConsultProcService.retrieveForExport(stdDt), stdDt, out);
		result.success(record.getTotalCnt());
		LOGGER.info(result.toString());
		return result;
	}

	/** 받은 연계파일을 등록한다. 한 건이 잘못돼도 나머지는 계속 등록한다. */
	public BatchResult importFile(InputStream in) throws Exception {
		BatchResult result = new BatchResult("CtConsult.importFile");
		for (CtConsultVO vo : new CtConsultIfRecord().read(in)) {
			try {
				vo.setRegId(BATCH_USER_ID);
				vo.setUpdId(BATCH_USER_ID);
				ctConsultService.insertCtConsult(vo);
				result.success();
			} catch (BizRuleException e) {
				result.fail(vo.getConsultNo(), e.getMessage());
			} catch (DataAccessException e) {
				LOGGER.error("[상담이력] 등록 실패 {}", vo.getConsultNo(), e);
				result.fail(vo.getConsultNo(), "DB 오류");
			}
		}
		LOGGER.info(result.toString());
		return result;
	}
}
