package kr.co.nurilife.sfa.ld.batch;

import java.io.InputStream;
import java.io.OutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.ld.service.LdLeadFlow;
import kr.co.nurilife.sfa.ld.service.LdLeadIfRecord;
import kr.co.nurilife.sfa.ld.service.LdLeadProcService;
import kr.co.nurilife.sfa.ld.service.LdLeadService;
import kr.co.nurilife.sfa.ld.service.LdLeadTrgtVO;
import kr.co.nurilife.sfa.ld.service.LdLeadVO;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.vo.LoginVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Component;

/**
 * @Class Name : LdLeadBatchJob.java
 * @Description : 가망고객 배치 (기한점검/연계/집계)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.24     권혁진         최초생성
 * @ 2016.10.13     김성훈         CSR-2016-0232 정렬순서 변경
 * @ 2017.02.11     강민호         CSR-2017-0583 운영 오류 수정
 * @ 2017.04.05     최동욱         CSR-2017-0172 상품 개정 반영
 * @ 2020.04.19     이정민         CSR-2020-0652 불필요 로그 정리
 *
 * @author 누리생명 영업지원시스템 개발팀 (권혁진)
 * @since 2015.07.24
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Component("ldLeadBatchJob")
public class LdLeadBatchJob {

	private static final Logger LOGGER = LoggerFactory.getLogger(LdLeadBatchJob.class);

	private static final String BATCH_USER_ID = "BATCH";

	/** 대상 테이블에는 요약만 남기고 상세는 로그/오류 테이블에서 본다 */
	private static final String ERROR_REASON = "업무규칙 위반";

	@Resource(name = "ldLeadService")
	private LdLeadService ldLeadService;

	@Resource(name = "ldLeadProcService")
	private LdLeadProcService ldLeadProcService;

	/** 기한이 지난 미처리 건을 찾아 로그로 남긴다. */
	public BatchResult checkOverdue(String stdDt) throws Exception {
		BatchResult result = new BatchResult("LdLead.checkOverdue");
		for (LdLeadVO vo : ldLeadProcService.retrieveOverdue(stdDt)) {
			LOGGER.warn("[가망고객] 기한경과 {} 상태={} 기준일={}", vo.getLeadNo(), LdLeadFlow.RULE.stateName(vo.getStatCd()), vo.getBirthDt());
			result.success();
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 기준일 자료를 연계파일로 내보낸다. */
	public BatchResult exportFile(String stdDt, OutputStream out) throws Exception {
		BatchResult result = new BatchResult("LdLead.exportFile");
		LdLeadIfRecord record = new LdLeadIfRecord();
		record.write(ldLeadProcService.retrieveForExport(stdDt), stdDt, out);
		result.success(record.getTotalCnt());
		LOGGER.info(result.toString());
		return result;
	}

	/** 받은 연계파일을 등록한다. 한 건이 잘못돼도 나머지는 계속 등록한다. */
	public BatchResult importFile(InputStream in) throws Exception {
		BatchResult result = new BatchResult("LdLead.importFile");
		for (LdLeadVO vo : new LdLeadIfRecord().read(in)) {
			try {
				vo.setRegId(BATCH_USER_ID);
				vo.setUpdId(BATCH_USER_ID);
				ldLeadService.registLdLead(vo);
				result.success();
			} catch (BizRuleException e) {
				result.fail(vo.getLeadNo(), e.getMessage());
			} catch (DataAccessException e) {
				LOGGER.error("[가망고객] 등록 실패 {}", vo.getLeadNo(), e);
				result.fail(vo.getLeadNo(), "DB 오류");
			}
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 대상을 뽑아 한 건씩 배정 처리한다. 건마다 트랜잭션이 따로라 실패한 건만 남는다. */
	public BatchResult processTarget(String stdDt) throws Exception {
		BatchResult result = new BatchResult("LdLead.processTarget");
		ldLeadProcService.extractTarget(stdDt, batchUser());
		for (LdLeadTrgtVO target : ldLeadProcService.retrieveOpenTarget(stdDt)) {
			try {
				ldLeadProcService.assign(target.getTrgtNo(), batchUser(), "일괄처리 " + stdDt);
				ldLeadProcService.recordTarget(target, "01", null);
				result.success();
			} catch (BizRuleException e) {
				ldLeadProcService.recordTarget(target, "02", ERROR_REASON);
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
