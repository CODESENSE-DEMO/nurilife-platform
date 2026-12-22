package kr.co.nurilife.fis.ap.batch;

import java.io.InputStream;
import java.io.OutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.fis.ap.service.ApVendorFlow;
import kr.co.nurilife.fis.ap.service.ApVendorIfRecord;
import kr.co.nurilife.fis.ap.service.ApVendorProcService;
import kr.co.nurilife.fis.ap.service.ApVendorService;
import kr.co.nurilife.fis.ap.service.ApVendorVO;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Component;

/**
 * @Class Name : ApVendorBatchJob.java
 * @Description : 거래처 배치 (기한점검/연계/집계)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.23     이정민         최초생성
 * @ 2016.06.17     장혜린         CSR-2016-0286 조회조건 추가
 * @ 2017.07.20     신미경         CSR-2017-0226 성능 개선(인덱스 힌트 추가)
 * @ 2020.02.02     서준호         CSR-2020-0113 정렬순서 변경
 *
 * @author 누리생명 회계·결산시스템 개발팀 (이정민)
 * @since 2012.04.23
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Component("apVendorBatchJob")
public class ApVendorBatchJob {

	private static final Logger LOGGER = LoggerFactory.getLogger(ApVendorBatchJob.class);

	private static final String BATCH_USER_ID = "BATCH";

	@Resource(name = "apVendorService")
	private ApVendorService apVendorService;

	@Resource(name = "apVendorProcService")
	private ApVendorProcService apVendorProcService;

	/** 기한이 지난 미처리 건을 찾아 로그로 남긴다. */
	public BatchResult checkOverdue(String stdDt) throws Exception {
		BatchResult result = new BatchResult("ApVendor.checkOverdue");
		for (ApVendorVO vo : apVendorProcService.retrieveOverdue(stdDt)) {
			LOGGER.warn("[거래처] 기한경과 {} 상태={} 기준일={}", vo.getVendorCd(), ApVendorFlow.RULE.stateName(vo.getStatCd()), vo.getContractStartDt());
			result.success();
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 기준일 자료를 연계파일로 내보낸다. */
	public BatchResult exportFile(String stdDt, OutputStream out) throws Exception {
		BatchResult result = new BatchResult("ApVendor.exportFile");
		ApVendorIfRecord record = new ApVendorIfRecord();
		record.write(apVendorProcService.retrieveForExport(stdDt), stdDt, out);
		result.success(record.getTotalCnt());
		LOGGER.info(result.toString());
		return result;
	}

	/** 받은 연계파일을 등록한다. 한 건이 잘못돼도 나머지는 계속 등록한다. */
	public BatchResult importFile(InputStream in) throws Exception {
		BatchResult result = new BatchResult("ApVendor.importFile");
		for (ApVendorVO vo : new ApVendorIfRecord().read(in)) {
			try {
				vo.setRegId(BATCH_USER_ID);
				vo.setUpdId(BATCH_USER_ID);
				apVendorService.insertApVendor(vo);
				result.success();
			} catch (BizRuleException e) {
				result.fail(vo.getVendorCd(), e.getMessage());
			} catch (DataAccessException e) {
				LOGGER.error("[거래처] 등록 실패 {}", vo.getVendorCd(), e);
				result.fail(vo.getVendorCd(), "DB 오류");
			}
		}
		LOGGER.info(result.toString());
		return result;
	}
}
