package kr.co.nurilife.fis.ar.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : ArSuspenseErrService.java
 * @Description : 가수금 오류 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.23     권혁진         최초생성
 * @ 2018.05.19     황보람         CSR-2018-0341 화면 항목 변경
 * @ 2018.09.22     이정민         CSR-2018-0093 조회조건 추가
 *
 * @author 누리생명 회계·결산시스템 개발팀 (권혁진)
 * @since 2012.04.23
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface ArSuspenseErrService {

	/**
	 * 가수금 오류을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 ArSuspenseErrVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertArSuspenseErr(ArSuspenseErrVO vo) throws Exception;

	/**
	 * 가수금 오류을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 ArSuspenseErrVO
	 * @return void형
	 * @exception Exception
	 */
	void updateArSuspenseErr(ArSuspenseErrVO vo) throws Exception;

	/**
	 * 가수금 오류을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 ArSuspenseErrVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteArSuspenseErr(ArSuspenseErrVO vo) throws Exception;

	/**
	 * 가수금 오류을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 ArSuspenseErrVO
	 * @return 조회한 가수금 오류
	 * @exception Exception
	 */
	ArSuspenseErrVO selectArSuspenseErr(ArSuspenseErrVO vo) throws Exception;

	/**
	 * 가수금 오류 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 가수금 오류 목록
	 * @exception Exception
	 */
	List<?> selectArSuspenseErrList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 가수금 오류 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 가수금 오류 총 갯수
	 * @exception
	 */
	int selectArSuspenseErrListTotCnt(CmmDefaultVO searchVO);

}
