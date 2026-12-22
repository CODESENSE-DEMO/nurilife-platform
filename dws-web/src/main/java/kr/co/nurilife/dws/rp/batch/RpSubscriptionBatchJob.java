package kr.co.nurilife.dws.rp.batch;

import java.io.InputStream;
import java.io.OutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.dws.rp.service.RpSubscriptionFlow;
import kr.co.nurilife.dws.rp.service.RpSubscriptionIfRecord;
import kr.co.nurilife.dws.rp.service.RpSubscriptionProcService;
import kr.co.nurilife.dws.rp.service.RpSubscriptionService;
import kr.co.nurilife.dws.rp.service.RpSubscriptionVO;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.DtUtil;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Component;

/**
 * @Class Name : RpSubscriptionBatchJob.java
 * @Description : 보고서구독 배치 (기한점검/연계/집계)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.06     한승우         최초생성
 * @ 2019.07.07     강민호         CSR-2019-0044 성능 개선(인덱스 힌트 추가)
 * @ 2021.07.13     윤태식         CSR-2021-0242 개인정보 마스킹 적용
 * @ 2022.05.27     강민호         CSR-2022-0322 권한 체크 추가
 *
 * @author 누리생명 정보계시스템 개발팀 (한승우)
 * @since 2017.01.06
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Component("rpSubscriptionBatchJob")
public class RpSubscriptionBatchJob {

	private static final Logger LOGGER = LoggerFactory.getLogger(RpSubscriptionBatchJob.class);

	private static final String BATCH_USER_ID = "BATCH";

	@Resource(name = "rpSubscriptionService")
	private RpSubscriptionService rpSubscriptionService;

	@Resource(name = "rpSubscriptionProcService")
	private RpSubscriptionProcService rpSubscriptionProcService;

	/** 기한이 지난 미처리 건을 찾아 로그로 남긴다. */
	public BatchResult checkOverdue(String stdDt) throws Exception {
		BatchResult result = new BatchResult("RpSubscription.checkOverdue");
		for (RpSubscriptionVO vo : rpSubscriptionProcService.retrieveOverdue(stdDt)) {
			LOGGER.warn("[보고서구독] 기한경과 {} 상태={} 기준일={}", vo.getSubscNo(), RpSubscriptionFlow.RULE.stateName(vo.getStatCd()), vo.getStartDt());
			result.success();
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 기준일 자료를 연계파일로 내보낸다. */
	public BatchResult exportFile(String stdDt, OutputStream out) throws Exception {
		BatchResult result = new BatchResult("RpSubscription.exportFile");
		RpSubscriptionIfRecord record = new RpSubscriptionIfRecord();
		record.write(rpSubscriptionProcService.retrieveForExport(stdDt), stdDt, out);
		result.success(record.getTotalCnt());
		LOGGER.info(result.toString());
		return result;
	}

	/** 받은 연계파일을 등록한다. 한 건이 잘못돼도 나머지는 계속 등록한다. */
	public BatchResult importFile(InputStream in) throws Exception {
		BatchResult result = new BatchResult("RpSubscription.importFile");
		for (RpSubscriptionVO vo : new RpSubscriptionIfRecord().read(in)) {
			try {
				vo.setRegId(BATCH_USER_ID);
				vo.setUpdId(BATCH_USER_ID);
				rpSubscriptionService.registRpSubscription(vo);
				result.success();
			} catch (BizRuleException e) {
				result.fail(vo.getSubscNo(), e.getMessage());
			} catch (DataAccessException e) {
				LOGGER.error("[보고서구독] 등록 실패 {}", vo.getSubscNo(), e);
				result.fail(vo.getSubscNo(), "DB 오류");
			}
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 일집계. 전일 마감이 늦게 끝나는 경우를 위해 전일분도 다시 만든다. */
	public BatchResult summarize(String stdDt) throws Exception {
		BatchResult result = new BatchResult("RpSubscription.summarize");
		String jobRunNo = "S" + DtUtil.now();
		result.success(rpSubscriptionProcService.summarizeDaily(DtUtil.addDays(stdDt, -1), jobRunNo));
		result.success(rpSubscriptionProcService.summarizeDaily(stdDt, jobRunNo));
		LOGGER.info(result.toString());
		return result;
	}
}
