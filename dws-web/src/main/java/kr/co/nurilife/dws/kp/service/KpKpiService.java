package kr.co.nurilife.dws.kp.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : KpKpiService.java
 * @Description : 핵심지표 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.06     윤태식         최초생성
 *
 * @author 누리생명 정보계시스템 개발팀 (윤태식)
 * @since 2017.01.06
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface KpKpiService {

	/**
	 * 핵심지표을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 KpKpiVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registKpKpi(KpKpiVO vo) throws Exception;

	/**
	 * 핵심지표을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 KpKpiVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyKpKpi(KpKpiVO vo) throws Exception;

	/**
	 * 핵심지표을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 KpKpiVO
	 * @return void형
	 * @exception Exception
	 */
	void removeKpKpi(KpKpiVO vo) throws Exception;

	/**
	 * 핵심지표을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 KpKpiVO
	 * @return 조회한 핵심지표
	 * @exception Exception
	 */
	KpKpiVO retrieveKpKpi(KpKpiVO vo) throws Exception;

	/**
	 * 핵심지표 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 핵심지표 목록
	 * @exception Exception
	 */
	List<?> retrieveKpKpiList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 핵심지표 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 핵심지표 총 갯수
	 * @exception
	 */
	int retrieveKpKpiListCnt(CmmDefaultVO searchVO);

}
