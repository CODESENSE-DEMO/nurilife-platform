package kr.co.nurilife.ccs.vc.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;
import kr.co.nurilife.common.vo.LoginVO;

/**
 * @Class Name : VcVocOpinionProcService.java
 * @Description : 고객의소리 처리 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.12     이정민         최초생성
 *
 * @author 누리생명 콜센터시스템 개발팀 (이정민)
 * @since 2013.09.12
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface VcVocOpinionProcService {

	/**
	 * 상담원배정 처리한다. (접수/이관 → 배정)
	 * @param vocNo - 대상 번호
	 * @param user - 처리자
	 * @param reasonCn - 사유
	 */
	void allocate(String vocNo, LoginVO user, String reasonCn) throws Exception;

	/**
	 * 처리시작 처리한다. (배정 → 처리중)
	 * @param vocNo - 대상 번호
	 * @param user - 처리자
	 * @param reasonCn - 사유
	 */
	void begin(String vocNo, LoginVO user, String reasonCn) throws Exception;

	/**
	 * 이관 처리한다. (배정/처리중 → 이관)
	 * @param vocNo - 대상 번호
	 * @param user - 처리자
	 * @param reasonCn - 사유 (필수)
	 */
	void transfer(String vocNo, LoginVO user, String reasonCn) throws Exception;

	/**
	 * 처리완료 처리한다. (처리중 → 처리완료)
	 * @param vocNo - 대상 번호
	 * @param user - 처리자
	 * @param reasonCn - 사유
	 */
	void finish(String vocNo, LoginVO user, String reasonCn) throws Exception;

	/**
	 * 종결 처리한다. (처리완료 → 종결)
	 * @param vocNo - 대상 번호
	 * @param user - 처리자
	 * @param reasonCn - 사유
	 */
	void terminate(String vocNo, LoginVO user, String reasonCn) throws Exception;

	/** 처리 이력 (최근순) */
	List<?> retrieveHistory(String vocNo) throws Exception;

	/** 일집계를 다시 만든다. 같은 일자로 여러 번 돌려도 결과가 같다. @return 집계 행수 */
	int summarizeDaily(String stdDt, String jobRunNo) throws Exception;

	/** 상태별 건수/금액 */
	List<?> retrieveStatusSummary(CmmDefaultVO searchVO) throws Exception;

	/** 기한(7일)이 지났는데 끝나지 않은 건 */
	List<VcVocOpinionVO> retrieveOverdue(String stdDt) throws Exception;

	/** 연계파일로 내보낼 건 */
	List<VcVocOpinionVO> retrieveForExport(String stdDt) throws Exception;
}
