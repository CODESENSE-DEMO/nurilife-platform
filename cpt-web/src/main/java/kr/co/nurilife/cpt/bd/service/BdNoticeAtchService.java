package kr.co.nurilife.cpt.bd.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : BdNoticeAtchService.java
 * @Description : 공지사항 첨부 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.05     오지은         최초생성
 * @ 2019.10.06     오지은         CSR-2019-0873 조회조건 추가
 * @ 2022.07.19     강민호         CSR-2022-0222 정렬순서 변경
 * @ 2023.09.01     이정민         CSR-2023-0847 예외처리 보완
 *
 * @author 누리생명 고객포털 개발팀 (오지은)
 * @since 2018.03.05
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface BdNoticeAtchService {

	/**
	 * 공지사항 첨부을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 BdNoticeAtchVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registBdNoticeAtch(BdNoticeAtchVO vo) throws Exception;

	/**
	 * 공지사항 첨부을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 BdNoticeAtchVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyBdNoticeAtch(BdNoticeAtchVO vo) throws Exception;

	/**
	 * 공지사항 첨부을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 BdNoticeAtchVO
	 * @return void형
	 * @exception Exception
	 */
	void removeBdNoticeAtch(BdNoticeAtchVO vo) throws Exception;

	/**
	 * 공지사항 첨부을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 BdNoticeAtchVO
	 * @return 조회한 공지사항 첨부
	 * @exception Exception
	 */
	BdNoticeAtchVO retrieveBdNoticeAtch(BdNoticeAtchVO vo) throws Exception;

	/**
	 * 공지사항 첨부 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 공지사항 첨부 목록
	 * @exception Exception
	 */
	List<?> retrieveBdNoticeAtchList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 공지사항 첨부 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 공지사항 첨부 총 갯수
	 * @exception
	 */
	int retrieveBdNoticeAtchListCnt(CmmDefaultVO searchVO);

}
