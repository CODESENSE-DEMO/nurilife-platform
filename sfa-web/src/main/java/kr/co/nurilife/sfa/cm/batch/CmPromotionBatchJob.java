package kr.co.nurilife.sfa.cm.batch;

import java.io.InputStream;
import java.io.OutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.cm.service.CmPromotionFlow;
import kr.co.nurilife.sfa.cm.service.CmPromotionIfRecord;
import kr.co.nurilife.sfa.cm.service.CmPromotionProcService;
import kr.co.nurilife.sfa.cm.service.CmPromotionService;
import kr.co.nurilife.sfa.cm.service.CmPromotionVO;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.vo.LoginVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Component;

/**
 * @Class Name : CmPromotionBatchJob.java
 * @Description : 시책 배치 (기한점검/연계/집계)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.11     조은비         최초생성
 * @ 2016.11.12     서준호         CSR-2016-0475 운영 오류 수정
 * @ 2017.11.25     김성훈         CSR-2017-0066 검색조건 기본값 변경
 * @ 2020.08.13     장혜린         CSR-2020-0722 금감원 지적사항 반영
 *
 * @author 누리생명 영업지원시스템 개발팀 (조은비)
 * @since 2015.07.11
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Component("cmPromotionBatchJob")
public class CmPromotionBatchJob {

	private static final Logger LOGGER = LoggerFactory.getLogger(CmPromotionBatchJob.class);

	private static final String BATCH_USER_ID = "BATCH";

	@Resource(name = "cmPromotionService")
	private CmPromotionService cmPromotionService;

	@Resource(name = "cmPromotionProcService")
	private CmPromotionProcService cmPromotionProcService;

	/** 기한이 지난 미처리 건을 찾아 로그로 남긴다. */
	public BatchResult checkOverdue(String stdDt) throws Exception {
		BatchResult result = new BatchResult("CmPromotion.checkOverdue");
		for (CmPromotionVO vo : cmPromotionProcService.retrieveOverdue(stdDt)) {
			LOGGER.warn("[시책] 기한경과 {} 상태={} 기준일={}", vo.getPromoNo(), CmPromotionFlow.RULE.stateName(vo.getStatCd()), vo.getApplyStartDt());
			result.success();
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 기준일 자료를 연계파일로 내보낸다. */
	public BatchResult exportFile(String stdDt, OutputStream out) throws Exception {
		BatchResult result = new BatchResult("CmPromotion.exportFile");
		CmPromotionIfRecord record = new CmPromotionIfRecord();
		record.write(cmPromotionProcService.retrieveForExport(stdDt), stdDt, out);
		result.success(record.getTotalCnt());
		LOGGER.info(result.toString());
		return result;
	}

	/** 받은 연계파일을 등록한다. 한 건이 잘못돼도 나머지는 계속 등록한다. */
	public BatchResult importFile(InputStream in) throws Exception {
		BatchResult result = new BatchResult("CmPromotion.importFile");
		for (CmPromotionVO vo : new CmPromotionIfRecord().read(in)) {
			try {
				vo.setRegId(BATCH_USER_ID);
				vo.setUpdId(BATCH_USER_ID);
				cmPromotionService.registCmPromotion(vo);
				result.success();
			} catch (BizRuleException e) {
				result.fail(vo.getPromoNo(), e.getMessage());
			} catch (DataAccessException e) {
				LOGGER.error("[시책] 등록 실패 {}", vo.getPromoNo(), e);
				result.fail(vo.getPromoNo(), "DB 오류");
			}
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 월마감. 기준일이 속한 달의 전월을 마감한다. */
	public BatchResult closePreviousMonth(String stdDt) throws Exception {
		BatchResult result = new BatchResult("CmPromotion.closePreviousMonth");
		String closeYm = DtUtil.addYm(stdDt.substring(0, 6), -1);
		try {
			result.success(cmPromotionProcService.closeMonth(closeYm, batchUser()));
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
