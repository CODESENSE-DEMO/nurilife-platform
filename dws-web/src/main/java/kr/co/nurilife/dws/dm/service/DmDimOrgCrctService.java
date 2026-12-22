package kr.co.nurilife.dws.dm.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : DmDimOrgCrctService.java
 * @Description : 조직차원 정정 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.22     장혜린         최초생성
 * @ 2022.02.04     황보람         CSR-2022-0109 불필요 로그 정리
 *
 * @author 누리생명 정보계시스템 개발팀 (장혜린)
 * @since 2017.01.22
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface DmDimOrgCrctService {

	/**
	 * 조직차원 정정을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 DmDimOrgCrctVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registDmDimOrgCrct(DmDimOrgCrctVO vo) throws Exception;

	/**
	 * 조직차원 정정을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 DmDimOrgCrctVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyDmDimOrgCrct(DmDimOrgCrctVO vo) throws Exception;

	/**
	 * 조직차원 정정을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 DmDimOrgCrctVO
	 * @return void형
	 * @exception Exception
	 */
	void removeDmDimOrgCrct(DmDimOrgCrctVO vo) throws Exception;

	/**
	 * 조직차원 정정을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 DmDimOrgCrctVO
	 * @return 조회한 조직차원 정정
	 * @exception Exception
	 */
	DmDimOrgCrctVO retrieveDmDimOrgCrct(DmDimOrgCrctVO vo) throws Exception;

	/**
	 * 조직차원 정정 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 조직차원 정정 목록
	 * @exception Exception
	 */
	List<?> retrieveDmDimOrgCrctList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 조직차원 정정 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 조직차원 정정 총 갯수
	 * @exception
	 */
	int retrieveDmDimOrgCrctListCnt(CmmDefaultVO searchVO);

}
