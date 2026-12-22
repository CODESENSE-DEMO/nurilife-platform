package kr.co.nurilife.sfa.rm.batch;

import java.io.InputStream;
import java.io.OutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.rm.service.RmDismissFlow;
import kr.co.nurilife.sfa.rm.service.RmDismissIfRecord;
import kr.co.nurilife.sfa.rm.service.RmDismissProcService;
import kr.co.nurilife.sfa.rm.service.RmDismissService;
import kr.co.nurilife.sfa.rm.service.RmDismissVO;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.vo.LoginVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Component;

/**
 * @Class Name : RmDismissBatchJob.java
 * @Description : 해촉 배치 (기한점검/연계/집계)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.02     최동욱         최초생성
 * @ 2019.08.15     김성훈         CSR-2019-0194 권한 체크 추가
 * @ 2022.01.17     장혜린         CSR-2022-0489 권한 체크 추가
 * @ 2022.09.27     정수진         CSR-2022-0696 정렬순서 변경
 * @ 2024.09.02     김성훈         CSR-2024-0082 예외처리 보완
 *
 * @author 누리생명 영업지원시스템 개발팀 (최동욱)
 * @since 2015.07.02
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Component("rmDismissBatchJob")
public class RmDismissBatchJob {

	private static final Logger LOGGER = LoggerFactory.getLogger(RmDismissBatchJob.class);

	private static final String BATCH_USER_ID = "BATCH";

	@Resource(name = "rmDismissService")
	private RmDismissService rmDismissService;

	@Resource(name = "rmDismissProcService")
	private RmDismissProcService rmDismissProcService;

	/** 기한이 지난 미처리 건을 찾아 로그로 남긴다. */
	public BatchResult checkOverdue(String stdDt) throws Exception {
		BatchResult result = new BatchResult("RmDismiss.checkOverdue");
		for (RmDismissVO vo : rmDismissProcService.retrieveOverdue(stdDt)) {
			LOGGER.warn("[해촉] 기한경과 {} 상태={} 기준일={}", vo.getDismissNo(), RmDismissFlow.RULE.stateName(vo.getStatCd()), vo.getRequestDt());
			result.success();
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 기준일 자료를 연계파일로 내보낸다. */
	public BatchResult exportFile(String stdDt, OutputStream out) throws Exception {
		BatchResult result = new BatchResult("RmDismiss.exportFile");
		RmDismissIfRecord record = new RmDismissIfRecord();
		record.write(rmDismissProcService.retrieveForExport(stdDt), stdDt, out);
		result.success(record.getTotalCnt());
		LOGGER.info(result.toString());
		return result;
	}

	/** 받은 연계파일을 등록한다. 한 건이 잘못돼도 나머지는 계속 등록한다. */
	public BatchResult importFile(InputStream in) throws Exception {
		BatchResult result = new BatchResult("RmDismiss.importFile");
		for (RmDismissVO vo : new RmDismissIfRecord().read(in)) {
			try {
				vo.setRegId(BATCH_USER_ID);
				vo.setUpdId(BATCH_USER_ID);
				rmDismissService.registRmDismiss(vo);
				result.success();
			} catch (BizRuleException e) {
				result.fail(vo.getDismissNo(), e.getMessage());
			} catch (DataAccessException e) {
				LOGGER.error("[해촉] 등록 실패 {}", vo.getDismissNo(), e);
				result.fail(vo.getDismissNo(), "DB 오류");
			}
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 원천 파일의 건수/금액과 대사한다. */
	public BatchResult reconcileFile(String stdDt, String srcSysCd, InputStream in) throws Exception {
		BatchResult result = new BatchResult("RmDismiss.reconcileFile");
		RmDismissIfRecord record = new RmDismissIfRecord();
		record.read(in);
		if (rmDismissProcService.reconcile(stdDt, srcSysCd, record.getTotalCnt(), record.getTotalAmt(), batchUser())) {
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
