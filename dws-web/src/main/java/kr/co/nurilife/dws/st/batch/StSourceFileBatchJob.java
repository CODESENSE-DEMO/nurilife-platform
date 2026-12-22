package kr.co.nurilife.dws.st.batch;

import java.io.InputStream;
import java.io.OutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.dws.st.service.StSourceFileFlow;
import kr.co.nurilife.dws.st.service.StSourceFileIfRecord;
import kr.co.nurilife.dws.st.service.StSourceFileProcService;
import kr.co.nurilife.dws.st.service.StSourceFileService;
import kr.co.nurilife.dws.st.service.StSourceFileVO;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.vo.LoginVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Component;

/**
 * @Class Name : StSourceFileBatchJob.java
 * @Description : 원천파일 배치 (기한점검/연계/집계)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.06     임재현         최초생성
 * @ 2019.02.24     황보람         CSR-2019-0386 불필요 로그 정리
 * @ 2023.07.28     윤태식         CSR-2023-0555 정렬순서 변경
 *
 * @author 누리생명 정보계시스템 개발팀 (임재현)
 * @since 2017.01.06
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Component("stSourceFileBatchJob")
public class StSourceFileBatchJob {

	private static final Logger LOGGER = LoggerFactory.getLogger(StSourceFileBatchJob.class);

	private static final String BATCH_USER_ID = "BATCH";

	@Resource(name = "stSourceFileService")
	private StSourceFileService stSourceFileService;

	@Resource(name = "stSourceFileProcService")
	private StSourceFileProcService stSourceFileProcService;

	/** 기한이 지난 미처리 건을 찾아 로그로 남긴다. */
	public BatchResult checkOverdue(String stdDt) throws Exception {
		BatchResult result = new BatchResult("StSourceFile.checkOverdue");
		for (StSourceFileVO vo : stSourceFileProcService.retrieveOverdue(stdDt)) {
			LOGGER.warn("[원천파일] 기한경과 {} 상태={} 기준일={}", vo.getSrcFileNo(), StSourceFileFlow.RULE.stateName(vo.getStatCd()), vo.getReceiveDt());
			result.success();
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 기준일 자료를 연계파일로 내보낸다. */
	public BatchResult exportFile(String stdDt, OutputStream out) throws Exception {
		BatchResult result = new BatchResult("StSourceFile.exportFile");
		StSourceFileIfRecord record = new StSourceFileIfRecord();
		record.write(stSourceFileProcService.retrieveForExport(stdDt), stdDt, out);
		result.success(record.getTotalCnt());
		LOGGER.info(result.toString());
		return result;
	}

	/** 받은 연계파일을 등록한다. 한 건이 잘못돼도 나머지는 계속 등록한다. */
	public BatchResult importFile(InputStream in) throws Exception {
		BatchResult result = new BatchResult("StSourceFile.importFile");
		for (StSourceFileVO vo : new StSourceFileIfRecord().read(in)) {
			try {
				vo.setRegId(BATCH_USER_ID);
				vo.setUpdId(BATCH_USER_ID);
				stSourceFileService.registStSourceFile(vo);
				result.success();
			} catch (BizRuleException e) {
				result.fail(vo.getSrcFileNo(), e.getMessage());
			} catch (DataAccessException e) {
				LOGGER.error("[원천파일] 등록 실패 {}", vo.getSrcFileNo(), e);
				result.fail(vo.getSrcFileNo(), "DB 오류");
			}
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 원천 파일의 건수/금액과 대사한다. */
	public BatchResult reconcileFile(String stdDt, String srcSysCd, InputStream in) throws Exception {
		BatchResult result = new BatchResult("StSourceFile.reconcileFile");
		StSourceFileIfRecord record = new StSourceFileIfRecord();
		record.read(in);
		if (stSourceFileProcService.reconcile(stdDt, srcSysCd, record.getTotalCnt(), record.getTotalAmt(), batchUser())) {
			result.success();
		} else {
			result.fail(stdDt, "원천(" + srcSysCd + ")과 건수 또는 금액이 다릅니다.");
		}
		LOGGER.info(result.toString());
		return result;
	}

	private LoginVO batchUser() {
		LoginVO user = new LoginVO();
		user.setUserId(BATCH_USER_ID);
		user.setUserNm("배치");
		user.setIp("127.0.0.1");
		return user;
	}
}
