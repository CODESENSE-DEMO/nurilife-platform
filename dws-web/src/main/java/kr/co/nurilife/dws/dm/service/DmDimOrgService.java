package kr.co.nurilife.dws.dm.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : DmDimOrgService.java
 * @Description : 조직차원 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.07     오지은         최초생성
 * @ 2024.03.25     권혁진         CSR-2024-0267 검색조건 기본값 변경
 *
 * @author 누리생명 정보계시스템 개발팀 (오지은)
 * @since 2017.01.07
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface DmDimOrgService {

	/**
	 * 조직차원을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 DmDimOrgVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registDmDimOrg(DmDimOrgVO vo) throws Exception;

	/**
	 * 조직차원을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 DmDimOrgVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyDmDimOrg(DmDimOrgVO vo) throws Exception;

	/**
	 * 조직차원을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 DmDimOrgVO
	 * @return void형
	 * @exception Exception
	 */
	void removeDmDimOrg(DmDimOrgVO vo) throws Exception;

	/**
	 * 조직차원을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 DmDimOrgVO
	 * @return 조회한 조직차원
	 * @exception Exception
	 */
	DmDimOrgVO retrieveDmDimOrg(DmDimOrgVO vo) throws Exception;

	/**
	 * 조직차원 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 조직차원 목록
	 * @exception Exception
	 */
	List<?> retrieveDmDimOrgList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 조직차원 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 조직차원 총 갯수
	 * @exception
	 */
	int retrieveDmDimOrgListCnt(CmmDefaultVO searchVO);

}
