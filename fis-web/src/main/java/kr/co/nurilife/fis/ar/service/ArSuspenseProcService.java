package kr.co.nurilife.fis.ar.service;

import java.math.BigDecimal;
import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;
import kr.co.nurilife.common.vo.LoginVO;

/**
 * @Class Name : ArSuspenseProcService.java
 * @Description : 가수금 처리 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.24     신미경         최초생성
 * @ 2015.05.25     한승우         CSR-2015-0516 권한 체크 추가
 * @ 2018.08.01     윤태식         CSR-2018-0623 검색조건 기본값 변경
 * @ 2022.01.13     임재현         CSR-2022-0581 상품 개정 반영
 *
 * @author 누리생명 회계·결산시스템 개발팀 (신미경)
 * @since 2012.04.24
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface ArSuspenseProcService {

	/**
	 * 승인요청 처리한다. (작성/반려 → 승인요청)
	 * @param suspNo - 대상 번호
	 * @param user - 처리자
	 * @param reasonCn - 사유
	 */
	void requestAprv(String suspNo, LoginVO user, String reasonCn) throws Exception;

	/**
	 * 승인 처리한다. (승인요청 → 승인)
	 * @param suspNo - 대상 번호
	 * @param user - 처리자
	 * @param reasonCn - 사유
	 */
	void approve(String suspNo, LoginVO user, String reasonCn) throws Exception;

	/**
	 * 반려 처리한다. (승인요청 → 반려)
	 * @param suspNo - 대상 번호
	 * @param user - 처리자
	 * @param reasonCn - 사유 (필수)
	 */
	void reject(String suspNo, LoginVO user, String reasonCn) throws Exception;

	/**
	 * 전기 처리한다. (승인 → 전기완료)
	 * @param suspNo - 대상 번호
	 * @param user - 처리자
	 * @param reasonCn - 사유
	 */
	void post(String suspNo, LoginVO user, String reasonCn) throws Exception;

	/**
	 * 취소 처리한다. (작성/승인요청/반려 → 취소)
	 * @param suspNo - 대상 번호
	 * @param user - 처리자
	 * @param reasonCn - 사유 (필수)
	 */
	void cancel(String suspNo, LoginVO user, String reasonCn) throws Exception;

	/** 처리 이력 (최근순) */
	List<?> retrieveHistory(String suspNo) throws Exception;

	/**
	 * 원천시스템이 알려준 건수/금액과 우리 쪽 집계를 비교해 남긴다.
	 * @return 차이가 없으면 true
	 */
	boolean reconcile(String stdDt, String srcSysCd, int srcCnt, BigDecimal srcAmt, LoginVO user) throws Exception;

	/** 처리대상을 뽑는다. 같은 일자에 이미 처리한 건은 다시 뽑지 않는다. */
	int extractTarget(String extrDt, LoginVO user) throws Exception;

	/** 아직 처리하지 않은 대상 */
	List<ArSuspenseTrgtVO> retrieveOpenTarget(String extrDt) throws Exception;

	/** 대상 처리결과 기록 (01 성공, 02 실패) */
	void recordTarget(ArSuspenseTrgtVO target, String procResultCd, String reasonCn) throws Exception;

	/** 처리 오류를 남긴다. (배치/연계에서 호출) */
	void recordError(String suspNo, String errCd, String errCn, LoginVO user) throws Exception;

	/** 상태별 건수/금액 */
	List<?> retrieveStatusSummary(CmmDefaultVO searchVO) throws Exception;

	/** 기한(30일)이 지났는데 끝나지 않은 건 */
	List<ArSuspenseVO> retrieveOverdue(String stdDt) throws Exception;

	/** 연계파일로 내보낼 건 */
	List<ArSuspenseVO> retrieveForExport(String stdDt) throws Exception;
}
