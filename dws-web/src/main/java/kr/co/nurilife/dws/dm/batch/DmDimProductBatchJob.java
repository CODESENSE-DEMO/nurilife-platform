package kr.co.nurilife.dws.dm.batch;

import java.io.InputStream;
import java.io.OutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.dws.dm.service.DmDimProductFlow;
import kr.co.nurilife.dws.dm.service.DmDimProductIfRecord;
import kr.co.nurilife.dws.dm.service.DmDimProductProcService;
import kr.co.nurilife.dws.dm.service.DmDimProductService;
import kr.co.nurilife.dws.dm.service.DmDimProductVO;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.DtUtil;
import kr.co.nurilife.common.vo.LoginVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Component;

/**
 * @Class Name : DmDimProductBatchJob.java
 * @Description : 상품차원 배치 (기한점검/연계/집계)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.28     정수진         최초생성
 * @ 2019.09.22     윤태식         CSR-2019-0459 불필요 로그 정리
 * @ 2022.09.24     신미경         CSR-2022-0866 신규 상품 대응
 * @ 2023.08.12     최동욱         CSR-2023-0897 권한 체크 추가
 *
 * @author 누리생명 정보계시스템 개발팀 (정수진)
 * @since 2017.01.28
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Component("dmDimProductBatchJob")
public class DmDimProductBatchJob {

	private static final Logger LOGGER = LoggerFactory.getLogger(DmDimProductBatchJob.class);

	private static final String BATCH_USER_ID = "BATCH";

	@Resource(name = "dmDimProductService")
	private DmDimProductService dmDimProductService;

	@Resource(name = "dmDimProductProcService")
	private DmDimProductProcService dmDimProductProcService;

	/** 기한이 지난 미처리 건을 찾아 로그로 남긴다. */
	public BatchResult checkOverdue(String stdDt) throws Exception {
		BatchResult result = new BatchResult("DmDimProduct.checkOverdue");
		for (DmDimProductVO vo : dmDimProductProcService.retrieveOverdue(stdDt)) {
			LOGGER.warn("[상품차원] 기한경과 {} 상태={} 기준일={}", vo.getProdKey(), DmDimProductFlow.RULE.stateName(vo.getStatCd()), vo.getSaleStartDt());
			result.success();
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 기준일 자료를 연계파일로 내보낸다. */
	public BatchResult exportFile(String stdDt, OutputStream out) throws Exception {
		BatchResult result = new BatchResult("DmDimProduct.exportFile");
		DmDimProductIfRecord record = new DmDimProductIfRecord();
		record.write(dmDimProductProcService.retrieveForExport(stdDt), stdDt, out);
		result.success(record.getTotalCnt());
		LOGGER.info(result.toString());
		return result;
	}

	/** 받은 연계파일을 등록한다. 한 건이 잘못돼도 나머지는 계속 등록한다. */
	public BatchResult importFile(InputStream in) throws Exception {
		BatchResult result = new BatchResult("DmDimProduct.importFile");
		for (DmDimProductVO vo : new DmDimProductIfRecord().read(in)) {
			try {
				vo.setRegId(BATCH_USER_ID);
				vo.setUpdId(BATCH_USER_ID);
				dmDimProductService.registDmDimProduct(vo);
				result.success();
			} catch (BizRuleException e) {
				result.fail(vo.getProdKey(), e.getMessage());
			} catch (DataAccessException e) {
				LOGGER.error("[상품차원] 등록 실패 {}", vo.getProdKey(), e);
				result.fail(vo.getProdKey(), "DB 오류");
			}
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 일집계. 전일 마감이 늦게 끝나는 경우를 위해 전일분도 다시 만든다. */
	public BatchResult summarize(String stdDt) throws Exception {
		BatchResult result = new BatchResult("DmDimProduct.summarize");
		String jobRunNo = "S" + DtUtil.now();
		result.success(dmDimProductProcService.summarizeDaily(DtUtil.addDays(stdDt, -1), jobRunNo));
		result.success(dmDimProductProcService.summarizeDaily(stdDt, jobRunNo));
		LOGGER.info(result.toString());
		return result;
	}

	/** 원천 파일의 건수/금액과 대사한다. */
	public BatchResult reconcileFile(String stdDt, String srcSysCd, InputStream in) throws Exception {
		BatchResult result = new BatchResult("DmDimProduct.reconcileFile");
		DmDimProductIfRecord record = new DmDimProductIfRecord();
		record.read(in);
		if (dmDimProductProcService.reconcile(stdDt, srcSysCd, record.getTotalCnt(), record.getTotalAmt(), batchUser())) {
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
