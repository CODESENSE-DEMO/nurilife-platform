package kr.co.nurilife.fis.ap.batch;

import java.io.InputStream;
import java.io.OutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.fis.ap.service.ApPayReqFlow;
import kr.co.nurilife.fis.ap.service.ApPayReqIfRecord;
import kr.co.nurilife.fis.ap.service.ApPayReqProcService;
import kr.co.nurilife.fis.ap.service.ApPayReqService;
import kr.co.nurilife.fis.ap.service.ApPayReqVO;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Component;

/**
 * @Class Name : ApPayReqBatchJob.java
 * @Description : 지급요청 배치 (기한점검/연계/집계)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.12     신미경         최초생성
 * @ 2014.08.11     이정민         CSR-2014-0031 조회조건 추가
 * @ 2015.10.16     신미경         CSR-2015-0138 권한 체크 추가
 * @ 2018.08.23     신미경         CSR-2018-0170 예외처리 보완
 * @ 2024.06.15     정수진         CSR-2024-0848 검색조건 기본값 변경
 *
 * @author 누리생명 회계·결산시스템 개발팀 (신미경)
 * @since 2012.04.12
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Component("apPayReqBatchJob")
public class ApPayReqBatchJob {

	private static final Logger LOGGER = LoggerFactory.getLogger(ApPayReqBatchJob.class);

	private static final String BATCH_USER_ID = "BATCH";

	@Resource(name = "apPayReqService")
	private ApPayReqService apPayReqService;

	@Resource(name = "apPayReqProcService")
	private ApPayReqProcService apPayReqProcService;

	/** 기한이 지난 미처리 건을 찾아 로그로 남긴다. */
	public BatchResult checkOverdue(String stdDt) throws Exception {
		BatchResult result = new BatchResult("ApPayReq.checkOverdue");
		for (ApPayReqVO vo : apPayReqProcService.retrieveOverdue(stdDt)) {
			LOGGER.warn("[지급요청] 기한경과 {} 상태={} 기준일={}", vo.getPayReqNo(), ApPayReqFlow.RULE.stateName(vo.getStatCd()), vo.getReqDt());
			result.success();
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 기준일 자료를 연계파일로 내보낸다. */
	public BatchResult exportFile(String stdDt, OutputStream out) throws Exception {
		BatchResult result = new BatchResult("ApPayReq.exportFile");
		ApPayReqIfRecord record = new ApPayReqIfRecord();
		record.write(apPayReqProcService.retrieveForExport(stdDt), stdDt, out);
		result.success(record.getTotalCnt());
		LOGGER.info(result.toString());
		return result;
	}

	/** 받은 연계파일을 등록한다. 한 건이 잘못돼도 나머지는 계속 등록한다. */
	public BatchResult importFile(InputStream in) throws Exception {
		BatchResult result = new BatchResult("ApPayReq.importFile");
		for (ApPayReqVO vo : new ApPayReqIfRecord().read(in)) {
			try {
				vo.setRegId(BATCH_USER_ID);
				vo.setUpdId(BATCH_USER_ID);
				apPayReqService.insertApPayReq(vo);
				result.success();
			} catch (BizRuleException e) {
				result.fail(vo.getPayReqNo(), e.getMessage());
			} catch (DataAccessException e) {
				LOGGER.error("[지급요청] 등록 실패 {}", vo.getPayReqNo(), e);
				result.fail(vo.getPayReqNo(), "DB 오류");
			}
		}
		LOGGER.info(result.toString());
		return result;
	}
}
