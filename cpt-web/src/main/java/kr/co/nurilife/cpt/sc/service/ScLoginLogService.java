package kr.co.nurilife.cpt.sc.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : ScLoginLogService.java
 * @Description : 로그인기록 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.21     이정민         최초생성
 * @ 2019.03.23     김성훈         CSR-2019-0131 불필요 로그 정리
 *
 * @author 누리생명 고객포털 개발팀 (이정민)
 * @since 2018.03.21
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface ScLoginLogService {

	/**
	 * 로그인기록을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 ScLoginLogVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registScLoginLog(ScLoginLogVO vo) throws Exception;

	/**
	 * 로그인기록을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 ScLoginLogVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyScLoginLog(ScLoginLogVO vo) throws Exception;

	/**
	 * 로그인기록을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 ScLoginLogVO
	 * @return void형
	 * @exception Exception
	 */
	void removeScLoginLog(ScLoginLogVO vo) throws Exception;

	/**
	 * 로그인기록을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 ScLoginLogVO
	 * @return 조회한 로그인기록
	 * @exception Exception
	 */
	ScLoginLogVO retrieveScLoginLog(ScLoginLogVO vo) throws Exception;

	/**
	 * 로그인기록 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 로그인기록 목록
	 * @exception Exception
	 */
	List<?> retrieveScLoginLogList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 로그인기록 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 로그인기록 총 갯수
	 * @exception
	 */
	int retrieveScLoginLogListCnt(CmmDefaultVO searchVO);

}
