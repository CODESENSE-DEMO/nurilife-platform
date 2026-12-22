package kr.co.nurilife.sfa.ac.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : AcCustNoteHistService.java
 * @Description : 고객메모 변경이력 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.08     조은비         최초생성
 * @ 2022.09.17     박지영         CSR-2022-0235 정렬순서 변경
 *
 * @author 누리생명 영업지원시스템 개발팀 (조은비)
 * @since 2015.07.08
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface AcCustNoteHistService {

	/**
	 * 고객메모 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 AcCustNoteHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registAcCustNoteHist(AcCustNoteHistVO vo) throws Exception;

	/**
	 * 고객메모 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 AcCustNoteHistVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyAcCustNoteHist(AcCustNoteHistVO vo) throws Exception;

	/**
	 * 고객메모 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 AcCustNoteHistVO
	 * @return void형
	 * @exception Exception
	 */
	void removeAcCustNoteHist(AcCustNoteHistVO vo) throws Exception;

	/**
	 * 고객메모 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 AcCustNoteHistVO
	 * @return 조회한 고객메모 변경이력
	 * @exception Exception
	 */
	AcCustNoteHistVO retrieveAcCustNoteHist(AcCustNoteHistVO vo) throws Exception;

	/**
	 * 고객메모 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 고객메모 변경이력 목록
	 * @exception Exception
	 */
	List<?> retrieveAcCustNoteHistList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 고객메모 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 고객메모 변경이력 총 갯수
	 * @exception
	 */
	int retrieveAcCustNoteHistListCnt(CmmDefaultVO searchVO);

}
