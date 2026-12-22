package kr.co.nurilife.fis.gl.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : GlBudgetCrctService.java
 * @Description : 예산 정정 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.08     김성훈         최초생성
 * @ 2015.11.27     임재현         CSR-2015-0776 컬럼 추가에 따른 수정
 *
 * @author 누리생명 회계·결산시스템 개발팀 (김성훈)
 * @since 2012.04.08
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface GlBudgetCrctService {

	/**
	 * 예산 정정을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 GlBudgetCrctVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertGlBudgetCrct(GlBudgetCrctVO vo) throws Exception;

	/**
	 * 예산 정정을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 GlBudgetCrctVO
	 * @return void형
	 * @exception Exception
	 */
	void updateGlBudgetCrct(GlBudgetCrctVO vo) throws Exception;

	/**
	 * 예산 정정을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 GlBudgetCrctVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteGlBudgetCrct(GlBudgetCrctVO vo) throws Exception;

	/**
	 * 예산 정정을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 GlBudgetCrctVO
	 * @return 조회한 예산 정정
	 * @exception Exception
	 */
	GlBudgetCrctVO selectGlBudgetCrct(GlBudgetCrctVO vo) throws Exception;

	/**
	 * 예산 정정 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 예산 정정 목록
	 * @exception Exception
	 */
	List<?> selectGlBudgetCrctList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 예산 정정 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 예산 정정 총 갯수
	 * @exception
	 */
	int selectGlBudgetCrctListTotCnt(CmmDefaultVO searchVO);

}
