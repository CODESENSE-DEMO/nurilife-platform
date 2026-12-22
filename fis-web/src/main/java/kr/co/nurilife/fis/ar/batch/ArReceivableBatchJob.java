package kr.co.nurilife.fis.ar.batch;

import java.io.InputStream;
import java.io.OutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.fis.ar.service.ArReceivableFlow;
import kr.co.nurilife.fis.ar.service.ArReceivableIfRecord;
import kr.co.nurilife.fis.ar.service.ArReceivableProcService;
import kr.co.nurilife.fis.ar.service.ArReceivableService;
import kr.co.nurilife.fis.ar.service.ArReceivableVO;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.vo.LoginVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Component;

/**
 * @Class Name : ArReceivableBatchJob.java
 * @Description : 미수채권 배치 (기한점검/연계/집계)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.17     박지영         최초생성
 * @ 2021.02.25     서준호         CSR-2021-0282 화면 항목 변경
 * @ 2021.10.04     박지영         CSR-2021-0526 신규 상품 대응
 * @ 2023.03.27     박지영         CSR-2023-0498 컬럼 추가에 따른 수정
 * @ 2023.07.20     서준호         CSR-2023-0689 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 회계·결산시스템 개발팀 (박지영)
 * @since 2012.04.17
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Component("arReceivableBatchJob")
public class ArReceivableBatchJob {

	private static final Logger LOGGER = LoggerFactory.getLogger(ArReceivableBatchJob.class);

	private static final String BATCH_USER_ID = "BATCH";

	@Resource(name = "arReceivableService")
	private ArReceivableService arReceivableService;

	@Resource(name = "arReceivableProcService")
	private ArReceivableProcService arReceivableProcService;

	/** 기한이 지난 미처리 건을 찾아 로그로 남긴다. */
	public BatchResult checkOverdue(String stdDt) throws Exception {
		BatchResult result = new BatchResult("ArReceivable.checkOverdue");
		for (ArReceivableVO vo : arReceivableProcService.retrieveOverdue(stdDt)) {
			LOGGER.warn("[미수채권] 기한경과 {} 상태={} 기준일={}", vo.getRecvNo(), ArReceivableFlow.RULE.stateName(vo.getStatCd()), vo.getOccurDt());
			result.success();
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 기준일 자료를 연계파일로 내보낸다. */
	public BatchResult exportFile(String stdDt, OutputStream out) throws Exception {
		BatchResult result = new BatchResult("ArReceivable.exportFile");
		ArReceivableIfRecord record = new ArReceivableIfRecord();
		record.write(arReceivableProcService.retrieveForExport(stdDt), stdDt, out);
		result.success(record.getTotalCnt());
		LOGGER.info(result.toString());
		return result;
	}

	/** 받은 연계파일을 등록한다. 한 건이 잘못돼도 나머지는 계속 등록한다. */
	public BatchResult importFile(InputStream in) throws Exception {
		BatchResult result = new BatchResult("ArReceivable.importFile");
		for (ArReceivableVO vo : new ArReceivableIfRecord().read(in)) {
			try {
				vo.setRegId(BATCH_USER_ID);
				vo.setUpdId(BATCH_USER_ID);
				arReceivableService.insertArReceivable(vo);
				result.success();
			} catch (BizRuleException e) {
				result.fail(vo.getRecvNo(), e.getMessage());
			} catch (DataAccessException e) {
				LOGGER.error("[미수채권] 등록 실패 {}", vo.getRecvNo(), e);
				result.fail(vo.getRecvNo(), "DB 오류");
			}
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 월마감. 기준일이 속한 달의 전월을 마감한다. */
	public BatchResult closePreviousMonth(String stdDt) throws Exception {
		BatchResult result = new BatchResult("ArReceivable.closePreviousMonth");
		String closeYm = DtUtil.addYm(stdDt.substring(0, 6), -1);
		try {
			result.success(arReceivableProcService.closeMonth(closeYm, batchUser()));
		} catch (BizRuleException e) {
			result.fail(closeYm, e.getMessage());
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 원천 파일의 건수/금액과 대사한다. */
	public BatchResult reconcileFile(String stdDt, String srcSysCd, InputStream in) throws Exception {
		BatchResult result = new BatchResult("ArReceivable.reconcileFile");
		ArReceivableIfRecord record = new ArReceivableIfRecord();
		record.read(in);
		if (arReceivableProcService.reconcile(stdDt, srcSysCd, record.getTotalCnt(), record.getTotalAmt(), batchUser())) {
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
