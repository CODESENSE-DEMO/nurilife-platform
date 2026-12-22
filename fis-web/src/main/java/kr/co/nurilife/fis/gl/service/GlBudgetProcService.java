package kr.co.nurilife.fis.gl.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;
import kr.co.nurilife.common.vo.LoginVO;

/**
 * @Class Name : GlBudgetProcService.java
 * @Description : 예산 처리 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.01     윤태식         최초생성
 *
 * @author 누리생명 회계·결산시스템 개발팀 (윤태식)
 * @since 2012.04.01
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface GlBudgetProcService {

	/**
	 * 승인요청 처리한다. (작성/반려 → 승인요청)
	 * @param budgetNo - 대상 번호
	 * @param user - 처리자
	 * @param reasonCn - 사유
	 */
	void requestAprv(String budgetNo, LoginVO user, String reasonCn) throws Exception;

	/**
	 * 승인 처리한다. (승인요청 → 승인)
	 * @param budgetNo - 대상 번호
	 * @param user - 처리자
	 * @param reasonCn - 사유
	 */
	void approve(String budgetNo, LoginVO user, String reasonCn) throws Exception;

	/**
	 * 반려 처리한다. (승인요청 → 반려)
	 * @param budgetNo - 대상 번호
	 * @param user - 처리자
	 * @param reasonCn - 사유 (필수)
	 */
	void reject(String budgetNo, LoginVO user, String reasonCn) throws Exception;

	/**
	 * 전기 처리한다. (승인 → 전기완료)
	 * @param budgetNo - 대상 번호
	 * @param user - 처리자
	 * @param reasonCn - 사유
	 */
	void post(String budgetNo, LoginVO user, String reasonCn) throws Exception;

	/**
	 * 취소 처리한다. (작성/승인요청/반려 → 취소)
	 * @param budgetNo - 대상 번호
	 * @param user - 처리자
	 * @param reasonCn - 사유 (필수)
	 */
	void cancel(String budgetNo, LoginVO user, String reasonCn) throws Exception;

	/** 처리 이력 (최근순) */
	List<?> retrieveHistory(String budgetNo) throws Exception;

	/** 월마감. 전월 기말을 기초로 이월하고 확정한다. 이미 마감된 월은 다시 마감할 수 없다. */
	int closeMonth(String closeYm, LoginVO user) throws Exception;

	/** 월마감을 푼다. 다음 월이 마감되어 있으면 풀 수 없다. */
	void reopenMonth(String closeYm, LoginVO user) throws Exception;

	/** 최초예산액을(를) 정정하고 정정 내역을 남긴다. */
	void correct(String budgetNo, String aftValue, String reasonCn, LoginVO user) throws Exception;

	/** 상태별 건수/금액 */
	List<?> retrieveStatusSummary(CmmDefaultVO searchVO) throws Exception;

	/** 기한(30일)이 지났는데 끝나지 않은 건 */
	List<GlBudgetVO> retrieveOverdue(String stdDt) throws Exception;

	/** 연계파일로 내보낼 건 */
	List<GlBudgetVO> retrieveForExport(String stdDt) throws Exception;
}
