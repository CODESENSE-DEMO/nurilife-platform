package kr.co.nurilife.ccs.vc.batch;

import java.io.InputStream;
import java.io.OutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.vc.service.VcDisputeFlow;
import kr.co.nurilife.ccs.vc.service.VcDisputeIfRecord;
import kr.co.nurilife.ccs.vc.service.VcDisputeProcService;
import kr.co.nurilife.ccs.vc.service.VcDisputeService;
import kr.co.nurilife.ccs.vc.service.VcDisputeVO;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Component;

/**
 * @Class Name : VcDisputeBatchJob.java
 * @Description : 분쟁조정 배치 (기한점검/연계/집계)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.17     장혜린         최초생성
 * @ 2017.11.15     최동욱         CSR-2017-0121 페이징 오류 수정
 *
 * @author 누리생명 콜센터시스템 개발팀 (장혜린)
 * @since 2013.09.17
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Component("vcDisputeBatchJob")
public class VcDisputeBatchJob {

	private static final Logger LOGGER = LoggerFactory.getLogger(VcDisputeBatchJob.class);

	private static final String BATCH_USER_ID = "BATCH";

	@Resource(name = "vcDisputeService")
	private VcDisputeService vcDisputeService;

	@Resource(name = "vcDisputeProcService")
	private VcDisputeProcService vcDisputeProcService;

	/** 기한이 지난 미처리 건을 찾아 로그로 남긴다. */
	public BatchResult checkOverdue(String stdDt) throws Exception {
		BatchResult result = new BatchResult("VcDispute.checkOverdue");
		for (VcDisputeVO vo : vcDisputeProcService.retrieveOverdue(stdDt)) {
			LOGGER.warn("[분쟁조정] 기한경과 {} 상태={} 기준일={}", vo.getDisputeNo(), VcDisputeFlow.RULE.stateName(vo.getStatCd()), vo.getApplyDt());
			result.success();
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 기준일 자료를 연계파일로 내보낸다. */
	public BatchResult exportFile(String stdDt, OutputStream out) throws Exception {
		BatchResult result = new BatchResult("VcDispute.exportFile");
		VcDisputeIfRecord record = new VcDisputeIfRecord();
		record.write(vcDisputeProcService.retrieveForExport(stdDt), stdDt, out);
		result.success(record.getTotalCnt());
		LOGGER.info(result.toString());
		return result;
	}

	/** 받은 연계파일을 등록한다. 한 건이 잘못돼도 나머지는 계속 등록한다. */
	public BatchResult importFile(InputStream in) throws Exception {
		BatchResult result = new BatchResult("VcDispute.importFile");
		for (VcDisputeVO vo : new VcDisputeIfRecord().read(in)) {
			try {
				vo.setRegId(BATCH_USER_ID);
				vo.setUpdId(BATCH_USER_ID);
				vcDisputeService.insertVcDispute(vo);
				result.success();
			} catch (BizRuleException e) {
				result.fail(vo.getDisputeNo(), e.getMessage());
			} catch (DataAccessException e) {
				LOGGER.error("[분쟁조정] 등록 실패 {}", vo.getDisputeNo(), e);
				result.fail(vo.getDisputeNo(), "DB 오류");
			}
		}
		LOGGER.info(result.toString());
		return result;
	}
}
