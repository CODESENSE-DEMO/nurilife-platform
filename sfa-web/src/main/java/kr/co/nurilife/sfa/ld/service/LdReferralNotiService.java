package kr.co.nurilife.sfa.ld.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : LdReferralNotiService.java
 * @Description : 소개 통지 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.13     조은비         최초생성
 * @ 2019.07.17     강민호         CSR-2019-0369 컬럼 추가에 따른 수정
 * @ 2022.06.07     강민호         CSR-2022-0511 상품 개정 반영
 *
 * @author 누리생명 영업지원시스템 개발팀 (조은비)
 * @since 2015.07.13
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface LdReferralNotiService {

	/**
	 * 소개 통지을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 LdReferralNotiVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registLdReferralNoti(LdReferralNotiVO vo) throws Exception;

	/**
	 * 소개 통지을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 LdReferralNotiVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyLdReferralNoti(LdReferralNotiVO vo) throws Exception;

	/**
	 * 소개 통지을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 LdReferralNotiVO
	 * @return void형
	 * @exception Exception
	 */
	void removeLdReferralNoti(LdReferralNotiVO vo) throws Exception;

	/**
	 * 소개 통지을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 LdReferralNotiVO
	 * @return 조회한 소개 통지
	 * @exception Exception
	 */
	LdReferralNotiVO retrieveLdReferralNoti(LdReferralNotiVO vo) throws Exception;

	/**
	 * 소개 통지 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 소개 통지 목록
	 * @exception Exception
	 */
	List<?> retrieveLdReferralNotiList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 소개 통지 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 소개 통지 총 갯수
	 * @exception
	 */
	int retrieveLdReferralNotiListCnt(CmmDefaultVO searchVO);

}
