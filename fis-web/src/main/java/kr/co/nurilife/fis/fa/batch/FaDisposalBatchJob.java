package kr.co.nurilife.fis.fa.batch;

import java.io.InputStream;
import java.io.OutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.fis.fa.service.FaDisposalFlow;
import kr.co.nurilife.fis.fa.service.FaDisposalIfRecord;
import kr.co.nurilife.fis.fa.service.FaDisposalProcService;
import kr.co.nurilife.fis.fa.service.FaDisposalService;
import kr.co.nurilife.fis.fa.service.FaDisposalVO;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Component;

/**
 * @Class Name : FaDisposalBatchJob.java
 * @Description : 자산처분 배치 (기한점검/연계/집계)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.01     윤태식         최초생성
 * @ 2015.03.27     신미경         CSR-2015-0142 화면 항목 변경
 * @ 2017.03.16     강민호         CSR-2017-0624 금감원 지적사항 반영
 * @ 2021.02.18     박지영         CSR-2021-0606 개인정보 마스킹 적용
 * @ 2021.06.12     이정민         CSR-2021-0851 화면 항목 변경
 *
 * @author 누리생명 회계·결산시스템 개발팀 (윤태식)
 * @since 2012.04.01
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Component("faDisposalBatchJob")
public class FaDisposalBatchJob {

	private static final Logger LOGGER = LoggerFactory.getLogger(FaDisposalBatchJob.class);

	private static final String BATCH_USER_ID = "BATCH";

	@Resource(name = "faDisposalService")
	private FaDisposalService faDisposalService;

	@Resource(name = "faDisposalProcService")
	private FaDisposalProcService faDisposalProcService;

	/** 기한이 지난 미처리 건을 찾아 로그로 남긴다. */
	public BatchResult checkOverdue(String stdDt) throws Exception {
		BatchResult result = new BatchResult("FaDisposal.checkOverdue");
		for (FaDisposalVO vo : faDisposalProcService.retrieveOverdue(stdDt)) {
			LOGGER.warn("[자산처분] 기한경과 {} 상태={} 기준일={}", vo.getDisposalNo(), FaDisposalFlow.RULE.stateName(vo.getStatCd()), vo.getDisposalDt());
			result.success();
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 기준일 자료를 연계파일로 내보낸다. */
	public BatchResult exportFile(String stdDt, OutputStream out) throws Exception {
		BatchResult result = new BatchResult("FaDisposal.exportFile");
		FaDisposalIfRecord record = new FaDisposalIfRecord();
		record.write(faDisposalProcService.retrieveForExport(stdDt), stdDt, out);
		result.success(record.getTotalCnt());
		LOGGER.info(result.toString());
		return result;
	}

	/** 받은 연계파일을 등록한다. 한 건이 잘못돼도 나머지는 계속 등록한다. */
	public BatchResult importFile(InputStream in) throws Exception {
		BatchResult result = new BatchResult("FaDisposal.importFile");
		for (FaDisposalVO vo : new FaDisposalIfRecord().read(in)) {
			try {
				vo.setRegId(BATCH_USER_ID);
				vo.setUpdId(BATCH_USER_ID);
				faDisposalService.insertFaDisposal(vo);
				result.success();
			} catch (BizRuleException e) {
				result.fail(vo.getDisposalNo(), e.getMessage());
			} catch (DataAccessException e) {
				LOGGER.error("[자산처분] 등록 실패 {}", vo.getDisposalNo(), e);
				result.fail(vo.getDisposalNo(), "DB 오류");
			}
		}
		LOGGER.info(result.toString());
		return result;
	}
}
