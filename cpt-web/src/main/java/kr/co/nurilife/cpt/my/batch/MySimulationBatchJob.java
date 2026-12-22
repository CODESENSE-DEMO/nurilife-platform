package kr.co.nurilife.cpt.my.batch;

import java.io.InputStream;
import java.io.OutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.my.service.MySimulationFlow;
import kr.co.nurilife.cpt.my.service.MySimulationIfRecord;
import kr.co.nurilife.cpt.my.service.MySimulationProcService;
import kr.co.nurilife.cpt.my.service.MySimulationService;
import kr.co.nurilife.cpt.my.service.MySimulationVO;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.DtUtil;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Component;

/**
 * @Class Name : MySimulationBatchJob.java
 * @Description : 해약환급금조회 배치 (기한점검/연계/집계)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.01     박지영         최초생성
 * @ 2020.02.20     박지영         CSR-2020-0457 조회조건 추가
 * @ 2022.08.19     신미경         CSR-2022-0714 차세대 전환 대응
 *
 * @author 누리생명 고객포털 개발팀 (박지영)
 * @since 2018.03.01
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Component("mySimulationBatchJob")
public class MySimulationBatchJob {

	private static final Logger LOGGER = LoggerFactory.getLogger(MySimulationBatchJob.class);

	private static final String BATCH_USER_ID = "BATCH";

	@Resource(name = "mySimulationService")
	private MySimulationService mySimulationService;

	@Resource(name = "mySimulationProcService")
	private MySimulationProcService mySimulationProcService;

	/** 기한이 지난 미처리 건을 찾아 로그로 남긴다. */
	public BatchResult checkOverdue(String stdDt) throws Exception {
		BatchResult result = new BatchResult("MySimulation.checkOverdue");
		for (MySimulationVO vo : mySimulationProcService.retrieveOverdue(stdDt)) {
			LOGGER.warn("[해약환급금조회] 기한경과 {} 상태={} 기준일={}", vo.getSimulNo(), MySimulationFlow.RULE.stateName(vo.getStatCd()), vo.getBaseDt());
			result.success();
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 기준일 자료를 연계파일로 내보낸다. */
	public BatchResult exportFile(String stdDt, OutputStream out) throws Exception {
		BatchResult result = new BatchResult("MySimulation.exportFile");
		MySimulationIfRecord record = new MySimulationIfRecord();
		record.write(mySimulationProcService.retrieveForExport(stdDt), stdDt, out);
		result.success(record.getTotalCnt());
		LOGGER.info(result.toString());
		return result;
	}

	/** 받은 연계파일을 등록한다. 한 건이 잘못돼도 나머지는 계속 등록한다. */
	public BatchResult importFile(InputStream in) throws Exception {
		BatchResult result = new BatchResult("MySimulation.importFile");
		for (MySimulationVO vo : new MySimulationIfRecord().read(in)) {
			try {
				vo.setRegId(BATCH_USER_ID);
				vo.setUpdId(BATCH_USER_ID);
				mySimulationService.registMySimulation(vo);
				result.success();
			} catch (BizRuleException e) {
				result.fail(vo.getSimulNo(), e.getMessage());
			} catch (DataAccessException e) {
				LOGGER.error("[해약환급금조회] 등록 실패 {}", vo.getSimulNo(), e);
				result.fail(vo.getSimulNo(), "DB 오류");
			}
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 일집계. 전일 마감이 늦게 끝나는 경우를 위해 전일분도 다시 만든다. */
	public BatchResult summarize(String stdDt) throws Exception {
		BatchResult result = new BatchResult("MySimulation.summarize");
		String jobRunNo = "S" + DtUtil.now();
		result.success(mySimulationProcService.summarizeDaily(DtUtil.addDays(stdDt, -1), jobRunNo));
		result.success(mySimulationProcService.summarizeDaily(stdDt, jobRunNo));
		LOGGER.info(result.toString());
		return result;
	}
}
