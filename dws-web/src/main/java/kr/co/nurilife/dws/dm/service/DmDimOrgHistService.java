package kr.co.nurilife.dws.dm.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : DmDimOrgHistService.java
 * @Description : 조직차원 변경이력 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.18     서준호         최초생성
 * @ 2021.07.26     오지은         CSR-2021-0533 화면 항목 변경
 *
 * @author 누리생명 정보계시스템 개발팀 (서준호)
 * @since 2017.01.18
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface DmDimOrgHistService {

	/**
	 * 조직차원 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 DmDimOrgHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registDmDimOrgHist(DmDimOrgHistVO vo) throws Exception;

	/**
	 * 조직차원 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 DmDimOrgHistVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyDmDimOrgHist(DmDimOrgHistVO vo) throws Exception;

	/**
	 * 조직차원 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 DmDimOrgHistVO
	 * @return void형
	 * @exception Exception
	 */
	void removeDmDimOrgHist(DmDimOrgHistVO vo) throws Exception;

	/**
	 * 조직차원 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 DmDimOrgHistVO
	 * @return 조회한 조직차원 변경이력
	 * @exception Exception
	 */
	DmDimOrgHistVO retrieveDmDimOrgHist(DmDimOrgHistVO vo) throws Exception;

	/**
	 * 조직차원 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 조직차원 변경이력 목록
	 * @exception Exception
	 */
	List<?> retrieveDmDimOrgHistList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 조직차원 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 조직차원 변경이력 총 갯수
	 * @exception
	 */
	int retrieveDmDimOrgHistListCnt(CmmDefaultVO searchVO);

}
