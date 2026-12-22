package kr.co.nurilife.cpt.py.service;

import java.math.BigDecimal;
import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;
import kr.co.nurilife.common.vo.LoginVO;

/**
 * @Class Name : PyRefundProcService.java
 * @Description : 환급금지급 처리 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.02     강민호         최초생성
 * @ 2023.10.26     오지은         CSR-2023-0121 검색조건 기본값 변경
 *
 * @author 누리생명 고객포털 개발팀 (강민호)
 * @since 2018.03.02
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface PyRefundProcService {

	/**
	 * 본인확인 처리한다. (신청 → 본인확인)
	 * @param refundNo - 대상 번호
	 * @param user - 처리자
	 * @param reasonCn - 사유
	 */
	void verify(String refundNo, LoginVO user, String reasonCn) throws Exception;

	/**
	 * 접수 처리한다. (본인확인/보완요청 → 접수)
	 * @param refundNo - 대상 번호
	 * @param user - 처리자
	 * @param reasonCn - 사유
	 */
	void receive(String refundNo, LoginVO user, String reasonCn) throws Exception;

	/**
	 * 보완요청 처리한다. (접수 → 보완요청)
	 * @param refundNo - 대상 번호
	 * @param user - 처리자
	 * @param reasonCn - 사유 (필수)
	 */
	void supplement(String refundNo, LoginVO user, String reasonCn) throws Exception;

	/**
	 * 처리완료 처리한다. (접수 → 처리완료)
	 * @param refundNo - 대상 번호
	 * @param user - 처리자
	 * @param reasonCn - 사유
	 */
	void complete(String refundNo, LoginVO user, String reasonCn) throws Exception;

	/**
	 * 신청취소 처리한다. (신청/본인확인/접수/보완요청 → 신청취소)
	 * @param refundNo - 대상 번호
	 * @param user - 처리자
	 * @param reasonCn - 사유 (필수)
	 */
	void withdraw(String refundNo, LoginVO user, String reasonCn) throws Exception;

	/** 처리 이력 (최근순) */
	List<?> retrieveHistory(String refundNo) throws Exception;

	/**
	 * 원천시스템이 알려준 건수/금액과 우리 쪽 집계를 비교해 남긴다.
	 * @return 차이가 없으면 true
	 */
	boolean reconcile(String stdDt, String srcSysCd, int srcCnt, BigDecimal srcAmt, LoginVO user) throws Exception;

	/** 처리 오류를 남긴다. (배치/연계에서 호출) */
	void recordError(String refundNo, String errCd, String errCn, LoginVO user) throws Exception;

	/** 상태별 건수/금액 */
	List<?> retrieveStatusSummary(CmmDefaultVO searchVO) throws Exception;

	/** 기한(10일)이 지났는데 끝나지 않은 건 */
	List<PyRefundVO> retrieveOverdue(String stdDt) throws Exception;

	/** 연계파일로 내보낼 건 */
	List<PyRefundVO> retrieveForExport(String stdDt) throws Exception;
}
