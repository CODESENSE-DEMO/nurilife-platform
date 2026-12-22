package kr.co.nurilife.sfa.ac.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : AcProposalAtchService.java
 * @Description : 가입설계 첨부 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.19     이정민         최초생성
 * @ 2020.03.14     강민호         CSR-2020-0278 페이징 오류 수정
 * @ 2021.01.21     조은비         CSR-2021-0580 정렬순서 변경
 * @ 2024.04.03     서준호         CSR-2024-0065 화면 항목 변경
 *
 * @author 누리생명 영업지원시스템 개발팀 (이정민)
 * @since 2015.07.19
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface AcProposalAtchService {

	/**
	 * 가입설계 첨부을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 AcProposalAtchVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registAcProposalAtch(AcProposalAtchVO vo) throws Exception;

	/**
	 * 가입설계 첨부을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 AcProposalAtchVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyAcProposalAtch(AcProposalAtchVO vo) throws Exception;

	/**
	 * 가입설계 첨부을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 AcProposalAtchVO
	 * @return void형
	 * @exception Exception
	 */
	void removeAcProposalAtch(AcProposalAtchVO vo) throws Exception;

	/**
	 * 가입설계 첨부을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 AcProposalAtchVO
	 * @return 조회한 가입설계 첨부
	 * @exception Exception
	 */
	AcProposalAtchVO retrieveAcProposalAtch(AcProposalAtchVO vo) throws Exception;

	/**
	 * 가입설계 첨부 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 가입설계 첨부 목록
	 * @exception Exception
	 */
	List<?> retrieveAcProposalAtchList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 가입설계 첨부 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 가입설계 첨부 총 갯수
	 * @exception
	 */
	int retrieveAcProposalAtchListCnt(CmmDefaultVO searchVO);

}
