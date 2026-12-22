package kr.co.nurilife.dws.gv.batch;

import java.io.InputStream;
import java.io.OutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.dws.gv.service.GvAccessGrantFlow;
import kr.co.nurilife.dws.gv.service.GvAccessGrantIfRecord;
import kr.co.nurilife.dws.gv.service.GvAccessGrantProcService;
import kr.co.nurilife.dws.gv.service.GvAccessGrantService;
import kr.co.nurilife.dws.gv.service.GvAccessGrantTrgtVO;
import kr.co.nurilife.dws.gv.service.GvAccessGrantVO;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.vo.LoginVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Component;

/**
 * @Class Name : GvAccessGrantBatchJob.java
 * @Description : 데이터권한 배치 (기한점검/연계/집계)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.27     조은비         최초생성
 * @ 2024.06.28     조은비         CSR-2024-0235 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 정보계시스템 개발팀 (조은비)
 * @since 2017.01.27
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Component("gvAccessGrantBatchJob")
public class GvAccessGrantBatchJob {

	private static final Logger LOGGER = LoggerFactory.getLogger(GvAccessGrantBatchJob.class);

	private static final String BATCH_USER_ID = "BATCH";

	/** 대상 테이블에는 요약만 남기고 상세는 로그/오류 테이블에서 본다 */
	private static final String ERROR_REASON = "업무규칙 위반";

	@Resource(name = "gvAccessGrantService")
	private GvAccessGrantService gvAccessGrantService;

	@Resource(name = "gvAccessGrantProcService")
	private GvAccessGrantProcService gvAccessGrantProcService;

	/** 기한이 지난 미처리 건을 찾아 로그로 남긴다. */
	public BatchResult checkOverdue(String stdDt) throws Exception {
		BatchResult result = new BatchResult("GvAccessGrant.checkOverdue");
		for (GvAccessGrantVO vo : gvAccessGrantProcService.retrieveOverdue(stdDt)) {
			LOGGER.warn("[데이터권한] 기한경과 {} 상태={} 기준일={}", vo.getGrantNo(), GvAccessGrantFlow.RULE.stateName(vo.getStatCd()), vo.getReqDt());
			result.success();
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 기준일 자료를 연계파일로 내보낸다. */
	public BatchResult exportFile(String stdDt, OutputStream out) throws Exception {
		BatchResult result = new BatchResult("GvAccessGrant.exportFile");
		GvAccessGrantIfRecord record = new GvAccessGrantIfRecord();
		record.write(gvAccessGrantProcService.retrieveForExport(stdDt), stdDt, out);
		result.success(record.getTotalCnt());
		LOGGER.info(result.toString());
		return result;
	}

	/** 받은 연계파일을 등록한다. 한 건이 잘못돼도 나머지는 계속 등록한다. */
	public BatchResult importFile(InputStream in) throws Exception {
		BatchResult result = new BatchResult("GvAccessGrant.importFile");
		for (GvAccessGrantVO vo : new GvAccessGrantIfRecord().read(in)) {
			try {
				vo.setRegId(BATCH_USER_ID);
				vo.setUpdId(BATCH_USER_ID);
				gvAccessGrantService.registGvAccessGrant(vo);
				result.success();
			} catch (BizRuleException e) {
				result.fail(vo.getGrantNo(), e.getMessage());
			} catch (DataAccessException e) {
				LOGGER.error("[데이터권한] 등록 실패 {}", vo.getGrantNo(), e);
				result.fail(vo.getGrantNo(), "DB 오류");
			}
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 대상을 뽑아 한 건씩 추출 처리한다. 건마다 트랜잭션이 따로라 실패한 건만 남는다. */
	public BatchResult processTarget(String stdDt) throws Exception {
		BatchResult result = new BatchResult("GvAccessGrant.processTarget");
		gvAccessGrantProcService.extractTarget(stdDt, batchUser());
		for (GvAccessGrantTrgtVO target : gvAccessGrantProcService.retrieveOpenTarget(stdDt)) {
			try {
				gvAccessGrantProcService.extract(target.getTrgtNo(), batchUser(), "일괄처리 " + stdDt);
				gvAccessGrantProcService.recordTarget(target, "01", null);
				result.success();
			} catch (BizRuleException e) {
				gvAccessGrantProcService.recordTarget(target, "02", ERROR_REASON);
				result.fail(target.getTrgtNo(), e.getMessage());
			}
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
