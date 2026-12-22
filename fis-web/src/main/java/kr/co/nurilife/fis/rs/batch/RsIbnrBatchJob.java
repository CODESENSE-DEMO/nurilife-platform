package kr.co.nurilife.fis.rs.batch;

import java.io.InputStream;
import java.io.OutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.fis.rs.service.RsIbnrFlow;
import kr.co.nurilife.fis.rs.service.RsIbnrIfRecord;
import kr.co.nurilife.fis.rs.service.RsIbnrProcService;
import kr.co.nurilife.fis.rs.service.RsIbnrService;
import kr.co.nurilife.fis.rs.service.RsIbnrVO;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.vo.LoginVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Component;

/**
 * @Class Name : RsIbnrBatchJob.java
 * @Description : 미보고발생손해액 배치 (기한점검/연계/집계)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.21     최동욱         최초생성
 * @ 2013.03.14     서준호         CSR-2013-0417 불필요 로그 정리
 * @ 2022.01.07     이정민         CSR-2022-0604 검색조건 기본값 변경
 * @ 2024.04.07     황보람         CSR-2024-0369 페이징 오류 수정
 * @ 2024.07.08     조은비         CSR-2024-0365 개인정보 마스킹 적용
 *
 * @author 누리생명 회계·결산시스템 개발팀 (최동욱)
 * @since 2012.04.21
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Component("rsIbnrBatchJob")
public class RsIbnrBatchJob {

	private static final Logger LOGGER = LoggerFactory.getLogger(RsIbnrBatchJob.class);

	private static final String BATCH_USER_ID = "BATCH";

	@Resource(name = "rsIbnrService")
	private RsIbnrService rsIbnrService;

	@Resource(name = "rsIbnrProcService")
	private RsIbnrProcService rsIbnrProcService;

	/** 기한이 지난 미처리 건을 찾아 로그로 남긴다. */
	public BatchResult checkOverdue(String stdDt) throws Exception {
		BatchResult result = new BatchResult("RsIbnr.checkOverdue");
		for (RsIbnrVO vo : rsIbnrProcService.retrieveOverdue(stdDt)) {
			LOGGER.warn("[미보고발생손해액] 기한경과 {} 상태={} 기준일={}", vo.getIbnrNo(), RsIbnrFlow.RULE.stateName(vo.getStatCd()), vo.getBaseDt());
			result.success();
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 기준일 자료를 연계파일로 내보낸다. */
	public BatchResult exportFile(String stdDt, OutputStream out) throws Exception {
		BatchResult result = new BatchResult("RsIbnr.exportFile");
		RsIbnrIfRecord record = new RsIbnrIfRecord();
		record.write(rsIbnrProcService.retrieveForExport(stdDt), stdDt, out);
		result.success(record.getTotalCnt());
		LOGGER.info(result.toString());
		return result;
	}

	/** 받은 연계파일을 등록한다. 한 건이 잘못돼도 나머지는 계속 등록한다. */
	public BatchResult importFile(InputStream in) throws Exception {
		BatchResult result = new BatchResult("RsIbnr.importFile");
		for (RsIbnrVO vo : new RsIbnrIfRecord().read(in)) {
			try {
				vo.setRegId(BATCH_USER_ID);
				vo.setUpdId(BATCH_USER_ID);
				rsIbnrService.insertRsIbnr(vo);
				result.success();
			} catch (BizRuleException e) {
				result.fail(vo.getIbnrNo(), e.getMessage());
			} catch (DataAccessException e) {
				LOGGER.error("[미보고발생손해액] 등록 실패 {}", vo.getIbnrNo(), e);
				result.fail(vo.getIbnrNo(), "DB 오류");
			}
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 원천 파일의 건수/금액과 대사한다. */
	public BatchResult reconcileFile(String stdDt, String srcSysCd, InputStream in) throws Exception {
		BatchResult result = new BatchResult("RsIbnr.reconcileFile");
		RsIbnrIfRecord record = new RsIbnrIfRecord();
		record.read(in);
		if (rsIbnrProcService.reconcile(stdDt, srcSysCd, record.getTotalCnt(), record.getTotalAmt(), batchUser())) {
			result.success();
		} else {
			result.fail(stdDt, "원천(" + srcSysCd + ")과 건수 또는 금액이 다릅니다.");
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
