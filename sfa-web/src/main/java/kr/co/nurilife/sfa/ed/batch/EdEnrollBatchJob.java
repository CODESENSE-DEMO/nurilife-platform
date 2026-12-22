package kr.co.nurilife.sfa.ed.batch;

import java.io.InputStream;
import java.io.OutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.ed.service.EdEnrollFlow;
import kr.co.nurilife.sfa.ed.service.EdEnrollIfRecord;
import kr.co.nurilife.sfa.ed.service.EdEnrollProcService;
import kr.co.nurilife.sfa.ed.service.EdEnrollService;
import kr.co.nurilife.sfa.ed.service.EdEnrollVO;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Component;

/**
 * @Class Name : EdEnrollBatchJob.java
 * @Description : 수강신청 배치 (기한점검/연계/집계)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.11     황보람         최초생성
 * @ 2020.06.16     권혁진         CSR-2020-0497 컬럼 추가에 따른 수정
 * @ 2024.09.21     강민호         CSR-2024-0413 상품 개정 반영
 *
 * @author 누리생명 영업지원시스템 개발팀 (황보람)
 * @since 2015.07.11
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Component("edEnrollBatchJob")
public class EdEnrollBatchJob {

	private static final Logger LOGGER = LoggerFactory.getLogger(EdEnrollBatchJob.class);

	private static final String BATCH_USER_ID = "BATCH";

	@Resource(name = "edEnrollService")
	private EdEnrollService edEnrollService;

	@Resource(name = "edEnrollProcService")
	private EdEnrollProcService edEnrollProcService;

	/** 기한이 지난 미처리 건을 찾아 로그로 남긴다. */
	public BatchResult checkOverdue(String stdDt) throws Exception {
		BatchResult result = new BatchResult("EdEnroll.checkOverdue");
		for (EdEnrollVO vo : edEnrollProcService.retrieveOverdue(stdDt)) {
			LOGGER.warn("[수강신청] 기한경과 {} 상태={} 기준일={}", vo.getEnrollNo(), EdEnrollFlow.RULE.stateName(vo.getStatCd()), vo.getApplyDt());
			result.success();
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 기준일 자료를 연계파일로 내보낸다. */
	public BatchResult exportFile(String stdDt, OutputStream out) throws Exception {
		BatchResult result = new BatchResult("EdEnroll.exportFile");
		EdEnrollIfRecord record = new EdEnrollIfRecord();
		record.write(edEnrollProcService.retrieveForExport(stdDt), stdDt, out);
		result.success(record.getTotalCnt());
		LOGGER.info(result.toString());
		return result;
	}

	/** 받은 연계파일을 등록한다. 한 건이 잘못돼도 나머지는 계속 등록한다. */
	public BatchResult importFile(InputStream in) throws Exception {
		BatchResult result = new BatchResult("EdEnroll.importFile");
		for (EdEnrollVO vo : new EdEnrollIfRecord().read(in)) {
			try {
				vo.setRegId(BATCH_USER_ID);
				vo.setUpdId(BATCH_USER_ID);
				edEnrollService.registEdEnroll(vo);
				result.success();
			} catch (BizRuleException e) {
				result.fail(vo.getEnrollNo(), e.getMessage());
			} catch (DataAccessException e) {
				LOGGER.error("[수강신청] 등록 실패 {}", vo.getEnrollNo(), e);
				result.fail(vo.getEnrollNo(), "DB 오류");
			}
		}
		LOGGER.info(result.toString());
		return result;
	}
}
