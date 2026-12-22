package kr.co.nurilife.ccs.vc.batch;

import java.io.InputStream;
import java.io.OutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.vc.service.VcComplaintFlow;
import kr.co.nurilife.ccs.vc.service.VcComplaintIfRecord;
import kr.co.nurilife.ccs.vc.service.VcComplaintProcService;
import kr.co.nurilife.ccs.vc.service.VcComplaintService;
import kr.co.nurilife.ccs.vc.service.VcComplaintVO;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Component;

/**
 * @Class Name : VcComplaintBatchJob.java
 * @Description : 민원 배치 (기한점검/연계/집계)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.18     한승우         최초생성
 * @ 2020.03.07     이정민         CSR-2020-0472 운영 오류 수정
 * @ 2020.03.12     조은비         CSR-2020-0805 금감원 지적사항 반영
 *
 * @author 누리생명 콜센터시스템 개발팀 (한승우)
 * @since 2013.09.18
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Component("vcComplaintBatchJob")
public class VcComplaintBatchJob {

	private static final Logger LOGGER = LoggerFactory.getLogger(VcComplaintBatchJob.class);

	private static final String BATCH_USER_ID = "BATCH";

	@Resource(name = "vcComplaintService")
	private VcComplaintService vcComplaintService;

	@Resource(name = "vcComplaintProcService")
	private VcComplaintProcService vcComplaintProcService;

	/** 기한이 지난 미처리 건을 찾아 로그로 남긴다. */
	public BatchResult checkOverdue(String stdDt) throws Exception {
		BatchResult result = new BatchResult("VcComplaint.checkOverdue");
		for (VcComplaintVO vo : vcComplaintProcService.retrieveOverdue(stdDt)) {
			LOGGER.warn("[민원] 기한경과 {} 상태={} 기준일={}", vo.getComplaintNo(), VcComplaintFlow.RULE.stateName(vo.getStatCd()), vo.getReceiveDt());
			result.success();
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 기준일 자료를 연계파일로 내보낸다. */
	public BatchResult exportFile(String stdDt, OutputStream out) throws Exception {
		BatchResult result = new BatchResult("VcComplaint.exportFile");
		VcComplaintIfRecord record = new VcComplaintIfRecord();
		record.write(vcComplaintProcService.retrieveForExport(stdDt), stdDt, out);
		result.success(record.getTotalCnt());
		LOGGER.info(result.toString());
		return result;
	}

	/** 받은 연계파일을 등록한다. 한 건이 잘못돼도 나머지는 계속 등록한다. */
	public BatchResult importFile(InputStream in) throws Exception {
		BatchResult result = new BatchResult("VcComplaint.importFile");
		for (VcComplaintVO vo : new VcComplaintIfRecord().read(in)) {
			try {
				vo.setRegId(BATCH_USER_ID);
				vo.setUpdId(BATCH_USER_ID);
				vcComplaintService.insertVcComplaint(vo);
				result.success();
			} catch (BizRuleException e) {
				result.fail(vo.getComplaintNo(), e.getMessage());
			} catch (DataAccessException e) {
				LOGGER.error("[민원] 등록 실패 {}", vo.getComplaintNo(), e);
				result.fail(vo.getComplaintNo(), "DB 오류");
			}
		}
		LOGGER.info(result.toString());
		return result;
	}
}
