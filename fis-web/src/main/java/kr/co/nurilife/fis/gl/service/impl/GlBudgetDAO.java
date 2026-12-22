package kr.co.nurilife.fis.gl.service.impl;

import java.util.List;

import kr.co.nurilife.fis.gl.service.GlBudgetVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : GlBudgetDAO.java
 * @Description : 예산에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.12     김성훈         최초생성
 * @ 2023.08.27     조은비         CSR-2023-0400 화면 항목 변경
 *
 * @author 누리생명 회계·결산시스템 개발팀 (김성훈)
 * @since 2012.04.12
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("glBudgetDAO")
public class GlBudgetDAO extends EgovAbstractMapper {

	/**
	 * 예산을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 GlBudgetVO
	 * @exception Exception
	 */
	public void insertGlBudget(GlBudgetVO vo) throws Exception {
		insert("glBudgetDAO.insertGlBudget", vo);
	}

	/**
	 * 예산을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 GlBudgetVO
	 * @exception Exception
	 */
	public void updateGlBudget(GlBudgetVO vo) throws Exception {
		update("glBudgetDAO.updateGlBudget", vo);
	}

	/**
	 * 예산을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 GlBudgetVO
	 * @exception Exception
	 */
	public void deleteGlBudget(GlBudgetVO vo) throws Exception {
		delete("glBudgetDAO.deleteGlBudget", vo);
	}

	/**
	 * 예산을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 GlBudgetVO
	 * @return 조회한 예산
	 * @exception Exception
	 */
	public GlBudgetVO selectGlBudget(GlBudgetVO vo) throws Exception {
		return (GlBudgetVO) selectOne("glBudgetDAO.selectGlBudget", vo);
	}

	/**
	 * 예산 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 예산 목록
	 * @exception Exception
	 */
	public List<?> selectGlBudgetList(CmmDefaultVO searchVO) throws Exception {
		return selectList("glBudgetDAO.selectGlBudgetList", searchVO);
	}

	/**
	 * 예산 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 예산 총 갯수
	 * @exception
	 */
	public int selectGlBudgetListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("glBudgetDAO.selectGlBudgetListTotCnt", searchVO);
	}

}
