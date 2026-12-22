package kr.co.nurilife.fis.gl.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : GlBudgetMonClsService.java
 * @Description : 예산 월마감 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.13     서준호         최초생성
 * @ 2014.05.15     한승우         CSR-2014-0368 권한 체크 추가
 * @ 2018.10.02     한승우         CSR-2018-0224 권한 체크 추가
 * @ 2023.03.12     신미경         CSR-2023-0163 조회조건 추가
 *
 * @author 누리생명 회계·결산시스템 개발팀 (서준호)
 * @since 2012.04.13
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface GlBudgetMonClsService {

	/**
	 * 예산 월마감을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 GlBudgetMonClsVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertGlBudgetMonCls(GlBudgetMonClsVO vo) throws Exception;

	/**
	 * 예산 월마감을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 GlBudgetMonClsVO
	 * @return void형
	 * @exception Exception
	 */
	void updateGlBudgetMonCls(GlBudgetMonClsVO vo) throws Exception;

	/**
	 * 예산 월마감을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 GlBudgetMonClsVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteGlBudgetMonCls(GlBudgetMonClsVO vo) throws Exception;

	/**
	 * 예산 월마감을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 GlBudgetMonClsVO
	 * @return 조회한 예산 월마감
	 * @exception Exception
	 */
	GlBudgetMonClsVO selectGlBudgetMonCls(GlBudgetMonClsVO vo) throws Exception;

	/**
	 * 예산 월마감 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 예산 월마감 목록
	 * @exception Exception
	 */
	List<?> selectGlBudgetMonClsList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 예산 월마감 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 예산 월마감 총 갯수
	 * @exception
	 */
	int selectGlBudgetMonClsListTotCnt(CmmDefaultVO searchVO);

}
