package kr.co.nurilife.sfa.ac.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : AcCustNoteNotiService.java
 * @Description : 고객메모 통지 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.17     김성훈         최초생성
 * @ 2016.06.07     신미경         CSR-2016-0540 운영 오류 수정
 * @ 2017.12.19     장혜린         CSR-2017-0881 조회조건 추가
 *
 * @author 누리생명 영업지원시스템 개발팀 (김성훈)
 * @since 2015.07.17
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface AcCustNoteNotiService {

	/**
	 * 고객메모 통지을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 AcCustNoteNotiVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registAcCustNoteNoti(AcCustNoteNotiVO vo) throws Exception;

	/**
	 * 고객메모 통지을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 AcCustNoteNotiVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyAcCustNoteNoti(AcCustNoteNotiVO vo) throws Exception;

	/**
	 * 고객메모 통지을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 AcCustNoteNotiVO
	 * @return void형
	 * @exception Exception
	 */
	void removeAcCustNoteNoti(AcCustNoteNotiVO vo) throws Exception;

	/**
	 * 고객메모 통지을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 AcCustNoteNotiVO
	 * @return 조회한 고객메모 통지
	 * @exception Exception
	 */
	AcCustNoteNotiVO retrieveAcCustNoteNoti(AcCustNoteNotiVO vo) throws Exception;

	/**
	 * 고객메모 통지 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 고객메모 통지 목록
	 * @exception Exception
	 */
	List<?> retrieveAcCustNoteNotiList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 고객메모 통지 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 고객메모 통지 총 갯수
	 * @exception
	 */
	int retrieveAcCustNoteNotiListCnt(CmmDefaultVO searchVO);

}
