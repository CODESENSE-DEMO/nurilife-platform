package kr.co.nurilife.fis.gl.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : GlAccountMonClsService.java
 * @Description : 계정과목 월마감 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.17     윤태식         최초생성
 *
 * @author 누리생명 회계·결산시스템 개발팀 (윤태식)
 * @since 2012.04.17
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface GlAccountMonClsService {

	/**
	 * 계정과목 월마감을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 GlAccountMonClsVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertGlAccountMonCls(GlAccountMonClsVO vo) throws Exception;

	/**
	 * 계정과목 월마감을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 GlAccountMonClsVO
	 * @return void형
	 * @exception Exception
	 */
	void updateGlAccountMonCls(GlAccountMonClsVO vo) throws Exception;

	/**
	 * 계정과목 월마감을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 GlAccountMonClsVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteGlAccountMonCls(GlAccountMonClsVO vo) throws Exception;

	/**
	 * 계정과목 월마감을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 GlAccountMonClsVO
	 * @return 조회한 계정과목 월마감
	 * @exception Exception
	 */
	GlAccountMonClsVO selectGlAccountMonCls(GlAccountMonClsVO vo) throws Exception;

	/**
	 * 계정과목 월마감 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 계정과목 월마감 목록
	 * @exception Exception
	 */
	List<?> selectGlAccountMonClsList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 계정과목 월마감 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 계정과목 월마감 총 갯수
	 * @exception
	 */
	int selectGlAccountMonClsListTotCnt(CmmDefaultVO searchVO);

}
