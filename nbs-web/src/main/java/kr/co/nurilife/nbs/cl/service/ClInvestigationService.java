package kr.co.nurilife.nbs.cl.service;

import java.util.List;

import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

/**
 * @Class Name : ClInvestigationService.java
 * @Description : 보험금조사 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.27     오지은         최초생성
 *
 * @author 누리생명 신계약시스템 구축 TF (오지은)
 * @since 2016.05.27
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface ClInvestigationService {

	/**
	 * 보험금조사을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 ClInvestigationVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registClInvestigation(ClInvestigationVO vo) throws Exception;

	/**
	 * 보험금조사을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 ClInvestigationVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyClInvestigation(ClInvestigationVO vo) throws Exception;

	/**
	 * 보험금조사을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 ClInvestigationVO
	 * @return void형
	 * @exception Exception
	 */
	void removeClInvestigation(ClInvestigationVO vo) throws Exception;

	/**
	 * 보험금조사을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 ClInvestigationVO
	 * @return 조회한 보험금조사
	 * @exception Exception
	 */
	ClInvestigationVO retrieveClInvestigation(ClInvestigationVO vo) throws Exception;

	/**
	 * 보험금조사 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 보험금조사 목록
	 * @exception Exception
	 */
	List<?> retrieveClInvestigationList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 보험금조사 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 보험금조사 총 갯수
	 * @exception
	 */
	int retrieveClInvestigationListCnt(CmmDefaultVO searchVO);

}
