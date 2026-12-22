package kr.co.nurilife.sfa.ld.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : LdReferralService.java
 * @Description : 소개 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.24     황보람         최초생성
 * @ 2022.12.10     한승우         CSR-2022-0027 권한 체크 추가
 * @ 2023.11.23     이정민         CSR-2023-0419 개인정보 마스킹 적용
 * @ 2024.01.07     김성훈         CSR-2024-0786 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 영업지원시스템 개발팀 (황보람)
 * @since 2015.07.24
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface LdReferralService {

	/**
	 * 소개을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 LdReferralVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registLdReferral(LdReferralVO vo) throws Exception;

	/**
	 * 소개을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 LdReferralVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyLdReferral(LdReferralVO vo) throws Exception;

	/**
	 * 소개을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 LdReferralVO
	 * @return void형
	 * @exception Exception
	 */
	void removeLdReferral(LdReferralVO vo) throws Exception;

	/**
	 * 소개을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 LdReferralVO
	 * @return 조회한 소개
	 * @exception Exception
	 */
	LdReferralVO retrieveLdReferral(LdReferralVO vo) throws Exception;

	/**
	 * 소개 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 소개 목록
	 * @exception Exception
	 */
	List<?> retrieveLdReferralList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 소개 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 소개 총 갯수
	 * @exception
	 */
	int retrieveLdReferralListCnt(CmmDefaultVO searchVO);

}
