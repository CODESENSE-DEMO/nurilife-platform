package kr.co.nurilife.ccs.vc.batch;

import java.io.InputStream;
import java.io.OutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.vc.service.VcRemedyFlow;
import kr.co.nurilife.ccs.vc.service.VcRemedyIfRecord;
import kr.co.nurilife.ccs.vc.service.VcRemedyProcService;
import kr.co.nurilife.ccs.vc.service.VcRemedyService;
import kr.co.nurilife.ccs.vc.service.VcRemedyVO;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.vo.LoginVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Component;

/**
 * @Class Name : VcRemedyBatchJob.java
 * @Description : 개선과제 배치 (기한점검/연계/집계)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.25     황보람         최초생성
 * @ 2015.04.23     한승우         CSR-2015-0368 금감원 지적사항 반영
 * @ 2017.11.13     강민호         CSR-2017-0326 상품 개정 반영
 *
 * @author 누리생명 콜센터시스템 개발팀 (황보람)
 * @since 2013.09.25
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Component("vcRemedyBatchJob")
public class VcRemedyBatchJob {

	private static final Logger LOGGER = LoggerFactory.getLogger(VcRemedyBatchJob.class);

	private static final String BATCH_USER_ID = "BATCH";

	@Resource(name = "vcRemedyService")
	private VcRemedyService vcRemedyService;

	@Resource(name = "vcRemedyProcService")
	private VcRemedyProcService vcRemedyProcService;

	/** 기한이 지난 미처리 건을 찾아 로그로 남긴다. */
	public BatchResult checkOverdue(String stdDt) throws Exception {
		BatchResult result = new BatchResult("VcRemedy.checkOverdue");
		for (VcRemedyVO vo : vcRemedyProcService.retrieveOverdue(stdDt)) {
			LOGGER.warn("[개선과제] 기한경과 {} 상태={} 기준일={}", vo.getRemedyNo(), VcRemedyFlow.RULE.stateName(vo.getStatCd()), vo.getPlanStartDt());
			result.success();
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 기준일 자료를 연계파일로 내보낸다. */
	public BatchResult exportFile(String stdDt, OutputStream out) throws Exception {
		BatchResult result = new BatchResult("VcRemedy.exportFile");
		VcRemedyIfRecord record = new VcRemedyIfRecord();
		record.write(vcRemedyProcService.retrieveForExport(stdDt), stdDt, out);
		result.success(record.getTotalCnt());
		LOGGER.info(result.toString());
		return result;
	}

	/** 받은 연계파일을 등록한다. 한 건이 잘못돼도 나머지는 계속 등록한다. */
	public BatchResult importFile(InputStream in) throws Exception {
		BatchResult result = new BatchResult("VcRemedy.importFile");
		for (VcRemedyVO vo : new VcRemedyIfRecord().read(in)) {
			try {
				vo.setRegId(BATCH_USER_ID);
				vo.setUpdId(BATCH_USER_ID);
				vcRemedyService.insertVcRemedy(vo);
				result.success();
			} catch (BizRuleException e) {
				result.fail(vo.getRemedyNo(), e.getMessage());
			} catch (DataAccessException e) {
				LOGGER.error("[개선과제] 등록 실패 {}", vo.getRemedyNo(), e);
				result.fail(vo.getRemedyNo(), "DB 오류");
			}
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 월마감. 기준일이 속한 달의 전월을 마감한다. */
	public BatchResult closePreviousMonth(String stdDt) throws Exception {
		BatchResult result = new BatchResult("VcRemedy.closePreviousMonth");
		String closeYm = DtUtil.addYm(stdDt.substring(0, 6), -1);
		try {
			result.success(vcRemedyProcService.closeMonth(closeYm, batchUser()));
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
