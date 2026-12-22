package kr.co.nurilife.fis.gl.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : GlBudgetHistService.java
 * @Description : 예산 변경이력 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.08     정수진         최초생성
 * @ 2016.06.06     임재현         CSR-2016-0297 차세대 전환 대응
 * @ 2016.07.05     임재현         CSR-2016-0213 정렬순서 변경
 *
 * @author 누리생명 회계·결산시스템 개발팀 (정수진)
 * @since 2012.04.08
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface GlBudgetHistService {

	/**
	 * 예산 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 GlBudgetHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertGlBudgetHist(GlBudgetHistVO vo) throws Exception;

	/**
	 * 예산 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 GlBudgetHistVO
	 * @return void형
	 * @exception Exception
	 */
	void updateGlBudgetHist(GlBudgetHistVO vo) throws Exception;

	/**
	 * 예산 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 GlBudgetHistVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteGlBudgetHist(GlBudgetHistVO vo) throws Exception;

	/**
	 * 예산 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 GlBudgetHistVO
	 * @return 조회한 예산 변경이력
	 * @exception Exception
	 */
	GlBudgetHistVO selectGlBudgetHist(GlBudgetHistVO vo) throws Exception;

	/**
	 * 예산 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 예산 변경이력 목록
	 * @exception Exception
	 */
	List<?> selectGlBudgetHistList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 예산 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 예산 변경이력 총 갯수
	 * @exception
	 */
	int selectGlBudgetHistListTotCnt(CmmDefaultVO searchVO);

}
