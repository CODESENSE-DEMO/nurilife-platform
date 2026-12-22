package kr.co.nurilife.dws.dm.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : DmDimOrgMonClsService.java
 * @Description : 조직차원 월마감 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.05     황보람         최초생성
 *
 * @author 누리생명 정보계시스템 개발팀 (황보람)
 * @since 2017.01.05
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface DmDimOrgMonClsService {

	/**
	 * 조직차원 월마감을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 DmDimOrgMonClsVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registDmDimOrgMonCls(DmDimOrgMonClsVO vo) throws Exception;

	/**
	 * 조직차원 월마감을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 DmDimOrgMonClsVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyDmDimOrgMonCls(DmDimOrgMonClsVO vo) throws Exception;

	/**
	 * 조직차원 월마감을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 DmDimOrgMonClsVO
	 * @return void형
	 * @exception Exception
	 */
	void removeDmDimOrgMonCls(DmDimOrgMonClsVO vo) throws Exception;

	/**
	 * 조직차원 월마감을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 DmDimOrgMonClsVO
	 * @return 조회한 조직차원 월마감
	 * @exception Exception
	 */
	DmDimOrgMonClsVO retrieveDmDimOrgMonCls(DmDimOrgMonClsVO vo) throws Exception;

	/**
	 * 조직차원 월마감 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 조직차원 월마감 목록
	 * @exception Exception
	 */
	List<?> retrieveDmDimOrgMonClsList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 조직차원 월마감 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 조직차원 월마감 총 갯수
	 * @exception
	 */
	int retrieveDmDimOrgMonClsListCnt(CmmDefaultVO searchVO);

}
