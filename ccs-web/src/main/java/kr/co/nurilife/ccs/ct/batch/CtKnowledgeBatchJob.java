package kr.co.nurilife.ccs.ct.batch;

import java.io.InputStream;
import java.io.OutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.ct.service.CtKnowledgeFlow;
import kr.co.nurilife.ccs.ct.service.CtKnowledgeIfRecord;
import kr.co.nurilife.ccs.ct.service.CtKnowledgeProcService;
import kr.co.nurilife.ccs.ct.service.CtKnowledgeService;
import kr.co.nurilife.ccs.ct.service.CtKnowledgeVO;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Component;

/**
 * @Class Name : CtKnowledgeBatchJob.java
 * @Description : 지식정보 배치 (기한점검/연계/집계)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.19     장혜린         최초생성
 * @ 2015.02.28     김성훈         CSR-2015-0883 화면 항목 변경
 * @ 2016.03.10     서준호         CSR-2016-0845 상품 개정 반영
 * @ 2020.01.08     윤태식         CSR-2020-0849 컬럼 추가에 따른 수정
 * @ 2020.10.15     강민호         CSR-2020-0525 조회조건 추가
 *
 * @author 누리생명 콜센터시스템 개발팀 (장혜린)
 * @since 2013.09.19
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Component("ctKnowledgeBatchJob")
public class CtKnowledgeBatchJob {

	private static final Logger LOGGER = LoggerFactory.getLogger(CtKnowledgeBatchJob.class);

	private static final String BATCH_USER_ID = "BATCH";

	@Resource(name = "ctKnowledgeService")
	private CtKnowledgeService ctKnowledgeService;

	@Resource(name = "ctKnowledgeProcService")
	private CtKnowledgeProcService ctKnowledgeProcService;

	/** 기한이 지난 미처리 건을 찾아 로그로 남긴다. */
	public BatchResult checkOverdue(String stdDt) throws Exception {
		BatchResult result = new BatchResult("CtKnowledge.checkOverdue");
		for (CtKnowledgeVO vo : ctKnowledgeProcService.retrieveOverdue(stdDt)) {
			LOGGER.warn("[지식정보] 기한경과 {} 상태={} 기준일={}", vo.getKnowNo(), CtKnowledgeFlow.RULE.stateName(vo.getStatCd()), vo.getWriteDt());
			result.success();
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 기준일 자료를 연계파일로 내보낸다. */
	public BatchResult exportFile(String stdDt, OutputStream out) throws Exception {
		BatchResult result = new BatchResult("CtKnowledge.exportFile");
		CtKnowledgeIfRecord record = new CtKnowledgeIfRecord();
		record.write(ctKnowledgeProcService.retrieveForExport(stdDt), stdDt, out);
		result.success(record.getTotalCnt());
		LOGGER.info(result.toString());
		return result;
	}

	/** 받은 연계파일을 등록한다. 한 건이 잘못돼도 나머지는 계속 등록한다. */
	public BatchResult importFile(InputStream in) throws Exception {
		BatchResult result = new BatchResult("CtKnowledge.importFile");
		for (CtKnowledgeVO vo : new CtKnowledgeIfRecord().read(in)) {
			try {
				vo.setRegId(BATCH_USER_ID);
				vo.setUpdId(BATCH_USER_ID);
				ctKnowledgeService.insertCtKnowledge(vo);
				result.success();
			} catch (BizRuleException e) {
				result.fail(vo.getKnowNo(), e.getMessage());
			} catch (DataAccessException e) {
				LOGGER.error("[지식정보] 등록 실패 {}", vo.getKnowNo(), e);
				result.fail(vo.getKnowNo(), "DB 오류");
			}
		}
		LOGGER.info(result.toString());
		return result;
	}
}
