package kr.co.nurilife.fis.ar.batch;

import java.io.InputStream;
import java.io.OutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.fis.ar.service.ArSuspenseFlow;
import kr.co.nurilife.fis.ar.service.ArSuspenseIfRecord;
import kr.co.nurilife.fis.ar.service.ArSuspenseProcService;
import kr.co.nurilife.fis.ar.service.ArSuspenseService;
import kr.co.nurilife.fis.ar.service.ArSuspenseTrgtVO;
import kr.co.nurilife.fis.ar.service.ArSuspenseVO;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.vo.LoginVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Component;

/**
 * @Class Name : ArSuspenseBatchJob.java
 * @Description : 가수금 배치 (기한점검/연계/집계)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.06     권혁진         최초생성
 * @ 2014.11.13     최동욱         CSR-2014-0595 운영 오류 수정
 * @ 2019.02.27     장혜린         CSR-2019-0413 예외처리 보완
 * @ 2019.12.24     박지영         CSR-2019-0498 검색조건 기본값 변경
 * @ 2023.09.22     장혜린         CSR-2023-0402 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 회계·결산시스템 개발팀 (권혁진)
 * @since 2012.04.06
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Component("arSuspenseBatchJob")
public class ArSuspenseBatchJob {

	private static final Logger LOGGER = LoggerFactory.getLogger(ArSuspenseBatchJob.class);

	private static final String BATCH_USER_ID = "BATCH";

	/** 대상 테이블에는 요약만 남기고 상세는 로그/오류 테이블에서 본다 */
	private static final String ERROR_REASON = "업무규칙 위반";

	@Resource(name = "arSuspenseService")
	private ArSuspenseService arSuspenseService;

	@Resource(name = "arSuspenseProcService")
	private ArSuspenseProcService arSuspenseProcService;

	/** 기한이 지난 미처리 건을 찾아 로그로 남긴다. */
	public BatchResult checkOverdue(String stdDt) throws Exception {
		BatchResult result = new BatchResult("ArSuspense.checkOverdue");
		for (ArSuspenseVO vo : arSuspenseProcService.retrieveOverdue(stdDt)) {
			LOGGER.warn("[가수금] 기한경과 {} 상태={} 기준일={}", vo.getSuspNo(), ArSuspenseFlow.RULE.stateName(vo.getStatCd()), vo.getDepositDt());
			result.success();
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 기준일 자료를 연계파일로 내보낸다. */
	public BatchResult exportFile(String stdDt, OutputStream out) throws Exception {
		BatchResult result = new BatchResult("ArSuspense.exportFile");
		ArSuspenseIfRecord record = new ArSuspenseIfRecord();
		record.write(arSuspenseProcService.retrieveForExport(stdDt), stdDt, out);
		result.success(record.getTotalCnt());
		LOGGER.info(result.toString());
		return result;
	}

	/** 받은 연계파일을 등록한다. 한 건이 잘못돼도 나머지는 계속 등록한다. */
	public BatchResult importFile(InputStream in) throws Exception {
		BatchResult result = new BatchResult("ArSuspense.importFile");
		for (ArSuspenseVO vo : new ArSuspenseIfRecord().read(in)) {
			try {
				vo.setRegId(BATCH_USER_ID);
				vo.setUpdId(BATCH_USER_ID);
				arSuspenseService.insertArSuspense(vo);
				result.success();
			} catch (BizRuleException e) {
				result.fail(vo.getSuspNo(), e.getMessage());
			} catch (DataAccessException e) {
				LOGGER.error("[가수금] 등록 실패 {}", vo.getSuspNo(), e);
				result.fail(vo.getSuspNo(), "DB 오류");
			}
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 대상을 뽑아 한 건씩 승인요청 처리한다. 건마다 트랜잭션이 따로라 실패한 건만 남는다. */
	public BatchResult processTarget(String stdDt) throws Exception {
		BatchResult result = new BatchResult("ArSuspense.processTarget");
		arSuspenseProcService.extractTarget(stdDt, batchUser());
		for (ArSuspenseTrgtVO target : arSuspenseProcService.retrieveOpenTarget(stdDt)) {
			try {
				arSuspenseProcService.requestAprv(target.getTrgtNo(), batchUser(), "일괄처리 " + stdDt);
				arSuspenseProcService.recordTarget(target, "01", null);
				result.success();
			} catch (BizRuleException e) {
				arSuspenseProcService.recordTarget(target, "02", ERROR_REASON);
				arSuspenseProcService.recordError(target.getTrgtNo(), "BATCH", e.getMessage(), batchUser());
				result.fail(target.getTrgtNo(), e.getMessage());
			}
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 원천 파일의 건수/금액과 대사한다. */
	public BatchResult reconcileFile(String stdDt, String srcSysCd, InputStream in) throws Exception {
		BatchResult result = new BatchResult("ArSuspense.reconcileFile");
		ArSuspenseIfRecord record = new ArSuspenseIfRecord();
		record.read(in);
		if (arSuspenseProcService.reconcile(stdDt, srcSysCd, record.getTotalCnt(), record.getTotalAmt(), batchUser())) {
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
