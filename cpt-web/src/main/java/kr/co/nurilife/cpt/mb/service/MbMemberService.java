package kr.co.nurilife.cpt.mb.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : MbMemberService.java
 * @Description : 포털회원 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.06     김성훈         최초생성
 * @ 2019.04.22     신미경         CSR-2019-0814 조회조건 추가
 * @ 2019.06.18     황보람         CSR-2019-0001 페이징 오류 수정
 * @ 2022.04.24     박지영         CSR-2022-0517 금감원 지적사항 반영
 * @ 2024.07.11     윤태식         CSR-2024-0542 금감원 지적사항 반영
 *
 * @author 누리생명 고객포털 개발팀 (김성훈)
 * @since 2018.03.06
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface MbMemberService {

	/**
	 * 포털회원을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 MbMemberVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registMbMember(MbMemberVO vo) throws Exception;

	/**
	 * 포털회원을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 MbMemberVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyMbMember(MbMemberVO vo) throws Exception;

	/**
	 * 포털회원을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 MbMemberVO
	 * @return void형
	 * @exception Exception
	 */
	void removeMbMember(MbMemberVO vo) throws Exception;

	/**
	 * 포털회원을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 MbMemberVO
	 * @return 조회한 포털회원
	 * @exception Exception
	 */
	MbMemberVO retrieveMbMember(MbMemberVO vo) throws Exception;

	/**
	 * 포털회원 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 포털회원 목록
	 * @exception Exception
	 */
	List<?> retrieveMbMemberList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 포털회원 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 포털회원 총 갯수
	 * @exception
	 */
	int retrieveMbMemberListCnt(CmmDefaultVO searchVO);

}
