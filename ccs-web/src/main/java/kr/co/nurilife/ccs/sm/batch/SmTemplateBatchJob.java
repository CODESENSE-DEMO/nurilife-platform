package kr.co.nurilife.ccs.sm.batch;

import java.io.InputStream;
import java.io.OutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.sm.service.SmTemplateFlow;
import kr.co.nurilife.ccs.sm.service.SmTemplateIfRecord;
import kr.co.nurilife.ccs.sm.service.SmTemplateProcService;
import kr.co.nurilife.ccs.sm.service.SmTemplateService;
import kr.co.nurilife.ccs.sm.service.SmTemplateVO;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Component;

/**
 * @Class Name : SmTemplateBatchJob.java
 * @Description : 메시지템플릿 배치 (기한점검/연계/집계)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.24     박지영         최초생성
 * @ 2020.12.04     조은비         CSR-2020-0563 정렬순서 변경
 * @ 2022.07.02     정수진         CSR-2022-0601 컬럼 추가에 따른 수정
 * @ 2023.05.01     조은비         CSR-2023-0156 금감원 지적사항 반영
 *
 * @author 누리생명 콜센터시스템 개발팀 (박지영)
 * @since 2013.09.24
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Component("smTemplateBatchJob")
public class SmTemplateBatchJob {

	private static final Logger LOGGER = LoggerFactory.getLogger(SmTemplateBatchJob.class);

	private static final String BATCH_USER_ID = "BATCH";

	@Resource(name = "smTemplateService")
	private SmTemplateService smTemplateService;

	@Resource(name = "smTemplateProcService")
	private SmTemplateProcService smTemplateProcService;

	/** 기한이 지난 미처리 건을 찾아 로그로 남긴다. */
	public BatchResult checkOverdue(String stdDt) throws Exception {
		BatchResult result = new BatchResult("SmTemplate.checkOverdue");
		for (SmTemplateVO vo : smTemplateProcService.retrieveOverdue(stdDt)) {
			LOGGER.warn("[메시지템플릿] 기한경과 {} 상태={} 기준일={}", vo.getTemplateNo(), SmTemplateFlow.RULE.stateName(vo.getStatCd()), vo.getApplyDt());
			result.success();
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 기준일 자료를 연계파일로 내보낸다. */
	public BatchResult exportFile(String stdDt, OutputStream out) throws Exception {
		BatchResult result = new BatchResult("SmTemplate.exportFile");
		SmTemplateIfRecord record = new SmTemplateIfRecord();
		record.write(smTemplateProcService.retrieveForExport(stdDt), stdDt, out);
		result.success(record.getTotalCnt());
		LOGGER.info(result.toString());
		return result;
	}

	/** 받은 연계파일을 등록한다. 한 건이 잘못돼도 나머지는 계속 등록한다. */
	public BatchResult importFile(InputStream in) throws Exception {
		BatchResult result = new BatchResult("SmTemplate.importFile");
		for (SmTemplateVO vo : new SmTemplateIfRecord().read(in)) {
			try {
				vo.setRegId(BATCH_USER_ID);
				vo.setUpdId(BATCH_USER_ID);
				smTemplateService.insertSmTemplate(vo);
				result.success();
			} catch (BizRuleException e) {
				result.fail(vo.getTemplateNo(), e.getMessage());
			} catch (DataAccessException e) {
				LOGGER.error("[메시지템플릿] 등록 실패 {}", vo.getTemplateNo(), e);
				result.fail(vo.getTemplateNo(), "DB 오류");
			}
		}
		LOGGER.info(result.toString());
		return result;
	}
}
