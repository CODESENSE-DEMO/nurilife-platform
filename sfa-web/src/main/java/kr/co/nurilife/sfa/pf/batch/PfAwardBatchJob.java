package kr.co.nurilife.sfa.pf.batch;

import java.io.InputStream;
import java.io.OutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.pf.service.PfAwardFlow;
import kr.co.nurilife.sfa.pf.service.PfAwardIfRecord;
import kr.co.nurilife.sfa.pf.service.PfAwardProcService;
import kr.co.nurilife.sfa.pf.service.PfAwardService;
import kr.co.nurilife.sfa.pf.service.PfAwardVO;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Component;

/**
 * @Class Name : PfAwardBatchJob.java
 * @Description : 시상 배치 (기한점검/연계/집계)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.05     강민호         최초생성
 * @ 2016.02.19     강민호         CSR-2016-0196 검색조건 기본값 변경
 * @ 2021.10.12     최동욱         CSR-2021-0856 권한 체크 추가
 * @ 2022.06.03     윤태식         CSR-2022-0233 컬럼 추가에 따른 수정
 *
 * @author 누리생명 영업지원시스템 개발팀 (강민호)
 * @since 2015.07.05
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Component("pfAwardBatchJob")
public class PfAwardBatchJob {

	private static final Logger LOGGER = LoggerFactory.getLogger(PfAwardBatchJob.class);

	private static final String BATCH_USER_ID = "BATCH";

	@Resource(name = "pfAwardService")
	private PfAwardService pfAwardService;

	@Resource(name = "pfAwardProcService")
	private PfAwardProcService pfAwardProcService;

	/** 기한이 지난 미처리 건을 찾아 로그로 남긴다. */
	public BatchResult checkOverdue(String stdDt) throws Exception {
		BatchResult result = new BatchResult("PfAward.checkOverdue");
		for (PfAwardVO vo : pfAwardProcService.retrieveOverdue(stdDt)) {
			LOGGER.warn("[시상] 기한경과 {} 상태={} 기준일={}", vo.getAwardNo(), PfAwardFlow.RULE.stateName(vo.getStatCd()), vo.getAwardDt());
			result.success();
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 기준일 자료를 연계파일로 내보낸다. */
	public BatchResult exportFile(String stdDt, OutputStream out) throws Exception {
		BatchResult result = new BatchResult("PfAward.exportFile");
		PfAwardIfRecord record = new PfAwardIfRecord();
		record.write(pfAwardProcService.retrieveForExport(stdDt), stdDt, out);
		result.success(record.getTotalCnt());
		LOGGER.info(result.toString());
		return result;
	}

	/** 받은 연계파일을 등록한다. 한 건이 잘못돼도 나머지는 계속 등록한다. */
	public BatchResult importFile(InputStream in) throws Exception {
		BatchResult result = new BatchResult("PfAward.importFile");
		for (PfAwardVO vo : new PfAwardIfRecord().read(in)) {
			try {
				vo.setRegId(BATCH_USER_ID);
				vo.setUpdId(BATCH_USER_ID);
				pfAwardService.registPfAward(vo);
				result.success();
			} catch (BizRuleException e) {
				result.fail(vo.getAwardNo(), e.getMessage());
			} catch (DataAccessException e) {
				LOGGER.error("[시상] 등록 실패 {}", vo.getAwardNo(), e);
				result.fail(vo.getAwardNo(), "DB 오류");
			}
		}
		LOGGER.info(result.toString());
		return result;
	}
}
