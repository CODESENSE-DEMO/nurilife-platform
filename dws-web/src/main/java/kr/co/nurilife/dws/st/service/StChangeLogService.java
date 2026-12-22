package kr.co.nurilife.dws.st.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : StChangeLogService.java
 * @Description : 변경분수집 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.01     강민호         최초생성
 *
 * @author 누리생명 정보계시스템 개발팀 (강민호)
 * @since 2017.01.01
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface StChangeLogService {

	/**
	 * 변경분수집을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 StChangeLogVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registStChangeLog(StChangeLogVO vo) throws Exception;

	/**
	 * 변경분수집을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 StChangeLogVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyStChangeLog(StChangeLogVO vo) throws Exception;

	/**
	 * 변경분수집을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 StChangeLogVO
	 * @return void형
	 * @exception Exception
	 */
	void removeStChangeLog(StChangeLogVO vo) throws Exception;

	/**
	 * 변경분수집을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 StChangeLogVO
	 * @return 조회한 변경분수집
	 * @exception Exception
	 */
	StChangeLogVO retrieveStChangeLog(StChangeLogVO vo) throws Exception;

	/**
	 * 변경분수집 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 변경분수집 목록
	 * @exception Exception
	 */
	List<?> retrieveStChangeLogList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 변경분수집 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 변경분수집 총 갯수
	 * @exception
	 */
	int retrieveStChangeLogListCnt(CmmDefaultVO searchVO);

}
