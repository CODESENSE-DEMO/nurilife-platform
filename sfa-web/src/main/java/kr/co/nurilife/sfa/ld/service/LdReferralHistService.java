package kr.co.nurilife.sfa.ld.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : LdReferralHistService.java
 * @Description : 소개 변경이력 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.09     최동욱         최초생성
 * @ 2017.05.10     최동욱         CSR-2017-0277 성능 개선(인덱스 힌트 추가)
 * @ 2017.05.18     윤태식         CSR-2017-0032 페이징 오류 수정
 * @ 2020.03.10     강민호         CSR-2020-0455 차세대 전환 대응
 * @ 2022.05.05     박지영         CSR-2022-0306 조회조건 추가
 *
 * @author 누리생명 영업지원시스템 개발팀 (최동욱)
 * @since 2015.07.09
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface LdReferralHistService {

	/**
	 * 소개 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 LdReferralHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registLdReferralHist(LdReferralHistVO vo) throws Exception;

	/**
	 * 소개 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 LdReferralHistVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyLdReferralHist(LdReferralHistVO vo) throws Exception;

	/**
	 * 소개 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 LdReferralHistVO
	 * @return void형
	 * @exception Exception
	 */
	void removeLdReferralHist(LdReferralHistVO vo) throws Exception;

	/**
	 * 소개 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 LdReferralHistVO
	 * @return 조회한 소개 변경이력
	 * @exception Exception
	 */
	LdReferralHistVO retrieveLdReferralHist(LdReferralHistVO vo) throws Exception;

	/**
	 * 소개 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 소개 변경이력 목록
	 * @exception Exception
	 */
	List<?> retrieveLdReferralHistList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 소개 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 소개 변경이력 총 갯수
	 * @exception
	 */
	int retrieveLdReferralHistListCnt(CmmDefaultVO searchVO);

}
