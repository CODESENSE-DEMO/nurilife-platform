package kr.co.nurilife.dws.gv.batch;

import java.io.InputStream;
import java.io.OutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.dws.gv.service.GvMetaColumnFlow;
import kr.co.nurilife.dws.gv.service.GvMetaColumnIfRecord;
import kr.co.nurilife.dws.gv.service.GvMetaColumnProcService;
import kr.co.nurilife.dws.gv.service.GvMetaColumnService;
import kr.co.nurilife.dws.gv.service.GvMetaColumnVO;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Component;

/**
 * @Class Name : GvMetaColumnBatchJob.java
 * @Description : 컬럼메타 배치 (기한점검/연계/집계)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.28     서준호         최초생성
 * @ 2020.12.10     서준호         CSR-2020-0288 성능 개선(인덱스 힌트 추가)
 * @ 2022.12.21     권혁진         CSR-2022-0305 정렬순서 변경
 *
 * @author 누리생명 정보계시스템 개발팀 (서준호)
 * @since 2017.01.28
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Component("gvMetaColumnBatchJob")
public class GvMetaColumnBatchJob {

	private static final Logger LOGGER = LoggerFactory.getLogger(GvMetaColumnBatchJob.class);

	private static final String BATCH_USER_ID = "BATCH";

	@Resource(name = "gvMetaColumnService")
	private GvMetaColumnService gvMetaColumnService;

	@Resource(name = "gvMetaColumnProcService")
	private GvMetaColumnProcService gvMetaColumnProcService;

	/** 기한이 지난 미처리 건을 찾아 로그로 남긴다. */
	public BatchResult checkOverdue(String stdDt) throws Exception {
		BatchResult result = new BatchResult("GvMetaColumn.checkOverdue");
		for (GvMetaColumnVO vo : gvMetaColumnProcService.retrieveOverdue(stdDt)) {
			LOGGER.warn("[컬럼메타] 기한경과 {} 상태={} 기준일={}", vo.getMetaNo(), GvMetaColumnFlow.RULE.stateName(vo.getStatCd()), vo.getRegistDt());
			result.success();
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 기준일 자료를 연계파일로 내보낸다. */
	public BatchResult exportFile(String stdDt, OutputStream out) throws Exception {
		BatchResult result = new BatchResult("GvMetaColumn.exportFile");
		GvMetaColumnIfRecord record = new GvMetaColumnIfRecord();
		record.write(gvMetaColumnProcService.retrieveForExport(stdDt), stdDt, out);
		result.success(record.getTotalCnt());
		LOGGER.info(result.toString());
		return result;
	}

	/** 받은 연계파일을 등록한다. 한 건이 잘못돼도 나머지는 계속 등록한다. */
	public BatchResult importFile(InputStream in) throws Exception {
		BatchResult result = new BatchResult("GvMetaColumn.importFile");
		for (GvMetaColumnVO vo : new GvMetaColumnIfRecord().read(in)) {
			try {
				vo.setRegId(BATCH_USER_ID);
				vo.setUpdId(BATCH_USER_ID);
				gvMetaColumnService.registGvMetaColumn(vo);
				result.success();
			} catch (BizRuleException e) {
				result.fail(vo.getMetaNo(), e.getMessage());
			} catch (DataAccessException e) {
				LOGGER.error("[컬럼메타] 등록 실패 {}", vo.getMetaNo(), e);
				result.fail(vo.getMetaNo(), "DB 오류");
			}
		}
		LOGGER.info(result.toString());
		return result;
	}
}
