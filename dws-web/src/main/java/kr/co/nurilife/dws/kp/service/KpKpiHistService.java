package kr.co.nurilife.dws.kp.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : KpKpiHistService.java
 * @Description : 핵심지표 변경이력 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.12     임재현         최초생성
 *
 * @author 누리생명 정보계시스템 개발팀 (임재현)
 * @since 2017.01.12
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface KpKpiHistService {

	/**
	 * 핵심지표 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 KpKpiHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registKpKpiHist(KpKpiHistVO vo) throws Exception;

	/**
	 * 핵심지표 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 KpKpiHistVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyKpKpiHist(KpKpiHistVO vo) throws Exception;

	/**
	 * 핵심지표 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 KpKpiHistVO
	 * @return void형
	 * @exception Exception
	 */
	void removeKpKpiHist(KpKpiHistVO vo) throws Exception;

	/**
	 * 핵심지표 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 KpKpiHistVO
	 * @return 조회한 핵심지표 변경이력
	 * @exception Exception
	 */
	KpKpiHistVO retrieveKpKpiHist(KpKpiHistVO vo) throws Exception;

	/**
	 * 핵심지표 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 핵심지표 변경이력 목록
	 * @exception Exception
	 */
	List<?> retrieveKpKpiHistList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 핵심지표 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 핵심지표 변경이력 총 갯수
	 * @exception
	 */
	int retrieveKpKpiHistListCnt(CmmDefaultVO searchVO);

}
