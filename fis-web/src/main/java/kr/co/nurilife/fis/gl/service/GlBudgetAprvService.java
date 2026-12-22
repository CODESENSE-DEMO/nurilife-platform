package kr.co.nurilife.fis.gl.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : GlBudgetAprvService.java
 * @Description : 예산 결재 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.02     황보람         최초생성
 * @ 2013.05.01     오지은         CSR-2013-0290 권한 체크 추가
 *
 * @author 누리생명 회계·결산시스템 개발팀 (황보람)
 * @since 2012.04.02
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface GlBudgetAprvService {

	/**
	 * 예산 결재을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 GlBudgetAprvVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertGlBudgetAprv(GlBudgetAprvVO vo) throws Exception;

	/**
	 * 예산 결재을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 GlBudgetAprvVO
	 * @return void형
	 * @exception Exception
	 */
	void updateGlBudgetAprv(GlBudgetAprvVO vo) throws Exception;

	/**
	 * 예산 결재을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 GlBudgetAprvVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteGlBudgetAprv(GlBudgetAprvVO vo) throws Exception;

	/**
	 * 예산 결재을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 GlBudgetAprvVO
	 * @return 조회한 예산 결재
	 * @exception Exception
	 */
	GlBudgetAprvVO selectGlBudgetAprv(GlBudgetAprvVO vo) throws Exception;

	/**
	 * 예산 결재 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 예산 결재 목록
	 * @exception Exception
	 */
	List<?> selectGlBudgetAprvList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 예산 결재 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 예산 결재 총 갯수
	 * @exception
	 */
	int selectGlBudgetAprvListTotCnt(CmmDefaultVO searchVO);

}
