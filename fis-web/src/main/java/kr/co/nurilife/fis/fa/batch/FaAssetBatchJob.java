package kr.co.nurilife.fis.fa.batch;

import java.io.InputStream;
import java.io.OutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.fis.fa.service.FaAssetFlow;
import kr.co.nurilife.fis.fa.service.FaAssetIfRecord;
import kr.co.nurilife.fis.fa.service.FaAssetProcService;
import kr.co.nurilife.fis.fa.service.FaAssetService;
import kr.co.nurilife.fis.fa.service.FaAssetVO;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.vo.LoginVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Component;

/**
 * @Class Name : FaAssetBatchJob.java
 * @Description : 고정자산 배치 (기한점검/연계/집계)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.17     김성훈         최초생성
 *
 * @author 누리생명 회계·결산시스템 개발팀 (김성훈)
 * @since 2012.04.17
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Component("faAssetBatchJob")
public class FaAssetBatchJob {

	private static final Logger LOGGER = LoggerFactory.getLogger(FaAssetBatchJob.class);

	private static final String BATCH_USER_ID = "BATCH";

	@Resource(name = "faAssetService")
	private FaAssetService faAssetService;

	@Resource(name = "faAssetProcService")
	private FaAssetProcService faAssetProcService;

	/** 기한이 지난 미처리 건을 찾아 로그로 남긴다. */
	public BatchResult checkOverdue(String stdDt) throws Exception {
		BatchResult result = new BatchResult("FaAsset.checkOverdue");
		for (FaAssetVO vo : faAssetProcService.retrieveOverdue(stdDt)) {
			LOGGER.warn("[고정자산] 기한경과 {} 상태={} 기준일={}", vo.getAssetNo(), FaAssetFlow.RULE.stateName(vo.getStatCd()), vo.getAcquireDt());
			result.success();
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 기준일 자료를 연계파일로 내보낸다. */
	public BatchResult exportFile(String stdDt, OutputStream out) throws Exception {
		BatchResult result = new BatchResult("FaAsset.exportFile");
		FaAssetIfRecord record = new FaAssetIfRecord();
		record.write(faAssetProcService.retrieveForExport(stdDt), stdDt, out);
		result.success(record.getTotalCnt());
		LOGGER.info(result.toString());
		return result;
	}

	/** 받은 연계파일을 등록한다. 한 건이 잘못돼도 나머지는 계속 등록한다. */
	public BatchResult importFile(InputStream in) throws Exception {
		BatchResult result = new BatchResult("FaAsset.importFile");
		for (FaAssetVO vo : new FaAssetIfRecord().read(in)) {
			try {
				vo.setRegId(BATCH_USER_ID);
				vo.setUpdId(BATCH_USER_ID);
				faAssetService.insertFaAsset(vo);
				result.success();
			} catch (BizRuleException e) {
				result.fail(vo.getAssetNo(), e.getMessage());
			} catch (DataAccessException e) {
				LOGGER.error("[고정자산] 등록 실패 {}", vo.getAssetNo(), e);
				result.fail(vo.getAssetNo(), "DB 오류");
			}
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 월마감. 기준일이 속한 달의 전월을 마감한다. */
	public BatchResult closePreviousMonth(String stdDt) throws Exception {
		BatchResult result = new BatchResult("FaAsset.closePreviousMonth");
		String closeYm = DtUtil.addYm(stdDt.substring(0, 6), -1);
		try {
			result.success(faAssetProcService.closeMonth(closeYm, batchUser()));
		} catch (BizRuleException e) {
			result.fail(closeYm, e.getMessage());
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
