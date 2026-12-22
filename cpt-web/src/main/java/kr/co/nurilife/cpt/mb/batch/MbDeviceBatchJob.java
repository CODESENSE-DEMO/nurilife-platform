package kr.co.nurilife.cpt.mb.batch;

import java.io.InputStream;
import java.io.OutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.mb.service.MbDeviceFlow;
import kr.co.nurilife.cpt.mb.service.MbDeviceIfRecord;
import kr.co.nurilife.cpt.mb.service.MbDeviceProcService;
import kr.co.nurilife.cpt.mb.service.MbDeviceService;
import kr.co.nurilife.cpt.mb.service.MbDeviceTrgtVO;
import kr.co.nurilife.cpt.mb.service.MbDeviceVO;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.vo.LoginVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Component;

/**
 * @Class Name : MbDeviceBatchJob.java
 * @Description : 등록기기 배치 (기한점검/연계/집계)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.15     김성훈         최초생성
 * @ 2021.05.03     정수진         CSR-2021-0276 차세대 전환 대응
 * @ 2023.10.26     이정민         CSR-2023-0177 조회조건 추가
 *
 * @author 누리생명 고객포털 개발팀 (김성훈)
 * @since 2018.03.15
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Component("mbDeviceBatchJob")
public class MbDeviceBatchJob {

	private static final Logger LOGGER = LoggerFactory.getLogger(MbDeviceBatchJob.class);

	private static final String BATCH_USER_ID = "BATCH";

	/** 대상 테이블에는 요약만 남기고 상세는 로그/오류 테이블에서 본다 */
	private static final String ERROR_REASON = "업무규칙 위반";

	@Resource(name = "mbDeviceService")
	private MbDeviceService mbDeviceService;

	@Resource(name = "mbDeviceProcService")
	private MbDeviceProcService mbDeviceProcService;

	/** 기한이 지난 미처리 건을 찾아 로그로 남긴다. */
	public BatchResult checkOverdue(String stdDt) throws Exception {
		BatchResult result = new BatchResult("MbDevice.checkOverdue");
		for (MbDeviceVO vo : mbDeviceProcService.retrieveOverdue(stdDt)) {
			LOGGER.warn("[등록기기] 기한경과 {} 상태={} 기준일={}", vo.getDeviceNo(), MbDeviceFlow.RULE.stateName(vo.getStatCd()), vo.getRegistDt());
			result.success();
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 기준일 자료를 연계파일로 내보낸다. */
	public BatchResult exportFile(String stdDt, OutputStream out) throws Exception {
		BatchResult result = new BatchResult("MbDevice.exportFile");
		MbDeviceIfRecord record = new MbDeviceIfRecord();
		record.write(mbDeviceProcService.retrieveForExport(stdDt), stdDt, out);
		result.success(record.getTotalCnt());
		LOGGER.info(result.toString());
		return result;
	}

	/** 받은 연계파일을 등록한다. 한 건이 잘못돼도 나머지는 계속 등록한다. */
	public BatchResult importFile(InputStream in) throws Exception {
		BatchResult result = new BatchResult("MbDevice.importFile");
		for (MbDeviceVO vo : new MbDeviceIfRecord().read(in)) {
			try {
				vo.setRegId(BATCH_USER_ID);
				vo.setUpdId(BATCH_USER_ID);
				mbDeviceService.registMbDevice(vo);
				result.success();
			} catch (BizRuleException e) {
				result.fail(vo.getDeviceNo(), e.getMessage());
			} catch (DataAccessException e) {
				LOGGER.error("[등록기기] 등록 실패 {}", vo.getDeviceNo(), e);
				result.fail(vo.getDeviceNo(), "DB 오류");
			}
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 대상을 뽑아 한 건씩 본인확인 처리한다. 건마다 트랜잭션이 따로라 실패한 건만 남는다. */
	public BatchResult processTarget(String stdDt) throws Exception {
		BatchResult result = new BatchResult("MbDevice.processTarget");
		mbDeviceProcService.extractTarget(stdDt, batchUser());
		for (MbDeviceTrgtVO target : mbDeviceProcService.retrieveOpenTarget(stdDt)) {
			try {
				mbDeviceProcService.verify(target.getTrgtNo(), batchUser(), "일괄처리 " + stdDt);
				mbDeviceProcService.recordTarget(target, "01", null);
				result.success();
			} catch (BizRuleException e) {
				mbDeviceProcService.recordTarget(target, "02", ERROR_REASON);
				mbDeviceProcService.recordError(target.getTrgtNo(), "BATCH", e.getMessage(), batchUser());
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
