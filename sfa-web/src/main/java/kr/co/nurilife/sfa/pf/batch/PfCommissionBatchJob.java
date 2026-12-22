package kr.co.nurilife.sfa.pf.batch;

import java.io.InputStream;
import java.io.OutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.pf.service.PfCommissionFlow;
import kr.co.nurilife.sfa.pf.service.PfCommissionIfRecord;
import kr.co.nurilife.sfa.pf.service.PfCommissionProcService;
import kr.co.nurilife.sfa.pf.service.PfCommissionService;
import kr.co.nurilife.sfa.pf.service.PfCommissionVO;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.vo.LoginVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Component;

/**
 * @Class Name : PfCommissionBatchJob.java
 * @Description : 모집수수료 배치 (기한점검/연계/집계)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.07     김성훈         최초생성
 * @ 2018.10.14     서준호         CSR-2018-0337 상품 개정 반영
 * @ 2020.09.10     오지은         CSR-2020-0400 성능 개선(인덱스 힌트 추가)
 * @ 2022.03.21     신미경         CSR-2022-0804 상품 개정 반영
 * @ 2022.05.27     황보람         CSR-2022-0240 컬럼 추가에 따른 수정
 *
 * @author 누리생명 영업지원시스템 개발팀 (김성훈)
 * @since 2015.07.07
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Component("pfCommissionBatchJob")
public class PfCommissionBatchJob {

	private static final Logger LOGGER = LoggerFactory.getLogger(PfCommissionBatchJob.class);

	private static final String BATCH_USER_ID = "BATCH";

	@Resource(name = "pfCommissionService")
	private PfCommissionService pfCommissionService;

	@Resource(name = "pfCommissionProcService")
	private PfCommissionProcService pfCommissionProcService;

	/** 기한이 지난 미처리 건을 찾아 로그로 남긴다. */
	public BatchResult checkOverdue(String stdDt) throws Exception {
		BatchResult result = new BatchResult("PfCommission.checkOverdue");
		for (PfCommissionVO vo : pfCommissionProcService.retrieveOverdue(stdDt)) {
			LOGGER.warn("[모집수수료] 기한경과 {} 상태={} 기준일={}", vo.getCommNo(), PfCommissionFlow.RULE.stateName(vo.getStatCd()), vo.getPayDt());
			result.success();
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 기준일 자료를 연계파일로 내보낸다. */
	public BatchResult exportFile(String stdDt, OutputStream out) throws Exception {
		BatchResult result = new BatchResult("PfCommission.exportFile");
		PfCommissionIfRecord record = new PfCommissionIfRecord();
		record.write(pfCommissionProcService.retrieveForExport(stdDt), stdDt, out);
		result.success(record.getTotalCnt());
		LOGGER.info(result.toString());
		return result;
	}

	/** 받은 연계파일을 등록한다. 한 건이 잘못돼도 나머지는 계속 등록한다. */
	public BatchResult importFile(InputStream in) throws Exception {
		BatchResult result = new BatchResult("PfCommission.importFile");
		for (PfCommissionVO vo : new PfCommissionIfRecord().read(in)) {
			try {
				vo.setRegId(BATCH_USER_ID);
				vo.setUpdId(BATCH_USER_ID);
				pfCommissionService.registPfCommission(vo);
				result.success();
			} catch (BizRuleException e) {
				result.fail(vo.getCommNo(), e.getMessage());
			} catch (DataAccessException e) {
				LOGGER.error("[모집수수료] 등록 실패 {}", vo.getCommNo(), e);
				result.fail(vo.getCommNo(), "DB 오류");
			}
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 월마감. 기준일이 속한 달의 전월을 마감한다. */
	public BatchResult closePreviousMonth(String stdDt) throws Exception {
		BatchResult result = new BatchResult("PfCommission.closePreviousMonth");
		String closeYm = DtUtil.addYm(stdDt.substring(0, 6), -1);
		try {
			result.success(pfCommissionProcService.closeMonth(closeYm, batchUser()));
		} catch (BizRuleException e) {
			result.fail(closeYm, e.getMessage());
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 원천 파일의 건수/금액과 대사한다. */
	public BatchResult reconcileFile(String stdDt, String srcSysCd, InputStream in) throws Exception {
		BatchResult result = new BatchResult("PfCommission.reconcileFile");
		PfCommissionIfRecord record = new PfCommissionIfRecord();
		record.read(in);
		if (pfCommissionProcService.reconcile(stdDt, srcSysCd, record.getTotalCnt(), record.getTotalAmt(), batchUser())) {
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
