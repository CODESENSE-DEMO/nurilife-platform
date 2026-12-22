package kr.co.nurilife.sfa.ac.batch;

import java.io.InputStream;
import java.io.OutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.ac.service.AcCustNoteFlow;
import kr.co.nurilife.sfa.ac.service.AcCustNoteIfRecord;
import kr.co.nurilife.sfa.ac.service.AcCustNoteProcService;
import kr.co.nurilife.sfa.ac.service.AcCustNoteService;
import kr.co.nurilife.sfa.ac.service.AcCustNoteVO;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Component;

/**
 * @Class Name : AcCustNoteBatchJob.java
 * @Description : 고객메모 배치 (기한점검/연계/집계)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.14     권혁진         최초생성
 * @ 2019.05.25     강민호         CSR-2019-0829 신규 상품 대응
 *
 * @author 누리생명 영업지원시스템 개발팀 (권혁진)
 * @since 2015.07.14
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Component("acCustNoteBatchJob")
public class AcCustNoteBatchJob {

	private static final Logger LOGGER = LoggerFactory.getLogger(AcCustNoteBatchJob.class);

	private static final String BATCH_USER_ID = "BATCH";

	@Resource(name = "acCustNoteService")
	private AcCustNoteService acCustNoteService;

	@Resource(name = "acCustNoteProcService")
	private AcCustNoteProcService acCustNoteProcService;

	/** 기한이 지난 미처리 건을 찾아 로그로 남긴다. */
	public BatchResult checkOverdue(String stdDt) throws Exception {
		BatchResult result = new BatchResult("AcCustNote.checkOverdue");
		for (AcCustNoteVO vo : acCustNoteProcService.retrieveOverdue(stdDt)) {
			LOGGER.warn("[고객메모] 기한경과 {} 상태={} 기준일={}", vo.getNoteNo(), AcCustNoteFlow.RULE.stateName(vo.getStatCd()), vo.getNoteDt());
			result.success();
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 기준일 자료를 연계파일로 내보낸다. */
	public BatchResult exportFile(String stdDt, OutputStream out) throws Exception {
		BatchResult result = new BatchResult("AcCustNote.exportFile");
		AcCustNoteIfRecord record = new AcCustNoteIfRecord();
		record.write(acCustNoteProcService.retrieveForExport(stdDt), stdDt, out);
		result.success(record.getTotalCnt());
		LOGGER.info(result.toString());
		return result;
	}

	/** 받은 연계파일을 등록한다. 한 건이 잘못돼도 나머지는 계속 등록한다. */
	public BatchResult importFile(InputStream in) throws Exception {
		BatchResult result = new BatchResult("AcCustNote.importFile");
		for (AcCustNoteVO vo : new AcCustNoteIfRecord().read(in)) {
			try {
				vo.setRegId(BATCH_USER_ID);
				vo.setUpdId(BATCH_USER_ID);
				acCustNoteService.registAcCustNote(vo);
				result.success();
			} catch (BizRuleException e) {
				result.fail(vo.getNoteNo(), e.getMessage());
			} catch (DataAccessException e) {
				LOGGER.error("[고객메모] 등록 실패 {}", vo.getNoteNo(), e);
				result.fail(vo.getNoteNo(), "DB 오류");
			}
		}
		LOGGER.info(result.toString());
		return result;
	}
}
