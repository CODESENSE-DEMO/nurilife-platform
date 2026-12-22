package kr.co.nurilife.sfa.ld.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : LdReferralCrctService.java
 * @Description : 소개 정정 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.28     최동욱         최초생성
 * @ 2016.08.28     오지은         CSR-2016-0817 성능 개선(인덱스 힌트 추가)
 * @ 2016.10.15     윤태식         CSR-2016-0058 예외처리 보완
 * @ 2018.11.18     권혁진         CSR-2018-0006 불필요 로그 정리
 * @ 2021.01.18     오지은         CSR-2021-0233 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 영업지원시스템 개발팀 (최동욱)
 * @since 2015.07.28
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface LdReferralCrctService {

	/**
	 * 소개 정정을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 LdReferralCrctVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registLdReferralCrct(LdReferralCrctVO vo) throws Exception;

	/**
	 * 소개 정정을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 LdReferralCrctVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyLdReferralCrct(LdReferralCrctVO vo) throws Exception;

	/**
	 * 소개 정정을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 LdReferralCrctVO
	 * @return void형
	 * @exception Exception
	 */
	void removeLdReferralCrct(LdReferralCrctVO vo) throws Exception;

	/**
	 * 소개 정정을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 LdReferralCrctVO
	 * @return 조회한 소개 정정
	 * @exception Exception
	 */
	LdReferralCrctVO retrieveLdReferralCrct(LdReferralCrctVO vo) throws Exception;

	/**
	 * 소개 정정 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 소개 정정 목록
	 * @exception Exception
	 */
	List<?> retrieveLdReferralCrctList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 소개 정정 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 소개 정정 총 갯수
	 * @exception
	 */
	int retrieveLdReferralCrctListCnt(CmmDefaultVO searchVO);

}
