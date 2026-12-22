package kr.co.nurilife.dws.dm.batch;

import java.io.InputStream;
import java.io.OutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.dws.dm.service.DmDimOrgFlow;
import kr.co.nurilife.dws.dm.service.DmDimOrgIfRecord;
import kr.co.nurilife.dws.dm.service.DmDimOrgProcService;
import kr.co.nurilife.dws.dm.service.DmDimOrgService;
import kr.co.nurilife.dws.dm.service.DmDimOrgVO;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.vo.LoginVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Component;

/**
 * @Class Name : DmDimOrgBatchJob.java
 * @Description : 조직차원 배치 (기한점검/연계/집계)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.05     박지영         최초생성
 * @ 2018.02.06     이정민         CSR-2018-0752 금감원 지적사항 반영
 * @ 2020.08.15     권혁진         CSR-2020-0667 운영 오류 수정
 * @ 2023.05.18     박지영         CSR-2023-0863 금감원 지적사항 반영
 * @ 2024.08.17     서준호         CSR-2024-0313 화면 항목 변경
 *
 * @author 누리생명 정보계시스템 개발팀 (박지영)
 * @since 2017.01.05
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Component("dmDimOrgBatchJob")
public class DmDimOrgBatchJob {

	private static final Logger LOGGER = LoggerFactory.getLogger(DmDimOrgBatchJob.class);

	private static final String BATCH_USER_ID = "BATCH";

	@Resource(name = "dmDimOrgService")
	private DmDimOrgService dmDimOrgService;

	@Resource(name = "dmDimOrgProcService")
	private DmDimOrgProcService dmDimOrgProcService;

	/** 기한이 지난 미처리 건을 찾아 로그로 남긴다. */
	public BatchResult checkOverdue(String stdDt) throws Exception {
		BatchResult result = new BatchResult("DmDimOrg.checkOverdue");
		for (DmDimOrgVO vo : dmDimOrgProcService.retrieveOverdue(stdDt)) {
			LOGGER.warn("[조직차원] 기한경과 {} 상태={} 기준일={}", vo.getOrgKey(), DmDimOrgFlow.RULE.stateName(vo.getStatCd()), vo.getValidStartDt());
			result.success();
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 기준일 자료를 연계파일로 내보낸다. */
	public BatchResult exportFile(String stdDt, OutputStream out) throws Exception {
		BatchResult result = new BatchResult("DmDimOrg.exportFile");
		DmDimOrgIfRecord record = new DmDimOrgIfRecord();
		record.write(dmDimOrgProcService.retrieveForExport(stdDt), stdDt, out);
		result.success(record.getTotalCnt());
		LOGGER.info(result.toString());
		return result;
	}

	/** 받은 연계파일을 등록한다. 한 건이 잘못돼도 나머지는 계속 등록한다. */
	public BatchResult importFile(InputStream in) throws Exception {
		BatchResult result = new BatchResult("DmDimOrg.importFile");
		for (DmDimOrgVO vo : new DmDimOrgIfRecord().read(in)) {
			try {
				vo.setRegId(BATCH_USER_ID);
				vo.setUpdId(BATCH_USER_ID);
				dmDimOrgService.registDmDimOrg(vo);
				result.success();
			} catch (BizRuleException e) {
				result.fail(vo.getOrgKey(), e.getMessage());
			} catch (DataAccessException e) {
				LOGGER.error("[조직차원] 등록 실패 {}", vo.getOrgKey(), e);
				result.fail(vo.getOrgKey(), "DB 오류");
			}
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 월마감. 기준일이 속한 달의 전월을 마감한다. */
	public BatchResult closePreviousMonth(String stdDt) throws Exception {
		BatchResult result = new BatchResult("DmDimOrg.closePreviousMonth");
		String closeYm = DtUtil.addYm(stdDt.substring(0, 6), -1);
		try {
			result.success(dmDimOrgProcService.closeMonth(closeYm, batchUser()));
		} catch (BizRuleException e) {
			result.fail(closeYm, e.getMessage());
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 원천 파일의 건수/금액과 대사한다. */
	public BatchResult reconcileFile(String stdDt, String srcSysCd, InputStream in) throws Exception {
		BatchResult result = new BatchResult("DmDimOrg.reconcileFile");
		DmDimOrgIfRecord record = new DmDimOrgIfRecord();
		record.read(in);
		if (dmDimOrgProcService.reconcile(stdDt, srcSysCd, record.getTotalCnt(), record.getTotalAmt(), batchUser())) {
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
