package kr.co.nurilife.sfa.ld.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;
import kr.co.nurilife.common.vo.LoginVO;

/**
 * @Class Name : LdReferralProcService.java
 * @Description : 소개 처리 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.24     장혜린         최초생성
 * @ 2018.07.28     장혜린         CSR-2018-0762 성능 개선(인덱스 힌트 추가)
 * @ 2021.08.18     박지영         CSR-2021-0497 컬럼 추가에 따른 수정
 * @ 2022.09.07     윤태식         CSR-2022-0867 정렬순서 변경
 * @ 2023.01.09     조은비         CSR-2023-0547 조회조건 추가
 *
 * @author 누리생명 영업지원시스템 개발팀 (장혜린)
 * @since 2015.07.24
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface LdReferralProcService {

	/**
	 * 배정 처리한다. (등록/보류 → 배정)
	 * @param referNo - 대상 번호
	 * @param user - 처리자
	 * @param reasonCn - 사유
	 */
	void assign(String referNo, LoginVO user, String reasonCn) throws Exception;

	/**
	 * 진행시작 처리한다. (배정 → 진행)
	 * @param referNo - 대상 번호
	 * @param user - 처리자
	 * @param reasonCn - 사유
	 */
	void start(String referNo, LoginVO user, String reasonCn) throws Exception;

	/**
	 * 보류 처리한다. (배정/진행 → 보류)
	 * @param referNo - 대상 번호
	 * @param user - 처리자
	 * @param reasonCn - 사유 (필수)
	 */
	void hold(String referNo, LoginVO user, String reasonCn) throws Exception;

	/**
	 * 완료 처리한다. (진행 → 완료)
	 * @param referNo - 대상 번호
	 * @param user - 처리자
	 * @param reasonCn - 사유
	 */
	void complete(String referNo, LoginVO user, String reasonCn) throws Exception;

	/**
	 * 종결 처리한다. (등록/완료/보류 → 종결)
	 * @param referNo - 대상 번호
	 * @param user - 처리자
	 * @param reasonCn - 사유
	 */
	void close(String referNo, LoginVO user, String reasonCn) throws Exception;

	/** 처리 이력 (최근순) */
	List<?> retrieveHistory(String referNo) throws Exception;

	/** 일집계를 다시 만든다. 같은 일자로 여러 번 돌려도 결과가 같다. @return 집계 행수 */
	int summarizeDaily(String stdDt, String jobRunNo) throws Exception;

	/** 사례금액을(를) 정정하고 정정 내역을 남긴다. */
	void correct(String referNo, String aftValue, String reasonCn, LoginVO user) throws Exception;

	/** 상태별 건수/금액 */
	List<?> retrieveStatusSummary(CmmDefaultVO searchVO) throws Exception;

	/** 기한(14일)이 지났는데 끝나지 않은 건 */
	List<LdReferralVO> retrieveOverdue(String stdDt) throws Exception;

	/** 연계파일로 내보낼 건 */
	List<LdReferralVO> retrieveForExport(String stdDt) throws Exception;
}
