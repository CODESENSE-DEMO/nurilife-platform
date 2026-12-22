package kr.co.nurilife.dws.kp.batch;

import java.io.InputStream;
import java.io.OutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.dws.kp.service.KpKpiFlow;
import kr.co.nurilife.dws.kp.service.KpKpiIfRecord;
import kr.co.nurilife.dws.kp.service.KpKpiProcService;
import kr.co.nurilife.dws.kp.service.KpKpiService;
import kr.co.nurilife.dws.kp.service.KpKpiVO;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.vo.LoginVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Component;

/**
 * @Class Name : KpKpiBatchJob.java
 * @Description : 핵심지표 배치 (기한점검/연계/집계)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.21     김성훈         최초생성
 * @ 2019.11.10     조은비         CSR-2019-0587 상품 개정 반영
 *
 * @author 누리생명 정보계시스템 개발팀 (김성훈)
 * @since 2017.01.21
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Component("kpKpiBatchJob")
public class KpKpiBatchJob {

	private static final Logger LOGGER = LoggerFactory.getLogger(KpKpiBatchJob.class);

	private static final String BATCH_USER_ID = "BATCH";

	@Resource(name = "kpKpiService")
	private KpKpiService kpKpiService;

	@Resource(name = "kpKpiProcService")
	private KpKpiProcService kpKpiProcService;

	/** 기한이 지난 미처리 건을 찾아 로그로 남긴다. */
	public BatchResult checkOverdue(String stdDt) throws Exception {
		BatchResult result = new BatchResult("KpKpi.checkOverdue");
		for (KpKpiVO vo : kpKpiProcService.retrieveOverdue(stdDt)) {
			LOGGER.warn("[핵심지표] 기한경과 {} 상태={} 기준일={}", vo.getKpiNo(), KpKpiFlow.RULE.stateName(vo.getStatCd()), vo.getBaseDt());
			result.success();
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 기준일 자료를 연계파일로 내보낸다. */
	public BatchResult exportFile(String stdDt, OutputStream out) throws Exception {
		BatchResult result = new BatchResult("KpKpi.exportFile");
		KpKpiIfRecord record = new KpKpiIfRecord();
		record.write(kpKpiProcService.retrieveForExport(stdDt), stdDt, out);
		result.success(record.getTotalCnt());
		LOGGER.info(result.toString());
		return result;
	}

	/** 받은 연계파일을 등록한다. 한 건이 잘못돼도 나머지는 계속 등록한다. */
	public BatchResult importFile(InputStream in) throws Exception {
		BatchResult result = new BatchResult("KpKpi.importFile");
		for (KpKpiVO vo : new KpKpiIfRecord().read(in)) {
			try {
				vo.setRegId(BATCH_USER_ID);
				vo.setUpdId(BATCH_USER_ID);
				kpKpiService.registKpKpi(vo);
				result.success();
			} catch (BizRuleException e) {
				result.fail(vo.getKpiNo(), e.getMessage());
			} catch (DataAccessException e) {
				LOGGER.error("[핵심지표] 등록 실패 {}", vo.getKpiNo(), e);
				result.fail(vo.getKpiNo(), "DB 오류");
			}
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 월마감. 기준일이 속한 달의 전월을 마감한다. */
	public BatchResult closePreviousMonth(String stdDt) throws Exception {
		BatchResult result = new BatchResult("KpKpi.closePreviousMonth");
		String closeYm = DtUtil.addYm(stdDt.substring(0, 6), -1);
		try {
			result.success(kpKpiProcService.closeMonth(closeYm, batchUser()));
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
