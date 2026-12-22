package kr.co.nurilife.sfa.ld.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : LdReferralDaySumService.java
 * @Description : 소개 일집계 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.05     김성훈         최초생성
 *
 * @author 누리생명 영업지원시스템 개발팀 (김성훈)
 * @since 2015.07.05
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface LdReferralDaySumService {

	/**
	 * 소개 일집계을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 LdReferralDaySumVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registLdReferralDaySum(LdReferralDaySumVO vo) throws Exception;

	/**
	 * 소개 일집계을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 LdReferralDaySumVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyLdReferralDaySum(LdReferralDaySumVO vo) throws Exception;

	/**
	 * 소개 일집계을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 LdReferralDaySumVO
	 * @return void형
	 * @exception Exception
	 */
	void removeLdReferralDaySum(LdReferralDaySumVO vo) throws Exception;

	/**
	 * 소개 일집계을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 LdReferralDaySumVO
	 * @return 조회한 소개 일집계
	 * @exception Exception
	 */
	LdReferralDaySumVO retrieveLdReferralDaySum(LdReferralDaySumVO vo) throws Exception;

	/**
	 * 소개 일집계 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 소개 일집계 목록
	 * @exception Exception
	 */
	List<?> retrieveLdReferralDaySumList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 소개 일집계 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 소개 일집계 총 갯수
	 * @exception
	 */
	int retrieveLdReferralDaySumListCnt(CmmDefaultVO searchVO);

}
