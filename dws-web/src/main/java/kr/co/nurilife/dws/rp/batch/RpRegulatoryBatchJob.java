package kr.co.nurilife.dws.rp.batch;

import java.io.InputStream;
import java.io.OutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.dws.rp.service.RpRegulatoryFlow;
import kr.co.nurilife.dws.rp.service.RpRegulatoryIfRecord;
import kr.co.nurilife.dws.rp.service.RpRegulatoryProcService;
import kr.co.nurilife.dws.rp.service.RpRegulatoryService;
import kr.co.nurilife.dws.rp.service.RpRegulatoryVO;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.vo.LoginVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Component;

/**
 * @Class Name : RpRegulatoryBatchJob.java
 * @Description : 감독보고 배치 (기한점검/연계/집계)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.10     강민호         최초생성
 * @ 2018.08.20     정수진         CSR-2018-0099 페이징 오류 수정
 * @ 2019.09.25     박지영         CSR-2019-0837 개인정보 마스킹 적용
 * @ 2023.07.20     이정민         CSR-2023-0344 불필요 로그 정리
 *
 * @author 누리생명 정보계시스템 개발팀 (강민호)
 * @since 2017.01.10
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Component("rpRegulatoryBatchJob")
public class RpRegulatoryBatchJob {

	private static final Logger LOGGER = LoggerFactory.getLogger(RpRegulatoryBatchJob.class);

	private static final String BATCH_USER_ID = "BATCH";

	@Resource(name = "rpRegulatoryService")
	private RpRegulatoryService rpRegulatoryService;

	@Resource(name = "rpRegulatoryProcService")
	private RpRegulatoryProcService rpRegulatoryProcService;

	/** 기한이 지난 미처리 건을 찾아 로그로 남긴다. */
	public BatchResult checkOverdue(String stdDt) throws Exception {
		BatchResult result = new BatchResult("RpRegulatory.checkOverdue");
		for (RpRegulatoryVO vo : rpRegulatoryProcService.retrieveOverdue(stdDt)) {
			LOGGER.warn("[감독보고] 기한경과 {} 상태={} 기준일={}", vo.getRegReportNo(), RpRegulatoryFlow.RULE.stateName(vo.getStatCd()), vo.getDueDt());
			result.success();
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 기준일 자료를 연계파일로 내보낸다. */
	public BatchResult exportFile(String stdDt, OutputStream out) throws Exception {
		BatchResult result = new BatchResult("RpRegulatory.exportFile");
		RpRegulatoryIfRecord record = new RpRegulatoryIfRecord();
		record.write(rpRegulatoryProcService.retrieveForExport(stdDt), stdDt, out);
		result.success(record.getTotalCnt());
		LOGGER.info(result.toString());
		return result;
	}

	/** 받은 연계파일을 등록한다. 한 건이 잘못돼도 나머지는 계속 등록한다. */
	public BatchResult importFile(InputStream in) throws Exception {
		BatchResult result = new BatchResult("RpRegulatory.importFile");
		for (RpRegulatoryVO vo : new RpRegulatoryIfRecord().read(in)) {
			try {
				vo.setRegId(BATCH_USER_ID);
				vo.setUpdId(BATCH_USER_ID);
				rpRegulatoryService.registRpRegulatory(vo);
				result.success();
			} catch (BizRuleException e) {
				result.fail(vo.getRegReportNo(), e.getMessage());
			} catch (DataAccessException e) {
				LOGGER.error("[감독보고] 등록 실패 {}", vo.getRegReportNo(), e);
				result.fail(vo.getRegReportNo(), "DB 오류");
			}
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 원천 파일의 건수/금액과 대사한다. */
	public BatchResult reconcileFile(String stdDt, String srcSysCd, InputStream in) throws Exception {
		BatchResult result = new BatchResult("RpRegulatory.reconcileFile");
		RpRegulatoryIfRecord record = new RpRegulatoryIfRecord();
		record.read(in);
		if (rpRegulatoryProcService.reconcile(stdDt, srcSysCd, record.getTotalCnt(), record.getTotalAmt(), batchUser())) {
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
