package kr.co.nurilife.fis.gl.service.impl;

import java.util.List;

import kr.co.nurilife.fis.gl.service.GlAccountCrctVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : GlAccountCrctDAO.java
 * @Description : 계정과목 정정에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.25     이정민         최초생성
 * @ 2018.12.05     최동욱         CSR-2018-0214 신규 상품 대응
 * @ 2024.04.05     권혁진         CSR-2024-0492 개인정보 마스킹 적용
 *
 * @author 누리생명 회계·결산시스템 개발팀 (이정민)
 * @since 2012.04.25
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("glAccountCrctDAO")
public class GlAccountCrctDAO extends EgovAbstractMapper {

	/**
	 * 계정과목 정정을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 GlAccountCrctVO
	 * @exception Exception
	 */
	public void insertGlAccountCrct(GlAccountCrctVO vo) throws Exception {
		insert("glAccountCrctDAO.insertGlAccountCrct", vo);
	}

	/**
	 * 계정과목 정정을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 GlAccountCrctVO
	 * @exception Exception
	 */
	public void updateGlAccountCrct(GlAccountCrctVO vo) throws Exception {
		update("glAccountCrctDAO.updateGlAccountCrct", vo);
	}

	/**
	 * 계정과목 정정을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 GlAccountCrctVO
	 * @exception Exception
	 */
	public void deleteGlAccountCrct(GlAccountCrctVO vo) throws Exception {
		delete("glAccountCrctDAO.deleteGlAccountCrct", vo);
	}

	/**
	 * 계정과목 정정을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 GlAccountCrctVO
	 * @return 조회한 계정과목 정정
	 * @exception Exception
	 */
	public GlAccountCrctVO selectGlAccountCrct(GlAccountCrctVO vo) throws Exception {
		return (GlAccountCrctVO) selectOne("glAccountCrctDAO.selectGlAccountCrct", vo);
	}

	/**
	 * 계정과목 정정 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 계정과목 정정 목록
	 * @exception Exception
	 */
	public List<?> selectGlAccountCrctList(CmmDefaultVO searchVO) throws Exception {
		return selectList("glAccountCrctDAO.selectGlAccountCrctList", searchVO);
	}

	/**
	 * 계정과목 정정 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 계정과목 정정 총 갯수
	 * @exception
	 */
	public int selectGlAccountCrctListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("glAccountCrctDAO.selectGlAccountCrctListTotCnt", searchVO);
	}

}
