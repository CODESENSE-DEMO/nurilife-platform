package kr.co.nurilife.cpt.sc.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : ScLoginLogErrService.java
 * @Description : 로그인기록 오류 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.20     이정민         최초생성
 * @ 2022.10.06     이정민         CSR-2022-0174 신규 상품 대응
 *
 * @author 누리생명 고객포털 개발팀 (이정민)
 * @since 2018.03.20
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface ScLoginLogErrService {

	/**
	 * 로그인기록 오류을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 ScLoginLogErrVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registScLoginLogErr(ScLoginLogErrVO vo) throws Exception;

	/**
	 * 로그인기록 오류을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 ScLoginLogErrVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyScLoginLogErr(ScLoginLogErrVO vo) throws Exception;

	/**
	 * 로그인기록 오류을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 ScLoginLogErrVO
	 * @return void형
	 * @exception Exception
	 */
	void removeScLoginLogErr(ScLoginLogErrVO vo) throws Exception;

	/**
	 * 로그인기록 오류을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 ScLoginLogErrVO
	 * @return 조회한 로그인기록 오류
	 * @exception Exception
	 */
	ScLoginLogErrVO retrieveScLoginLogErr(ScLoginLogErrVO vo) throws Exception;

	/**
	 * 로그인기록 오류 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 로그인기록 오류 목록
	 * @exception Exception
	 */
	List<?> retrieveScLoginLogErrList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 로그인기록 오류 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 로그인기록 오류 총 갯수
	 * @exception
	 */
	int retrieveScLoginLogErrListCnt(CmmDefaultVO searchVO);

}
