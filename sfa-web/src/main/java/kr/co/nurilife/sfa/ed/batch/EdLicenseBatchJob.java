package kr.co.nurilife.sfa.ed.batch;

import java.io.InputStream;
import java.io.OutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.ed.service.EdLicenseFlow;
import kr.co.nurilife.sfa.ed.service.EdLicenseIfRecord;
import kr.co.nurilife.sfa.ed.service.EdLicenseProcService;
import kr.co.nurilife.sfa.ed.service.EdLicenseService;
import kr.co.nurilife.sfa.ed.service.EdLicenseTrgtVO;
import kr.co.nurilife.sfa.ed.service.EdLicenseVO;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.vo.LoginVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Component;

/**
 * @Class Name : EdLicenseBatchJob.java
 * @Description : 판매자격 배치 (기한점검/연계/집계)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.18     황보람         최초생성
 * @ 2016.12.25     오지은         CSR-2016-0275 조회조건 추가
 * @ 2021.06.05     서준호         CSR-2021-0301 운영 오류 수정
 * @ 2021.08.18     황보람         CSR-2021-0801 신규 상품 대응
 *
 * @author 누리생명 영업지원시스템 개발팀 (황보람)
 * @since 2015.07.18
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Component("edLicenseBatchJob")
public class EdLicenseBatchJob {

	private static final Logger LOGGER = LoggerFactory.getLogger(EdLicenseBatchJob.class);

	private static final String BATCH_USER_ID = "BATCH";

	/** 대상 테이블에는 요약만 남기고 상세는 로그/오류 테이블에서 본다 */
	private static final String ERROR_REASON = "업무규칙 위반";

	@Resource(name = "edLicenseService")
	private EdLicenseService edLicenseService;

	@Resource(name = "edLicenseProcService")
	private EdLicenseProcService edLicenseProcService;

	/** 기한이 지난 미처리 건을 찾아 로그로 남긴다. */
	public BatchResult checkOverdue(String stdDt) throws Exception {
		BatchResult result = new BatchResult("EdLicense.checkOverdue");
		for (EdLicenseVO vo : edLicenseProcService.retrieveOverdue(stdDt)) {
			LOGGER.warn("[판매자격] 기한경과 {} 상태={} 기준일={}", vo.getLicenseNo(), EdLicenseFlow.RULE.stateName(vo.getStatCd()), vo.getAcquireDt());
			result.success();
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 기준일 자료를 연계파일로 내보낸다. */
	public BatchResult exportFile(String stdDt, OutputStream out) throws Exception {
		BatchResult result = new BatchResult("EdLicense.exportFile");
		EdLicenseIfRecord record = new EdLicenseIfRecord();
		record.write(edLicenseProcService.retrieveForExport(stdDt), stdDt, out);
		result.success(record.getTotalCnt());
		LOGGER.info(result.toString());
		return result;
	}

	/** 받은 연계파일을 등록한다. 한 건이 잘못돼도 나머지는 계속 등록한다. */
	public BatchResult importFile(InputStream in) throws Exception {
		BatchResult result = new BatchResult("EdLicense.importFile");
		for (EdLicenseVO vo : new EdLicenseIfRecord().read(in)) {
			try {
				vo.setRegId(BATCH_USER_ID);
				vo.setUpdId(BATCH_USER_ID);
				edLicenseService.registEdLicense(vo);
				result.success();
			} catch (BizRuleException e) {
				result.fail(vo.getLicenseNo(), e.getMessage());
			} catch (DataAccessException e) {
				LOGGER.error("[판매자격] 등록 실패 {}", vo.getLicenseNo(), e);
				result.fail(vo.getLicenseNo(), "DB 오류");
			}
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 대상을 뽑아 한 건씩 배정 처리한다. 건마다 트랜잭션이 따로라 실패한 건만 남는다. */
	public BatchResult processTarget(String stdDt) throws Exception {
		BatchResult result = new BatchResult("EdLicense.processTarget");
		edLicenseProcService.extractTarget(stdDt, batchUser());
		for (EdLicenseTrgtVO target : edLicenseProcService.retrieveOpenTarget(stdDt)) {
			try {
				edLicenseProcService.assign(target.getTrgtNo(), batchUser(), "일괄처리 " + stdDt);
				edLicenseProcService.recordTarget(target, "01", null);
				result.success();
			} catch (BizRuleException e) {
				edLicenseProcService.recordTarget(target, "02", ERROR_REASON);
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
