package kr.co.nurilife.cpt.py.batch;

import java.io.InputStream;
import java.io.OutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.py.service.PyRefundFlow;
import kr.co.nurilife.cpt.py.service.PyRefundIfRecord;
import kr.co.nurilife.cpt.py.service.PyRefundProcService;
import kr.co.nurilife.cpt.py.service.PyRefundService;
import kr.co.nurilife.cpt.py.service.PyRefundVO;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.vo.LoginVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Component;

/**
 * @Class Name : PyRefundBatchJob.java
 * @Description : 환급금지급 배치 (기한점검/연계/집계)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.05     조은비         최초생성
 * @ 2022.08.10     박지영         CSR-2022-0695 차세대 전환 대응
 * @ 2023.05.13     한승우         CSR-2023-0603 검색조건 기본값 변경
 * @ 2023.09.26     김성훈         CSR-2023-0390 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 고객포털 개발팀 (조은비)
 * @since 2018.03.05
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Component("pyRefundBatchJob")
public class PyRefundBatchJob {

	private static final Logger LOGGER = LoggerFactory.getLogger(PyRefundBatchJob.class);

	private static final String BATCH_USER_ID = "BATCH";

	@Resource(name = "pyRefundService")
	private PyRefundService pyRefundService;

	@Resource(name = "pyRefundProcService")
	private PyRefundProcService pyRefundProcService;

	/** 기한이 지난 미처리 건을 찾아 로그로 남긴다. */
	public BatchResult checkOverdue(String stdDt) throws Exception {
		BatchResult result = new BatchResult("PyRefund.checkOverdue");
		for (PyRefundVO vo : pyRefundProcService.retrieveOverdue(stdDt)) {
			LOGGER.warn("[환급금지급] 기한경과 {} 상태={} 기준일={}", vo.getRefundNo(), PyRefundFlow.RULE.stateName(vo.getStatCd()), vo.getOccurDt());
			result.success();
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 기준일 자료를 연계파일로 내보낸다. */
	public BatchResult exportFile(String stdDt, OutputStream out) throws Exception {
		BatchResult result = new BatchResult("PyRefund.exportFile");
		PyRefundIfRecord record = new PyRefundIfRecord();
		record.write(pyRefundProcService.retrieveForExport(stdDt), stdDt, out);
		result.success(record.getTotalCnt());
		LOGGER.info(result.toString());
		return result;
	}

	/** 받은 연계파일을 등록한다. 한 건이 잘못돼도 나머지는 계속 등록한다. */
	public BatchResult importFile(InputStream in) throws Exception {
		BatchResult result = new BatchResult("PyRefund.importFile");
		for (PyRefundVO vo : new PyRefundIfRecord().read(in)) {
			try {
				vo.setRegId(BATCH_USER_ID);
				vo.setUpdId(BATCH_USER_ID);
				pyRefundService.registPyRefund(vo);
				result.success();
			} catch (BizRuleException e) {
				result.fail(vo.getRefundNo(), e.getMessage());
			} catch (DataAccessException e) {
				LOGGER.error("[환급금지급] 등록 실패 {}", vo.getRefundNo(), e);
				result.fail(vo.getRefundNo(), "DB 오류");
			}
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 원천 파일의 건수/금액과 대사한다. */
	public BatchResult reconcileFile(String stdDt, String srcSysCd, InputStream in) throws Exception {
		BatchResult result = new BatchResult("PyRefund.reconcileFile");
		PyRefundIfRecord record = new PyRefundIfRecord();
		record.read(in);
		if (pyRefundProcService.reconcile(stdDt, srcSysCd, record.getTotalCnt(), record.getTotalAmt(), batchUser())) {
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
