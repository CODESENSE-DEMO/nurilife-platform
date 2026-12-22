package kr.co.nurilife.dws.st.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : StChangeLogHistService.java
 * @Description : 변경분수집 변경이력 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.20     윤태식         최초생성
 * @ 2022.02.07     최동욱         CSR-2022-0538 금감원 지적사항 반영
 *
 * @author 누리생명 정보계시스템 개발팀 (윤태식)
 * @since 2017.01.20
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface StChangeLogHistService {

	/**
	 * 변경분수집 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 StChangeLogHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registStChangeLogHist(StChangeLogHistVO vo) throws Exception;

	/**
	 * 변경분수집 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 StChangeLogHistVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyStChangeLogHist(StChangeLogHistVO vo) throws Exception;

	/**
	 * 변경분수집 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 StChangeLogHistVO
	 * @return void형
	 * @exception Exception
	 */
	void removeStChangeLogHist(StChangeLogHistVO vo) throws Exception;

	/**
	 * 변경분수집 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 StChangeLogHistVO
	 * @return 조회한 변경분수집 변경이력
	 * @exception Exception
	 */
	StChangeLogHistVO retrieveStChangeLogHist(StChangeLogHistVO vo) throws Exception;

	/**
	 * 변경분수집 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 변경분수집 변경이력 목록
	 * @exception Exception
	 */
	List<?> retrieveStChangeLogHistList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 변경분수집 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 변경분수집 변경이력 총 갯수
	 * @exception
	 */
	int retrieveStChangeLogHistListCnt(CmmDefaultVO searchVO);

}
