package kr.co.nurilife.fis.gl.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : GlAccountHistService.java
 * @Description : 계정과목 변경이력 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.04     김성훈         최초생성
 * @ 2021.04.03     이정민         CSR-2021-0185 금감원 지적사항 반영
 *
 * @author 누리생명 회계·결산시스템 개발팀 (김성훈)
 * @since 2012.04.04
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface GlAccountHistService {

	/**
	 * 계정과목 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 GlAccountHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertGlAccountHist(GlAccountHistVO vo) throws Exception;

	/**
	 * 계정과목 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 GlAccountHistVO
	 * @return void형
	 * @exception Exception
	 */
	void updateGlAccountHist(GlAccountHistVO vo) throws Exception;

	/**
	 * 계정과목 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 GlAccountHistVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteGlAccountHist(GlAccountHistVO vo) throws Exception;

	/**
	 * 계정과목 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 GlAccountHistVO
	 * @return 조회한 계정과목 변경이력
	 * @exception Exception
	 */
	GlAccountHistVO selectGlAccountHist(GlAccountHistVO vo) throws Exception;

	/**
	 * 계정과목 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 계정과목 변경이력 목록
	 * @exception Exception
	 */
	List<?> selectGlAccountHistList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 계정과목 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 계정과목 변경이력 총 갯수
	 * @exception
	 */
	int selectGlAccountHistListTotCnt(CmmDefaultVO searchVO);

}
