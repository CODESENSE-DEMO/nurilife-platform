package kr.co.nurilife.ccs.ws.batch;

import java.io.InputStream;
import java.io.OutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.ws.service.WsSkillGroupFlow;
import kr.co.nurilife.ccs.ws.service.WsSkillGroupIfRecord;
import kr.co.nurilife.ccs.ws.service.WsSkillGroupProcService;
import kr.co.nurilife.ccs.ws.service.WsSkillGroupService;
import kr.co.nurilife.ccs.ws.service.WsSkillGroupVO;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.DtUtil;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Component;

/**
 * @Class Name : WsSkillGroupBatchJob.java
 * @Description : 스킬그룹 배치 (기한점검/연계/집계)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.14     박지영         최초생성
 * @ 2019.03.14     김성훈         CSR-2019-0181 페이징 오류 수정
 * @ 2019.04.16     조은비         CSR-2019-0849 운영 오류 수정
 * @ 2022.02.24     최동욱         CSR-2022-0749 개인정보 마스킹 적용
 *
 * @author 누리생명 콜센터시스템 개발팀 (박지영)
 * @since 2013.09.14
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Component("wsSkillGroupBatchJob")
public class WsSkillGroupBatchJob {

	private static final Logger LOGGER = LoggerFactory.getLogger(WsSkillGroupBatchJob.class);

	private static final String BATCH_USER_ID = "BATCH";

	@Resource(name = "wsSkillGroupService")
	private WsSkillGroupService wsSkillGroupService;

	@Resource(name = "wsSkillGroupProcService")
	private WsSkillGroupProcService wsSkillGroupProcService;

	/** 기한이 지난 미처리 건을 찾아 로그로 남긴다. */
	public BatchResult checkOverdue(String stdDt) throws Exception {
		BatchResult result = new BatchResult("WsSkillGroup.checkOverdue");
		for (WsSkillGroupVO vo : wsSkillGroupProcService.retrieveOverdue(stdDt)) {
			LOGGER.warn("[스킬그룹] 기한경과 {} 상태={} 기준일={}", vo.getSkillNo(), WsSkillGroupFlow.RULE.stateName(vo.getStatCd()), vo.getApplyDt());
			result.success();
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 기준일 자료를 연계파일로 내보낸다. */
	public BatchResult exportFile(String stdDt, OutputStream out) throws Exception {
		BatchResult result = new BatchResult("WsSkillGroup.exportFile");
		WsSkillGroupIfRecord record = new WsSkillGroupIfRecord();
		record.write(wsSkillGroupProcService.retrieveForExport(stdDt), stdDt, out);
		result.success(record.getTotalCnt());
		LOGGER.info(result.toString());
		return result;
	}

	/** 받은 연계파일을 등록한다. 한 건이 잘못돼도 나머지는 계속 등록한다. */
	public BatchResult importFile(InputStream in) throws Exception {
		BatchResult result = new BatchResult("WsSkillGroup.importFile");
		for (WsSkillGroupVO vo : new WsSkillGroupIfRecord().read(in)) {
			try {
				vo.setRegId(BATCH_USER_ID);
				vo.setUpdId(BATCH_USER_ID);
				wsSkillGroupService.insertWsSkillGroup(vo);
				result.success();
			} catch (BizRuleException e) {
				result.fail(vo.getSkillNo(), e.getMessage());
			} catch (DataAccessException e) {
				LOGGER.error("[스킬그룹] 등록 실패 {}", vo.getSkillNo(), e);
				result.fail(vo.getSkillNo(), "DB 오류");
			}
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 일집계. 전일 마감이 늦게 끝나는 경우를 위해 전일분도 다시 만든다. */
	public BatchResult summarize(String stdDt) throws Exception {
		BatchResult result = new BatchResult("WsSkillGroup.summarize");
		String jobRunNo = "S" + DtUtil.now();
		result.success(wsSkillGroupProcService.summarizeDaily(DtUtil.addDays(stdDt, -1), jobRunNo));
		result.success(wsSkillGroupProcService.summarizeDaily(stdDt, jobRunNo));
		LOGGER.info(result.toString());
		return result;
	}
}
