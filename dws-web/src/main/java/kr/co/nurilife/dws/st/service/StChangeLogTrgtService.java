package kr.co.nurilife.dws.st.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : StChangeLogTrgtService.java
 * @Description : 변경분수집 처리대상 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.28     황보람         최초생성
 *
 * @author 누리생명 정보계시스템 개발팀 (황보람)
 * @since 2017.01.28
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface StChangeLogTrgtService {

	/**
	 * 변경분수집 처리대상을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 StChangeLogTrgtVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registStChangeLogTrgt(StChangeLogTrgtVO vo) throws Exception;

	/**
	 * 변경분수집 처리대상을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 StChangeLogTrgtVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyStChangeLogTrgt(StChangeLogTrgtVO vo) throws Exception;

	/**
	 * 변경분수집 처리대상을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 StChangeLogTrgtVO
	 * @return void형
	 * @exception Exception
	 */
	void removeStChangeLogTrgt(StChangeLogTrgtVO vo) throws Exception;

	/**
	 * 변경분수집 처리대상을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 StChangeLogTrgtVO
	 * @return 조회한 변경분수집 처리대상
	 * @exception Exception
	 */
	StChangeLogTrgtVO retrieveStChangeLogTrgt(StChangeLogTrgtVO vo) throws Exception;

	/**
	 * 변경분수집 처리대상 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 변경분수집 처리대상 목록
	 * @exception Exception
	 */
	List<?> retrieveStChangeLogTrgtList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 변경분수집 처리대상 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 변경분수집 처리대상 총 갯수
	 * @exception
	 */
	int retrieveStChangeLogTrgtListCnt(CmmDefaultVO searchVO);

}
