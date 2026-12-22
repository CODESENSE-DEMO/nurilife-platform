package kr.co.nurilife.sfa.rm.service;

import java.math.BigDecimal;
import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;
import kr.co.nurilife.common.vo.LoginVO;

/**
 * @Class Name : RmDismissProcService.java
 * @Description : 해촉 처리 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.14     정수진         최초생성
 * @ 2023.02.04     윤태식         CSR-2023-0363 불필요 로그 정리
 *
 * @author 누리생명 영업지원시스템 개발팀 (정수진)
 * @since 2015.07.14
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface RmDismissProcService {

	/**
	 * 배정 처리한다. (등록/보류 → 배정)
	 * @param dismissNo - 대상 번호
	 * @param user - 처리자
	 * @param reasonCn - 사유
	 */
	void assign(String dismissNo, LoginVO user, String reasonCn) throws Exception;

	/**
	 * 진행시작 처리한다. (배정 → 진행)
	 * @param dismissNo - 대상 번호
	 * @param user - 처리자
	 * @param reasonCn - 사유
	 */
	void start(String dismissNo, LoginVO user, String reasonCn) throws Exception;

	/**
	 * 보류 처리한다. (배정/진행 → 보류)
	 * @param dismissNo - 대상 번호
	 * @param user - 처리자
	 * @param reasonCn - 사유 (필수)
	 */
	void hold(String dismissNo, LoginVO user, String reasonCn) throws Exception;

	/**
	 * 완료 처리한다. (진행 → 완료)
	 * @param dismissNo - 대상 번호
	 * @param user - 처리자
	 * @param reasonCn - 사유
	 */
	void complete(String dismissNo, LoginVO user, String reasonCn) throws Exception;

	/**
	 * 종결 처리한다. (등록/완료/보류 → 종결)
	 * @param dismissNo - 대상 번호
	 * @param user - 처리자
	 * @param reasonCn - 사유
	 */
	void close(String dismissNo, LoginVO user, String reasonCn) throws Exception;

	/** 처리 이력 (최근순) */
	List<?> retrieveHistory(String dismissNo) throws Exception;

	/** 결재를 올린다. 결재가 끝나기 전에는 마지막 단계로 넘어갈 수 없다. */
	void requestApproval(String dismissNo, LoginVO user, String opinionCn) throws Exception;

	/** 결재한다. 올린 사람은 결재할 수 없다. */
	void decideApproval(String dismissNo, boolean approved, LoginVO user, String opinionCn) throws Exception;

	/**
	 * 원천시스템이 알려준 건수/금액과 우리 쪽 집계를 비교해 남긴다.
	 * @return 차이가 없으면 true
	 */
	boolean reconcile(String stdDt, String srcSysCd, int srcCnt, BigDecimal srcAmt, LoginVO user) throws Exception;

	/** 미지급수수료금액을(를) 정정하고 정정 내역을 남긴다. */
	void correct(String dismissNo, String aftValue, String reasonCn, LoginVO user) throws Exception;

	/** 상태별 건수/금액 */
	List<?> retrieveStatusSummary(CmmDefaultVO searchVO) throws Exception;

	/** 기한(14일)이 지났는데 끝나지 않은 건 */
	List<RmDismissVO> retrieveOverdue(String stdDt) throws Exception;

	/** 연계파일로 내보낼 건 */
	List<RmDismissVO> retrieveForExport(String stdDt) throws Exception;
}
