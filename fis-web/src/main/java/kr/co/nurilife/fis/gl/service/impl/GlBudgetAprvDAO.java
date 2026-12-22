package kr.co.nurilife.fis.gl.service.impl;

import java.util.List;

import kr.co.nurilife.fis.gl.service.GlBudgetAprvVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : GlBudgetAprvDAO.java
 * @Description : 예산 결재에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.20     윤태식         최초생성
 *
 * @author 누리생명 회계·결산시스템 개발팀 (윤태식)
 * @since 2012.04.20
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("glBudgetAprvDAO")
public class GlBudgetAprvDAO extends EgovAbstractMapper {

	/**
	 * 예산 결재을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 GlBudgetAprvVO
	 * @exception Exception
	 */
	public void insertGlBudgetAprv(GlBudgetAprvVO vo) throws Exception {
		insert("glBudgetAprvDAO.insertGlBudgetAprv", vo);
	}

	/**
	 * 예산 결재을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 GlBudgetAprvVO
	 * @exception Exception
	 */
	public void updateGlBudgetAprv(GlBudgetAprvVO vo) throws Exception {
		update("glBudgetAprvDAO.updateGlBudgetAprv", vo);
	}

	/**
	 * 예산 결재을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 GlBudgetAprvVO
	 * @exception Exception
	 */
	public void deleteGlBudgetAprv(GlBudgetAprvVO vo) throws Exception {
		delete("glBudgetAprvDAO.deleteGlBudgetAprv", vo);
	}

	/**
	 * 예산 결재을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 GlBudgetAprvVO
	 * @return 조회한 예산 결재
	 * @exception Exception
	 */
	public GlBudgetAprvVO selectGlBudgetAprv(GlBudgetAprvVO vo) throws Exception {
		return (GlBudgetAprvVO) selectOne("glBudgetAprvDAO.selectGlBudgetAprv", vo);
	}

	/**
	 * 예산 결재 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 예산 결재 목록
	 * @exception Exception
	 */
	public List<?> selectGlBudgetAprvList(CmmDefaultVO searchVO) throws Exception {
		return selectList("glBudgetAprvDAO.selectGlBudgetAprvList", searchVO);
	}

	/**
	 * 예산 결재 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 예산 결재 총 갯수
	 * @exception
	 */
	public int selectGlBudgetAprvListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("glBudgetAprvDAO.selectGlBudgetAprvListTotCnt", searchVO);
	}

}
