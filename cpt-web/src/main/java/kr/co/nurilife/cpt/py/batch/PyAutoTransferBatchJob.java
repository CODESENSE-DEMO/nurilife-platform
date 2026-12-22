package kr.co.nurilife.cpt.py.batch;

import java.io.InputStream;
import java.io.OutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.py.service.PyAutoTransferFlow;
import kr.co.nurilife.cpt.py.service.PyAutoTransferIfRecord;
import kr.co.nurilife.cpt.py.service.PyAutoTransferProcService;
import kr.co.nurilife.cpt.py.service.PyAutoTransferService;
import kr.co.nurilife.cpt.py.service.PyAutoTransferVO;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.vo.LoginVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Component;

/**
 * @Class Name : PyAutoTransferBatchJob.java
 * @Description : 자동이체신청 배치 (기한점검/연계/집계)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.25     한승우         최초생성
 * @ 2020.08.01     김성훈         CSR-2020-0883 정렬순서 변경
 * @ 2021.12.09     정수진         CSR-2021-0492 개인정보 마스킹 적용
 * @ 2022.03.22     황보람         CSR-2022-0728 금감원 지적사항 반영
 * @ 2024.09.14     황보람         CSR-2024-0194 컬럼 추가에 따른 수정
 *
 * @author 누리생명 고객포털 개발팀 (한승우)
 * @since 2018.03.25
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Component("pyAutoTransferBatchJob")
public class PyAutoTransferBatchJob {

	private static final Logger LOGGER = LoggerFactory.getLogger(PyAutoTransferBatchJob.class);

	private static final String BATCH_USER_ID = "BATCH";

	@Resource(name = "pyAutoTransferService")
	private PyAutoTransferService pyAutoTransferService;

	@Resource(name = "pyAutoTransferProcService")
	private PyAutoTransferProcService pyAutoTransferProcService;

	/** 기한이 지난 미처리 건을 찾아 로그로 남긴다. */
	public BatchResult checkOverdue(String stdDt) throws Exception {
		BatchResult result = new BatchResult("PyAutoTransfer.checkOverdue");
		for (PyAutoTransferVO vo : pyAutoTransferProcService.retrieveOverdue(stdDt)) {
			LOGGER.warn("[자동이체신청] 기한경과 {} 상태={} 기준일={}", vo.getAutoTransferNo(), PyAutoTransferFlow.RULE.stateName(vo.getStatCd()), vo.getReqDt());
			result.success();
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 기준일 자료를 연계파일로 내보낸다. */
	public BatchResult exportFile(String stdDt, OutputStream out) throws Exception {
		BatchResult result = new BatchResult("PyAutoTransfer.exportFile");
		PyAutoTransferIfRecord record = new PyAutoTransferIfRecord();
		record.write(pyAutoTransferProcService.retrieveForExport(stdDt), stdDt, out);
		result.success(record.getTotalCnt());
		LOGGER.info(result.toString());
		return result;
	}

	/** 받은 연계파일을 등록한다. 한 건이 잘못돼도 나머지는 계속 등록한다. */
	public BatchResult importFile(InputStream in) throws Exception {
		BatchResult result = new BatchResult("PyAutoTransfer.importFile");
		for (PyAutoTransferVO vo : new PyAutoTransferIfRecord().read(in)) {
			try {
				vo.setRegId(BATCH_USER_ID);
				vo.setUpdId(BATCH_USER_ID);
				pyAutoTransferService.registPyAutoTransfer(vo);
				result.success();
			} catch (BizRuleException e) {
				result.fail(vo.getAutoTransferNo(), e.getMessage());
			} catch (DataAccessException e) {
				LOGGER.error("[자동이체신청] 등록 실패 {}", vo.getAutoTransferNo(), e);
				result.fail(vo.getAutoTransferNo(), "DB 오류");
			}
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 원천 파일의 건수/금액과 대사한다. */
	public BatchResult reconcileFile(String stdDt, String srcSysCd, InputStream in) throws Exception {
		BatchResult result = new BatchResult("PyAutoTransfer.reconcileFile");
		PyAutoTransferIfRecord record = new PyAutoTransferIfRecord();
		record.read(in);
		if (pyAutoTransferProcService.reconcile(stdDt, srcSysCd, record.getTotalCnt(), record.getTotalAmt(), batchUser())) {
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
