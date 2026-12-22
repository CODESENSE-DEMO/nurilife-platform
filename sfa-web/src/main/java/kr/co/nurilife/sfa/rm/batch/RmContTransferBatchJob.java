package kr.co.nurilife.sfa.rm.batch;

import java.io.InputStream;
import java.io.OutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.rm.service.RmContTransferFlow;
import kr.co.nurilife.sfa.rm.service.RmContTransferIfRecord;
import kr.co.nurilife.sfa.rm.service.RmContTransferProcService;
import kr.co.nurilife.sfa.rm.service.RmContTransferService;
import kr.co.nurilife.sfa.rm.service.RmContTransferTrgtVO;
import kr.co.nurilife.sfa.rm.service.RmContTransferVO;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.vo.LoginVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Component;

/**
 * @Class Name : RmContTransferBatchJob.java
 * @Description : 계약이관 배치 (기한점검/연계/집계)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.05     신미경         최초생성
 *
 * @author 누리생명 영업지원시스템 개발팀 (신미경)
 * @since 2015.07.05
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Component("rmContTransferBatchJob")
public class RmContTransferBatchJob {

	private static final Logger LOGGER = LoggerFactory.getLogger(RmContTransferBatchJob.class);

	private static final String BATCH_USER_ID = "BATCH";

	/** 대상 테이블에는 요약만 남기고 상세는 로그/오류 테이블에서 본다 */
	private static final String ERROR_REASON = "업무규칙 위반";

	@Resource(name = "rmContTransferService")
	private RmContTransferService rmContTransferService;

	@Resource(name = "rmContTransferProcService")
	private RmContTransferProcService rmContTransferProcService;

	/** 기한이 지난 미처리 건을 찾아 로그로 남긴다. */
	public BatchResult checkOverdue(String stdDt) throws Exception {
		BatchResult result = new BatchResult("RmContTransfer.checkOverdue");
		for (RmContTransferVO vo : rmContTransferProcService.retrieveOverdue(stdDt)) {
			LOGGER.warn("[계약이관] 기한경과 {} 상태={} 기준일={}", vo.getContTransferNo(), RmContTransferFlow.RULE.stateName(vo.getStatCd()), vo.getTransferDt());
			result.success();
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 기준일 자료를 연계파일로 내보낸다. */
	public BatchResult exportFile(String stdDt, OutputStream out) throws Exception {
		BatchResult result = new BatchResult("RmContTransfer.exportFile");
		RmContTransferIfRecord record = new RmContTransferIfRecord();
		record.write(rmContTransferProcService.retrieveForExport(stdDt), stdDt, out);
		result.success(record.getTotalCnt());
		LOGGER.info(result.toString());
		return result;
	}

	/** 받은 연계파일을 등록한다. 한 건이 잘못돼도 나머지는 계속 등록한다. */
	public BatchResult importFile(InputStream in) throws Exception {
		BatchResult result = new BatchResult("RmContTransfer.importFile");
		for (RmContTransferVO vo : new RmContTransferIfRecord().read(in)) {
			try {
				vo.setRegId(BATCH_USER_ID);
				vo.setUpdId(BATCH_USER_ID);
				rmContTransferService.registRmContTransfer(vo);
				result.success();
			} catch (BizRuleException e) {
				result.fail(vo.getContTransferNo(), e.getMessage());
			} catch (DataAccessException e) {
				LOGGER.error("[계약이관] 등록 실패 {}", vo.getContTransferNo(), e);
				result.fail(vo.getContTransferNo(), "DB 오류");
			}
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 대상을 뽑아 한 건씩 배정 처리한다. 건마다 트랜잭션이 따로라 실패한 건만 남는다. */
	public BatchResult processTarget(String stdDt) throws Exception {
		BatchResult result = new BatchResult("RmContTransfer.processTarget");
		rmContTransferProcService.extractTarget(stdDt, batchUser());
		for (RmContTransferTrgtVO target : rmContTransferProcService.retrieveOpenTarget(stdDt)) {
			try {
				rmContTransferProcService.assign(target.getTrgtNo(), batchUser(), "일괄처리 " + stdDt);
				rmContTransferProcService.recordTarget(target, "01", null);
				result.success();
			} catch (BizRuleException e) {
				rmContTransferProcService.recordTarget(target, "02", ERROR_REASON);
				rmContTransferProcService.recordError(target.getTrgtNo(), "BATCH", e.getMessage(), batchUser());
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
