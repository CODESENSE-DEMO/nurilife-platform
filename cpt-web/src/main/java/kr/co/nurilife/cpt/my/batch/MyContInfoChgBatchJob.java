package kr.co.nurilife.cpt.my.batch;

import java.io.InputStream;
import java.io.OutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.my.service.MyContInfoChgFlow;
import kr.co.nurilife.cpt.my.service.MyContInfoChgIfRecord;
import kr.co.nurilife.cpt.my.service.MyContInfoChgProcService;
import kr.co.nurilife.cpt.my.service.MyContInfoChgService;
import kr.co.nurilife.cpt.my.service.MyContInfoChgVO;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Component;

/**
 * @Class Name : MyContInfoChgBatchJob.java
 * @Description : 계약정보변경 배치 (기한점검/연계/집계)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.23     권혁진         최초생성
 * @ 2024.07.04     황보람         CSR-2024-0236 상품 개정 반영
 *
 * @author 누리생명 고객포털 개발팀 (권혁진)
 * @since 2018.03.23
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Component("myContInfoChgBatchJob")
public class MyContInfoChgBatchJob {

	private static final Logger LOGGER = LoggerFactory.getLogger(MyContInfoChgBatchJob.class);

	private static final String BATCH_USER_ID = "BATCH";

	@Resource(name = "myContInfoChgService")
	private MyContInfoChgService myContInfoChgService;

	@Resource(name = "myContInfoChgProcService")
	private MyContInfoChgProcService myContInfoChgProcService;

	/** 기한이 지난 미처리 건을 찾아 로그로 남긴다. */
	public BatchResult checkOverdue(String stdDt) throws Exception {
		BatchResult result = new BatchResult("MyContInfoChg.checkOverdue");
		for (MyContInfoChgVO vo : myContInfoChgProcService.retrieveOverdue(stdDt)) {
			LOGGER.warn("[계약정보변경] 기한경과 {} 상태={} 기준일={}", vo.getChgReqNo(), MyContInfoChgFlow.RULE.stateName(vo.getStatCd()), vo.getReqDt());
			result.success();
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 기준일 자료를 연계파일로 내보낸다. */
	public BatchResult exportFile(String stdDt, OutputStream out) throws Exception {
		BatchResult result = new BatchResult("MyContInfoChg.exportFile");
		MyContInfoChgIfRecord record = new MyContInfoChgIfRecord();
		record.write(myContInfoChgProcService.retrieveForExport(stdDt), stdDt, out);
		result.success(record.getTotalCnt());
		LOGGER.info(result.toString());
		return result;
	}

	/** 받은 연계파일을 등록한다. 한 건이 잘못돼도 나머지는 계속 등록한다. */
	public BatchResult importFile(InputStream in) throws Exception {
		BatchResult result = new BatchResult("MyContInfoChg.importFile");
		for (MyContInfoChgVO vo : new MyContInfoChgIfRecord().read(in)) {
			try {
				vo.setRegId(BATCH_USER_ID);
				vo.setUpdId(BATCH_USER_ID);
				myContInfoChgService.registMyContInfoChg(vo);
				result.success();
			} catch (BizRuleException e) {
				result.fail(vo.getChgReqNo(), e.getMessage());
			} catch (DataAccessException e) {
				LOGGER.error("[계약정보변경] 등록 실패 {}", vo.getChgReqNo(), e);
				result.fail(vo.getChgReqNo(), "DB 오류");
			}
		}
		LOGGER.info(result.toString());
		return result;
	}
}
