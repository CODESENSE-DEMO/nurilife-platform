package kr.co.nurilife.sfa.ed.batch;

import java.io.InputStream;
import java.io.OutputStream;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.ed.service.EdCourseFlow;
import kr.co.nurilife.sfa.ed.service.EdCourseIfRecord;
import kr.co.nurilife.sfa.ed.service.EdCourseProcService;
import kr.co.nurilife.sfa.ed.service.EdCourseService;
import kr.co.nurilife.sfa.ed.service.EdCourseTrgtVO;
import kr.co.nurilife.sfa.ed.service.EdCourseVO;
import kr.co.nurilife.common.batch.BatchResult;
import kr.co.nurilife.common.flow.BizRuleException;
import kr.co.nurilife.common.vo.LoginVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Component;

/**
 * @Class Name : EdCourseBatchJob.java
 * @Description : 교육과정 배치 (기한점검/연계/집계)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.03     김성훈         최초생성
 * @ 2016.11.14     조은비         CSR-2016-0216 조회조건 추가
 * @ 2017.12.13     장혜린         CSR-2017-0886 페이징 오류 수정
 * @ 2018.02.06     신미경         CSR-2018-0858 컬럼 추가에 따른 수정
 *
 * @author 누리생명 영업지원시스템 개발팀 (김성훈)
 * @since 2015.07.03
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Component("edCourseBatchJob")
public class EdCourseBatchJob {

	private static final Logger LOGGER = LoggerFactory.getLogger(EdCourseBatchJob.class);

	private static final String BATCH_USER_ID = "BATCH";

	/** 대상 테이블에는 요약만 남기고 상세는 로그/오류 테이블에서 본다 */
	private static final String ERROR_REASON = "업무규칙 위반";

	@Resource(name = "edCourseService")
	private EdCourseService edCourseService;

	@Resource(name = "edCourseProcService")
	private EdCourseProcService edCourseProcService;

	/** 기한이 지난 미처리 건을 찾아 로그로 남긴다. */
	public BatchResult checkOverdue(String stdDt) throws Exception {
		BatchResult result = new BatchResult("EdCourse.checkOverdue");
		for (EdCourseVO vo : edCourseProcService.retrieveOverdue(stdDt)) {
			LOGGER.warn("[교육과정] 기한경과 {} 상태={} 기준일={}", vo.getCourseNo(), EdCourseFlow.RULE.stateName(vo.getStatCd()), vo.getStartDt());
			result.success();
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 기준일 자료를 연계파일로 내보낸다. */
	public BatchResult exportFile(String stdDt, OutputStream out) throws Exception {
		BatchResult result = new BatchResult("EdCourse.exportFile");
		EdCourseIfRecord record = new EdCourseIfRecord();
		record.write(edCourseProcService.retrieveForExport(stdDt), stdDt, out);
		result.success(record.getTotalCnt());
		LOGGER.info(result.toString());
		return result;
	}

	/** 받은 연계파일을 등록한다. 한 건이 잘못돼도 나머지는 계속 등록한다. */
	public BatchResult importFile(InputStream in) throws Exception {
		BatchResult result = new BatchResult("EdCourse.importFile");
		for (EdCourseVO vo : new EdCourseIfRecord().read(in)) {
			try {
				vo.setRegId(BATCH_USER_ID);
				vo.setUpdId(BATCH_USER_ID);
				edCourseService.registEdCourse(vo);
				result.success();
			} catch (BizRuleException e) {
				result.fail(vo.getCourseNo(), e.getMessage());
			} catch (DataAccessException e) {
				LOGGER.error("[교육과정] 등록 실패 {}", vo.getCourseNo(), e);
				result.fail(vo.getCourseNo(), "DB 오류");
			}
		}
		LOGGER.info(result.toString());
		return result;
	}

	/** 대상을 뽑아 한 건씩 배정 처리한다. 건마다 트랜잭션이 따로라 실패한 건만 남는다. */
	public BatchResult processTarget(String stdDt) throws Exception {
		BatchResult result = new BatchResult("EdCourse.processTarget");
		edCourseProcService.extractTarget(stdDt, batchUser());
		for (EdCourseTrgtVO target : edCourseProcService.retrieveOpenTarget(stdDt)) {
			try {
				edCourseProcService.assign(target.getTrgtNo(), batchUser(), "일괄처리 " + stdDt);
				edCourseProcService.recordTarget(target, "01", null);
				result.success();
			} catch (BizRuleException e) {
				edCourseProcService.recordTarget(target, "02", ERROR_REASON);
				result.fail(target.getTrgtNo(), e.getMessage());
			}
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
