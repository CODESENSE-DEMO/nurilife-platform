package kr.co.nurilife.cpt.mb.batch;

import java.io.InputStream;
import java.io.OutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.mb.service.MbMemberFlow;
import kr.co.nurilife.cpt.mb.service.MbMemberIfRecord;
import kr.co.nurilife.cpt.mb.service.MbMemberProcService;
import kr.co.nurilife.cpt.mb.service.MbMemberService;
import kr.co.nurilife.cpt.mb.service.MbMemberVO;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.util.DtUtil;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Component;

/**
 * @Class Name : MbMemberBatchJob.java
 * @Description : 포털회원 배치 (기한점검/연계/집계)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.05     오지은         최초생성
 * @ 2021.06.13     서준호         CSR-2021-0534 개인정보 마스킹 적용
 * @ 2021.06.14     권혁진         CSR-2021-0240 화면 항목 변경
 * @ 2022.04.05     권혁진         CSR-2022-0088 신규 상품 대응
 * @ 2024.07.15     오지은         CSR-2024-0833 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 고객포털 개발팀 (오지은)
 * @since 2018.03.05
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Component("mbMemberBatchJob")
public class MbMemberBatchJob {

	private static final Logger LOGGER = LoggerFactory.getLogger(MbMemberBatchJob.class);

	private static final String BATCH_USER_ID = "BATCH";

	@Resource(name = "mbMemberService")
	private MbMemberService mbMemberService;

	@Resource(name = "mbMemberProcService")
	private MbMemberProcService mbMemberProcService;

	/** 기한이 지난 미처리 건을 찾아 로그로 남긴다. */
	public BatchResult checkOverdue(String stdDt) throws Exception {
		BatchResult result = new BatchResult("MbMember.checkOverdue");
		for (MbMemberVO vo : mbMemberProcService.retrieveOverdue(stdDt)) {
			LOGGER.warn("[포털회원] 기한경과 {} 상태={} 기준일={}", vo.getMemberNo(), MbMemberFlow.RULE.stateName(vo.getStatCd()), vo.getBirthDt());
			result.success();
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 기준일 자료를 연계파일로 내보낸다. */
	public BatchResult exportFile(String stdDt, OutputStream out) throws Exception {
		BatchResult result = new BatchResult("MbMember.exportFile");
		MbMemberIfRecord record = new MbMemberIfRecord();
		record.write(mbMemberProcService.retrieveForExport(stdDt), stdDt, out);
		result.success(record.getTotalCnt());
		LOGGER.info(result.toString());
		return result;
	}

	/** 받은 연계파일을 등록한다. 한 건이 잘못돼도 나머지는 계속 등록한다. */
	public BatchResult importFile(InputStream in) throws Exception {
		BatchResult result = new BatchResult("MbMember.importFile");
		for (MbMemberVO vo : new MbMemberIfRecord().read(in)) {
			try {
				vo.setRegId(BATCH_USER_ID);
				vo.setUpdId(BATCH_USER_ID);
				mbMemberService.registMbMember(vo);
				result.success();
			} catch (BizRuleException e) {
				result.fail(vo.getMemberNo(), e.getMessage());
			} catch (DataAccessException e) {
				LOGGER.error("[포털회원] 등록 실패 {}", vo.getMemberNo(), e);
				result.fail(vo.getMemberNo(), "DB 오류");
			}
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 일집계. 전일 마감이 늦게 끝나는 경우를 위해 전일분도 다시 만든다. */
	public BatchResult summarize(String stdDt) throws Exception {
		BatchResult result = new BatchResult("MbMember.summarize");
		String jobRunNo = "S" + DtUtil.now();
		result.success(mbMemberProcService.summarizeDaily(DtUtil.addDays(stdDt, -1), jobRunNo));
		result.success(mbMemberProcService.summarizeDaily(stdDt, jobRunNo));
		LOGGER.info(result.toString());
		return result;
	}
}
