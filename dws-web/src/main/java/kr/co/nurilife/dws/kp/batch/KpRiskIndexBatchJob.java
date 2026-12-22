package kr.co.nurilife.dws.kp.batch;

import java.io.InputStream;
import java.io.OutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.dws.kp.service.KpRiskIndexFlow;
import kr.co.nurilife.dws.kp.service.KpRiskIndexIfRecord;
import kr.co.nurilife.dws.kp.service.KpRiskIndexProcService;
import kr.co.nurilife.dws.kp.service.KpRiskIndexService;
import kr.co.nurilife.dws.kp.service.KpRiskIndexVO;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.vo.LoginVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Component;

/**
 * @Class Name : KpRiskIndexBatchJob.java
 * @Description : 리스크지표 배치 (기한점검/연계/집계)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.12     강민호         최초생성
 * @ 2021.01.12     윤태식         CSR-2021-0577 정렬순서 변경
 * @ 2021.11.24     서준호         CSR-2021-0536 검색조건 기본값 변경
 * @ 2024.03.18     황보람         CSR-2024-0030 컬럼 추가에 따른 수정
 *
 * @author 누리생명 정보계시스템 개발팀 (강민호)
 * @since 2017.01.12
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Component("kpRiskIndexBatchJob")
public class KpRiskIndexBatchJob {

	private static final Logger LOGGER = LoggerFactory.getLogger(KpRiskIndexBatchJob.class);

	private static final String BATCH_USER_ID = "BATCH";

	@Resource(name = "kpRiskIndexService")
	private KpRiskIndexService kpRiskIndexService;

	@Resource(name = "kpRiskIndexProcService")
	private KpRiskIndexProcService kpRiskIndexProcService;

	/** 기한이 지난 미처리 건을 찾아 로그로 남긴다. */
	public BatchResult checkOverdue(String stdDt) throws Exception {
		BatchResult result = new BatchResult("KpRiskIndex.checkOverdue");
		for (KpRiskIndexVO vo : kpRiskIndexProcService.retrieveOverdue(stdDt)) {
			LOGGER.warn("[리스크지표] 기한경과 {} 상태={} 기준일={}", vo.getRiskNo(), KpRiskIndexFlow.RULE.stateName(vo.getStatCd()), vo.getBaseDt());
			result.success();
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 기준일 자료를 연계파일로 내보낸다. */
	public BatchResult exportFile(String stdDt, OutputStream out) throws Exception {
		BatchResult result = new BatchResult("KpRiskIndex.exportFile");
		KpRiskIndexIfRecord record = new KpRiskIndexIfRecord();
		record.write(kpRiskIndexProcService.retrieveForExport(stdDt), stdDt, out);
		result.success(record.getTotalCnt());
		LOGGER.info(result.toString());
		return result;
	}

	/** 받은 연계파일을 등록한다. 한 건이 잘못돼도 나머지는 계속 등록한다. */
	public BatchResult importFile(InputStream in) throws Exception {
		BatchResult result = new BatchResult("KpRiskIndex.importFile");
		for (KpRiskIndexVO vo : new KpRiskIndexIfRecord().read(in)) {
			try {
				vo.setRegId(BATCH_USER_ID);
				vo.setUpdId(BATCH_USER_ID);
				kpRiskIndexService.registKpRiskIndex(vo);
				result.success();
			} catch (BizRuleException e) {
				result.fail(vo.getRiskNo(), e.getMessage());
			} catch (DataAccessException e) {
				LOGGER.error("[리스크지표] 등록 실패 {}", vo.getRiskNo(), e);
				result.fail(vo.getRiskNo(), "DB 오류");
			}
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 월마감. 기준일이 속한 달의 전월을 마감한다. */
	public BatchResult closePreviousMonth(String stdDt) throws Exception {
		BatchResult result = new BatchResult("KpRiskIndex.closePreviousMonth");
		String closeYm = DtUtil.addYm(stdDt.substring(0, 6), -1);
		try {
			result.success(kpRiskIndexProcService.closeMonth(closeYm, batchUser()));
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
