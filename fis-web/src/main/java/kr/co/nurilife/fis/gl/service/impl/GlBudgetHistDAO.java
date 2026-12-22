package kr.co.nurilife.fis.gl.service.impl;

import java.util.List;

import kr.co.nurilife.fis.gl.service.GlBudgetHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : GlBudgetHistDAO.java
 * @Description : 예산 변경이력에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.26     황보람         최초생성
 * @ 2013.10.24     황보람         CSR-2013-0267 컬럼 추가에 따른 수정
 * @ 2013.12.23     황보람         CSR-2013-0419 예외처리 보완
 *
 * @author 누리생명 회계·결산시스템 개발팀 (황보람)
 * @since 2012.04.26
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("glBudgetHistDAO")
public class GlBudgetHistDAO extends EgovAbstractMapper {

	/**
	 * 예산 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 GlBudgetHistVO
	 * @exception Exception
	 */
	public void insertGlBudgetHist(GlBudgetHistVO vo) throws Exception {
		insert("glBudgetHistDAO.insertGlBudgetHist", vo);
	}

	/**
	 * 예산 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 GlBudgetHistVO
	 * @exception Exception
	 */
	public void updateGlBudgetHist(GlBudgetHistVO vo) throws Exception {
		update("glBudgetHistDAO.updateGlBudgetHist", vo);
	}

	/**
	 * 예산 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 GlBudgetHistVO
	 * @exception Exception
	 */
	public void deleteGlBudgetHist(GlBudgetHistVO vo) throws Exception {
		delete("glBudgetHistDAO.deleteGlBudgetHist", vo);
	}

	/**
	 * 예산 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 GlBudgetHistVO
	 * @return 조회한 예산 변경이력
	 * @exception Exception
	 */
	public GlBudgetHistVO selectGlBudgetHist(GlBudgetHistVO vo) throws Exception {
		return (GlBudgetHistVO) selectOne("glBudgetHistDAO.selectGlBudgetHist", vo);
	}

	/**
	 * 예산 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 예산 변경이력 목록
	 * @exception Exception
	 */
	public List<?> selectGlBudgetHistList(CmmDefaultVO searchVO) throws Exception {
		return selectList("glBudgetHistDAO.selectGlBudgetHistList", searchVO);
	}

	/**
	 * 예산 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 예산 변경이력 총 갯수
	 * @exception
	 */
	public int selectGlBudgetHistListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("glBudgetHistDAO.selectGlBudgetHistListTotCnt", searchVO);
	}

}
