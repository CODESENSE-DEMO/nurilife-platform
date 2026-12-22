package kr.co.nurilife.fis.gl.service.impl;

import java.util.List;

import kr.co.nurilife.fis.gl.service.GlBudgetMonClsVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : GlBudgetMonClsDAO.java
 * @Description : 예산 월마감에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.05     서준호         최초생성
 * @ 2020.08.14     오지은         CSR-2020-0757 페이징 오류 수정
 *
 * @author 누리생명 회계·결산시스템 개발팀 (서준호)
 * @since 2012.04.05
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("glBudgetMonClsDAO")
public class GlBudgetMonClsDAO extends EgovAbstractMapper {

	/**
	 * 예산 월마감을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 GlBudgetMonClsVO
	 * @exception Exception
	 */
	public void insertGlBudgetMonCls(GlBudgetMonClsVO vo) throws Exception {
		insert("glBudgetMonClsDAO.insertGlBudgetMonCls", vo);
	}

	/**
	 * 예산 월마감을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 GlBudgetMonClsVO
	 * @exception Exception
	 */
	public void updateGlBudgetMonCls(GlBudgetMonClsVO vo) throws Exception {
		update("glBudgetMonClsDAO.updateGlBudgetMonCls", vo);
	}

	/**
	 * 예산 월마감을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 GlBudgetMonClsVO
	 * @exception Exception
	 */
	public void deleteGlBudgetMonCls(GlBudgetMonClsVO vo) throws Exception {
		delete("glBudgetMonClsDAO.deleteGlBudgetMonCls", vo);
	}

	/**
	 * 예산 월마감을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 GlBudgetMonClsVO
	 * @return 조회한 예산 월마감
	 * @exception Exception
	 */
	public GlBudgetMonClsVO selectGlBudgetMonCls(GlBudgetMonClsVO vo) throws Exception {
		return (GlBudgetMonClsVO) selectOne("glBudgetMonClsDAO.selectGlBudgetMonCls", vo);
	}

	/**
	 * 예산 월마감 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 예산 월마감 목록
	 * @exception Exception
	 */
	public List<?> selectGlBudgetMonClsList(CmmDefaultVO searchVO) throws Exception {
		return selectList("glBudgetMonClsDAO.selectGlBudgetMonClsList", searchVO);
	}

	/**
	 * 예산 월마감 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 예산 월마감 총 갯수
	 * @exception
	 */
	public int selectGlBudgetMonClsListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("glBudgetMonClsDAO.selectGlBudgetMonClsListTotCnt", searchVO);
	}

}
