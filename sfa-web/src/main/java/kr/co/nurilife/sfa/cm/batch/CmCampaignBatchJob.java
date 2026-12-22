package kr.co.nurilife.sfa.cm.batch;

import java.io.InputStream;
import java.io.OutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.cm.service.CmCampaignFlow;
import kr.co.nurilife.sfa.cm.service.CmCampaignIfRecord;
import kr.co.nurilife.sfa.cm.service.CmCampaignProcService;
import kr.co.nurilife.sfa.cm.service.CmCampaignService;
import kr.co.nurilife.sfa.cm.service.CmCampaignTrgtVO;
import kr.co.nurilife.sfa.cm.service.CmCampaignVO;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.vo.LoginVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Component;

/**
 * @Class Name : CmCampaignBatchJob.java
 * @Description : 캠페인 배치 (기한점검/연계/집계)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.15     장혜린         최초생성
 * @ 2016.06.16     오지은         CSR-2016-0570 화면 항목 변경
 * @ 2016.08.01     최동욱         CSR-2016-0251 정렬순서 변경
 * @ 2019.12.16     조은비         CSR-2019-0568 운영 오류 수정
 *
 * @author 누리생명 영업지원시스템 개발팀 (장혜린)
 * @since 2015.07.15
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Component("cmCampaignBatchJob")
public class CmCampaignBatchJob {

	private static final Logger LOGGER = LoggerFactory.getLogger(CmCampaignBatchJob.class);

	private static final String BATCH_USER_ID = "BATCH";

	/** 대상 테이블에는 요약만 남기고 상세는 로그/오류 테이블에서 본다 */
	private static final String ERROR_REASON = "업무규칙 위반";

	@Resource(name = "cmCampaignService")
	private CmCampaignService cmCampaignService;

	@Resource(name = "cmCampaignProcService")
	private CmCampaignProcService cmCampaignProcService;

	/** 기한이 지난 미처리 건을 찾아 로그로 남긴다. */
	public BatchResult checkOverdue(String stdDt) throws Exception {
		BatchResult result = new BatchResult("CmCampaign.checkOverdue");
		for (CmCampaignVO vo : cmCampaignProcService.retrieveOverdue(stdDt)) {
			LOGGER.warn("[캠페인] 기한경과 {} 상태={} 기준일={}", vo.getCampNo(), CmCampaignFlow.RULE.stateName(vo.getStatCd()), vo.getStartDt());
			result.success();
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 기준일 자료를 연계파일로 내보낸다. */
	public BatchResult exportFile(String stdDt, OutputStream out) throws Exception {
		BatchResult result = new BatchResult("CmCampaign.exportFile");
		CmCampaignIfRecord record = new CmCampaignIfRecord();
		record.write(cmCampaignProcService.retrieveForExport(stdDt), stdDt, out);
		result.success(record.getTotalCnt());
		LOGGER.info(result.toString());
		return result;
	}

	/** 받은 연계파일을 등록한다. 한 건이 잘못돼도 나머지는 계속 등록한다. */
	public BatchResult importFile(InputStream in) throws Exception {
		BatchResult result = new BatchResult("CmCampaign.importFile");
		for (CmCampaignVO vo : new CmCampaignIfRecord().read(in)) {
			try {
				vo.setRegId(BATCH_USER_ID);
				vo.setUpdId(BATCH_USER_ID);
				cmCampaignService.registCmCampaign(vo);
				result.success();
			} catch (BizRuleException e) {
				result.fail(vo.getCampNo(), e.getMessage());
			} catch (DataAccessException e) {
				LOGGER.error("[캠페인] 등록 실패 {}", vo.getCampNo(), e);
				result.fail(vo.getCampNo(), "DB 오류");
			}
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 일집계. 전일 마감이 늦게 끝나는 경우를 위해 전일분도 다시 만든다. */
	public BatchResult summarize(String stdDt) throws Exception {
		BatchResult result = new BatchResult("CmCampaign.summarize");
		String jobRunNo = "S" + DtUtil.now();
		result.success(cmCampaignProcService.summarizeDaily(DtUtil.addDays(stdDt, -1), jobRunNo));
		result.success(cmCampaignProcService.summarizeDaily(stdDt, jobRunNo));
		LOGGER.info(result.toString());
		return result;
	}

	/** 대상을 뽑아 한 건씩 배정 처리한다. 건마다 트랜잭션이 따로라 실패한 건만 남는다. */
	public BatchResult processTarget(String stdDt) throws Exception {
		BatchResult result = new BatchResult("CmCampaign.processTarget");
		cmCampaignProcService.extractTarget(stdDt, batchUser());
		for (CmCampaignTrgtVO target : cmCampaignProcService.retrieveOpenTarget(stdDt)) {
			try {
				cmCampaignProcService.assign(target.getTrgtNo(), batchUser(), "일괄처리 " + stdDt);
				cmCampaignProcService.recordTarget(target, "01", null);
				result.success();
			} catch (BizRuleException e) {
				cmCampaignProcService.recordTarget(target, "02", ERROR_REASON);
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
