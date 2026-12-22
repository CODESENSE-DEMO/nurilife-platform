package kr.co.nurilife.cpt.bd.batch;

import java.io.InputStream;
import java.io.OutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.bd.service.BdNoticeFlow;
import kr.co.nurilife.cpt.bd.service.BdNoticeIfRecord;
import kr.co.nurilife.cpt.bd.service.BdNoticeProcService;
import kr.co.nurilife.cpt.bd.service.BdNoticeService;
import kr.co.nurilife.cpt.bd.service.BdNoticeVO;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Component;

/**
 * @Class Name : BdNoticeBatchJob.java
 * @Description : 공지사항 배치 (기한점검/연계/집계)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.15     한승우         최초생성
 * @ 2020.07.23     윤태식         CSR-2020-0871 신규 상품 대응
 *
 * @author 누리생명 고객포털 개발팀 (한승우)
 * @since 2018.03.15
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Component("bdNoticeBatchJob")
public class BdNoticeBatchJob {

	private static final Logger LOGGER = LoggerFactory.getLogger(BdNoticeBatchJob.class);

	private static final String BATCH_USER_ID = "BATCH";

	@Resource(name = "bdNoticeService")
	private BdNoticeService bdNoticeService;

	@Resource(name = "bdNoticeProcService")
	private BdNoticeProcService bdNoticeProcService;

	/** 기한이 지난 미처리 건을 찾아 로그로 남긴다. */
	public BatchResult checkOverdue(String stdDt) throws Exception {
		BatchResult result = new BatchResult("BdNotice.checkOverdue");
		for (BdNoticeVO vo : bdNoticeProcService.retrieveOverdue(stdDt)) {
			LOGGER.warn("[공지사항] 기한경과 {} 상태={} 기준일={}", vo.getNoticeNo(), BdNoticeFlow.RULE.stateName(vo.getStatCd()), vo.getStartDt());
			result.success();
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 기준일 자료를 연계파일로 내보낸다. */
	public BatchResult exportFile(String stdDt, OutputStream out) throws Exception {
		BatchResult result = new BatchResult("BdNotice.exportFile");
		BdNoticeIfRecord record = new BdNoticeIfRecord();
		record.write(bdNoticeProcService.retrieveForExport(stdDt), stdDt, out);
		result.success(record.getTotalCnt());
		LOGGER.info(result.toString());
		return result;
	}

	/** 받은 연계파일을 등록한다. 한 건이 잘못돼도 나머지는 계속 등록한다. */
	public BatchResult importFile(InputStream in) throws Exception {
		BatchResult result = new BatchResult("BdNotice.importFile");
		for (BdNoticeVO vo : new BdNoticeIfRecord().read(in)) {
			try {
				vo.setRegId(BATCH_USER_ID);
				vo.setUpdId(BATCH_USER_ID);
				bdNoticeService.registBdNotice(vo);
				result.success();
			} catch (BizRuleException e) {
				result.fail(vo.getNoticeNo(), e.getMessage());
			} catch (DataAccessException e) {
				LOGGER.error("[공지사항] 등록 실패 {}", vo.getNoticeNo(), e);
				result.fail(vo.getNoticeNo(), "DB 오류");
			}
		}
		LOGGER.info(result.toString());
		return result;
	}
}
