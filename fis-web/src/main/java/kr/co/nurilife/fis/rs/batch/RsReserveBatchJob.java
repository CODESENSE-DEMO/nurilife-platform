package kr.co.nurilife.fis.rs.batch;

import java.io.InputStream;
import java.io.OutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.fis.rs.service.RsReserveFlow;
import kr.co.nurilife.fis.rs.service.RsReserveIfRecord;
import kr.co.nurilife.fis.rs.service.RsReserveProcService;
import kr.co.nurilife.fis.rs.service.RsReserveService;
import kr.co.nurilife.fis.rs.service.RsReserveVO;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.vo.LoginVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Component;

/**
 * @Class Name : RsReserveBatchJob.java
 * @Description : 책임준비금 배치 (기한점검/연계/집계)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.26     서준호         최초생성
 * @ 2016.05.07     서준호         CSR-2016-0185 성능 개선(인덱스 힌트 추가)
 * @ 2024.02.08     박지영         CSR-2024-0204 불필요 로그 정리
 * @ 2024.07.28     박지영         CSR-2024-0449 예외처리 보완
 * @ 2024.10.07     최동욱         CSR-2024-0434 운영 오류 수정
 *
 * @author 누리생명 회계·결산시스템 개발팀 (서준호)
 * @since 2012.04.26
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Component("rsReserveBatchJob")
public class RsReserveBatchJob {

	private static final Logger LOGGER = LoggerFactory.getLogger(RsReserveBatchJob.class);

	private static final String BATCH_USER_ID = "BATCH";

	@Resource(name = "rsReserveService")
	private RsReserveService rsReserveService;

	@Resource(name = "rsReserveProcService")
	private RsReserveProcService rsReserveProcService;

	/** 기한이 지난 미처리 건을 찾아 로그로 남긴다. */
	public BatchResult checkOverdue(String stdDt) throws Exception {
		BatchResult result = new BatchResult("RsReserve.checkOverdue");
		for (RsReserveVO vo : rsReserveProcService.retrieveOverdue(stdDt)) {
			LOGGER.warn("[책임준비금] 기한경과 {} 상태={} 기준일={}", vo.getReserveNo(), RsReserveFlow.RULE.stateName(vo.getStatCd()), vo.getBaseDt());
			result.success();
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 기준일 자료를 연계파일로 내보낸다. */
	public BatchResult exportFile(String stdDt, OutputStream out) throws Exception {
		BatchResult result = new BatchResult("RsReserve.exportFile");
		RsReserveIfRecord record = new RsReserveIfRecord();
		record.write(rsReserveProcService.retrieveForExport(stdDt), stdDt, out);
		result.success(record.getTotalCnt());
		LOGGER.info(result.toString());
		return result;
	}

	/** 받은 연계파일을 등록한다. 한 건이 잘못돼도 나머지는 계속 등록한다. */
	public BatchResult importFile(InputStream in) throws Exception {
		BatchResult result = new BatchResult("RsReserve.importFile");
		for (RsReserveVO vo : new RsReserveIfRecord().read(in)) {
			try {
				vo.setRegId(BATCH_USER_ID);
				vo.setUpdId(BATCH_USER_ID);
				rsReserveService.insertRsReserve(vo);
				result.success();
			} catch (BizRuleException e) {
				result.fail(vo.getReserveNo(), e.getMessage());
			} catch (DataAccessException e) {
				LOGGER.error("[책임준비금] 등록 실패 {}", vo.getReserveNo(), e);
				result.fail(vo.getReserveNo(), "DB 오류");
			}
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 월마감. 기준일이 속한 달의 전월을 마감한다. */
	public BatchResult closePreviousMonth(String stdDt) throws Exception {
		BatchResult result = new BatchResult("RsReserve.closePreviousMonth");
		String closeYm = DtUtil.addYm(stdDt.substring(0, 6), -1);
		try {
			result.success(rsReserveProcService.closeMonth(closeYm, batchUser()));
		} catch (BizRuleException e) {
			result.fail(closeYm, e.getMessage());
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 원천 파일의 건수/금액과 대사한다. */
	public BatchResult reconcileFile(String stdDt, String srcSysCd, InputStream in) throws Exception {
		BatchResult result = new BatchResult("RsReserve.reconcileFile");
		RsReserveIfRecord record = new RsReserveIfRecord();
		record.read(in);
		if (rsReserveProcService.reconcile(stdDt, srcSysCd, record.getTotalCnt(), record.getTotalAmt(), batchUser())) {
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
