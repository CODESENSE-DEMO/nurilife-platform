package kr.co.nurilife.fis.ap.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;
import kr.co.nurilife.common.vo.LoginVO;

/**
 * @Class Name : ApPayReqProcService.java
 * @Description : 지급요청 처리 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.19     김성훈         최초생성
 *
 * @author 누리생명 회계·결산시스템 개발팀 (김성훈)
 * @since 2012.04.19
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface ApPayReqProcService {

	/**
	 * 승인요청 처리한다. (작성/반려 → 승인요청)
	 * @param payReqNo - 대상 번호
	 * @param user - 처리자
	 * @param reasonCn - 사유
	 */
	void requestAprv(String payReqNo, LoginVO user, String reasonCn) throws Exception;

	/**
	 * 승인 처리한다. (승인요청 → 승인)
	 * @param payReqNo - 대상 번호
	 * @param user - 처리자
	 * @param reasonCn - 사유
	 */
	void approve(String payReqNo, LoginVO user, String reasonCn) throws Exception;

	/**
	 * 반려 처리한다. (승인요청 → 반려)
	 * @param payReqNo - 대상 번호
	 * @param user - 처리자
	 * @param reasonCn - 사유 (필수)
	 */
	void reject(String payReqNo, LoginVO user, String reasonCn) throws Exception;

	/**
	 * 전기 처리한다. (승인 → 전기완료)
	 * @param payReqNo - 대상 번호
	 * @param user - 처리자
	 * @param reasonCn - 사유
	 */
	void post(String payReqNo, LoginVO user, String reasonCn) throws Exception;

	/**
	 * 취소 처리한다. (작성/승인요청/반려 → 취소)
	 * @param payReqNo - 대상 번호
	 * @param user - 처리자
	 * @param reasonCn - 사유 (필수)
	 */
	void cancel(String payReqNo, LoginVO user, String reasonCn) throws Exception;

	/** 처리 이력 (최근순) */
	List<?> retrieveHistory(String payReqNo) throws Exception;

	/** 상태별 건수/금액 */
	List<?> retrieveStatusSummary(CmmDefaultVO searchVO) throws Exception;

	/** 기한(30일)이 지났는데 끝나지 않은 건 */
	List<ApPayReqVO> retrieveOverdue(String stdDt) throws Exception;

	/** 연계파일로 내보낼 건 */
	List<ApPayReqVO> retrieveForExport(String stdDt) throws Exception;
}
