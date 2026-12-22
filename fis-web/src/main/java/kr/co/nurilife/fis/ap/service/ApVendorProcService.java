package kr.co.nurilife.fis.ap.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;
import kr.co.nurilife.common.vo.LoginVO;

/**
 * @Class Name : ApVendorProcService.java
 * @Description : 거래처 처리 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.28     임재현         최초생성
 * @ 2013.02.11     조은비         CSR-2013-0367 성능 개선(인덱스 힌트 추가)
 * @ 2013.06.28     조은비         CSR-2013-0842 불필요 로그 정리
 * @ 2018.03.08     서준호         CSR-2018-0512 컬럼 추가에 따른 수정
 * @ 2019.12.04     장혜린         CSR-2019-0610 운영 오류 수정
 *
 * @author 누리생명 회계·결산시스템 개발팀 (임재현)
 * @since 2012.04.28
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface ApVendorProcService {

	/**
	 * 승인요청 처리한다. (작성/반려 → 승인요청)
	 * @param vendorCd - 대상 번호
	 * @param user - 처리자
	 * @param reasonCn - 사유
	 */
	void requestAprv(String vendorCd, LoginVO user, String reasonCn) throws Exception;

	/**
	 * 승인 처리한다. (승인요청 → 승인)
	 * @param vendorCd - 대상 번호
	 * @param user - 처리자
	 * @param reasonCn - 사유
	 */
	void approve(String vendorCd, LoginVO user, String reasonCn) throws Exception;

	/**
	 * 반려 처리한다. (승인요청 → 반려)
	 * @param vendorCd - 대상 번호
	 * @param user - 처리자
	 * @param reasonCn - 사유 (필수)
	 */
	void reject(String vendorCd, LoginVO user, String reasonCn) throws Exception;

	/**
	 * 전기 처리한다. (승인 → 전기완료)
	 * @param vendorCd - 대상 번호
	 * @param user - 처리자
	 * @param reasonCn - 사유
	 */
	void post(String vendorCd, LoginVO user, String reasonCn) throws Exception;

	/**
	 * 취소 처리한다. (작성/승인요청/반려 → 취소)
	 * @param vendorCd - 대상 번호
	 * @param user - 처리자
	 * @param reasonCn - 사유 (필수)
	 */
	void cancel(String vendorCd, LoginVO user, String reasonCn) throws Exception;

	/** 처리 이력 (최근순) */
	List<?> retrieveHistory(String vendorCd) throws Exception;

	/** 여신한도금액을(를) 정정하고 정정 내역을 남긴다. */
	void correct(String vendorCd, String aftValue, String reasonCn, LoginVO user) throws Exception;

	/** 상태별 건수/금액 */
	List<?> retrieveStatusSummary(CmmDefaultVO searchVO) throws Exception;

	/** 기한(30일)이 지났는데 끝나지 않은 건 */
	List<ApVendorVO> retrieveOverdue(String stdDt) throws Exception;

	/** 연계파일로 내보낼 건 */
	List<ApVendorVO> retrieveForExport(String stdDt) throws Exception;
}
