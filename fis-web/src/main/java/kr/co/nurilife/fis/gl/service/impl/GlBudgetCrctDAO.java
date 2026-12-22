package kr.co.nurilife.fis.gl.service.impl;

import java.util.List;

import kr.co.nurilife.fis.gl.service.GlBudgetCrctVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : GlBudgetCrctDAO.java
 * @Description : 예산 정정에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.12     임재현         최초생성
 * @ 2016.12.07     정수진         CSR-2016-0761 화면 항목 변경
 * @ 2017.07.09     권혁진         CSR-2017-0203 상품 개정 반영
 * @ 2023.01.03     장혜린         CSR-2023-0750 신규 상품 대응
 * @ 2024.03.18     이정민         CSR-2024-0044 정렬순서 변경
 *
 * @author 누리생명 회계·결산시스템 개발팀 (임재현)
 * @since 2012.04.12
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("glBudgetCrctDAO")
public class GlBudgetCrctDAO extends EgovAbstractMapper {

	/**
	 * 예산 정정을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 GlBudgetCrctVO
	 * @exception Exception
	 */
	public void insertGlBudgetCrct(GlBudgetCrctVO vo) throws Exception {
		insert("glBudgetCrctDAO.insertGlBudgetCrct", vo);
	}

	/**
	 * 예산 정정을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 GlBudgetCrctVO
	 * @exception Exception
	 */
	public void updateGlBudgetCrct(GlBudgetCrctVO vo) throws Exception {
		update("glBudgetCrctDAO.updateGlBudgetCrct", vo);
	}

	/**
	 * 예산 정정을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 GlBudgetCrctVO
	 * @exception Exception
	 */
	public void deleteGlBudgetCrct(GlBudgetCrctVO vo) throws Exception {
		delete("glBudgetCrctDAO.deleteGlBudgetCrct", vo);
	}

	/**
	 * 예산 정정을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 GlBudgetCrctVO
	 * @return 조회한 예산 정정
	 * @exception Exception
	 */
	public GlBudgetCrctVO selectGlBudgetCrct(GlBudgetCrctVO vo) throws Exception {
		return (GlBudgetCrctVO) selectOne("glBudgetCrctDAO.selectGlBudgetCrct", vo);
	}

	/**
	 * 예산 정정 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 예산 정정 목록
	 * @exception Exception
	 */
	public List<?> selectGlBudgetCrctList(CmmDefaultVO searchVO) throws Exception {
		return selectList("glBudgetCrctDAO.selectGlBudgetCrctList", searchVO);
	}

	/**
	 * 예산 정정 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 예산 정정 총 갯수
	 * @exception
	 */
	public int selectGlBudgetCrctListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("glBudgetCrctDAO.selectGlBudgetCrctListTotCnt", searchVO);
	}

}
