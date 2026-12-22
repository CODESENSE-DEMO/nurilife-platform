package kr.co.nurilife.fis.gl.service.impl;

import java.util.List;

import kr.co.nurilife.fis.gl.service.GlAccountMonClsVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : GlAccountMonClsDAO.java
 * @Description : 계정과목 월마감에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.19     권혁진         최초생성
 * @ 2017.04.18     박지영         CSR-2017-0789 화면 항목 변경
 * @ 2021.05.10     조은비         CSR-2021-0737 개인정보 마스킹 적용
 *
 * @author 누리생명 회계·결산시스템 개발팀 (권혁진)
 * @since 2012.04.19
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("glAccountMonClsDAO")
public class GlAccountMonClsDAO extends EgovAbstractMapper {

	/**
	 * 계정과목 월마감을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 GlAccountMonClsVO
	 * @exception Exception
	 */
	public void insertGlAccountMonCls(GlAccountMonClsVO vo) throws Exception {
		insert("glAccountMonClsDAO.insertGlAccountMonCls", vo);
	}

	/**
	 * 계정과목 월마감을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 GlAccountMonClsVO
	 * @exception Exception
	 */
	public void updateGlAccountMonCls(GlAccountMonClsVO vo) throws Exception {
		update("glAccountMonClsDAO.updateGlAccountMonCls", vo);
	}

	/**
	 * 계정과목 월마감을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 GlAccountMonClsVO
	 * @exception Exception
	 */
	public void deleteGlAccountMonCls(GlAccountMonClsVO vo) throws Exception {
		delete("glAccountMonClsDAO.deleteGlAccountMonCls", vo);
	}

	/**
	 * 계정과목 월마감을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 GlAccountMonClsVO
	 * @return 조회한 계정과목 월마감
	 * @exception Exception
	 */
	public GlAccountMonClsVO selectGlAccountMonCls(GlAccountMonClsVO vo) throws Exception {
		return (GlAccountMonClsVO) selectOne("glAccountMonClsDAO.selectGlAccountMonCls", vo);
	}

	/**
	 * 계정과목 월마감 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 계정과목 월마감 목록
	 * @exception Exception
	 */
	public List<?> selectGlAccountMonClsList(CmmDefaultVO searchVO) throws Exception {
		return selectList("glAccountMonClsDAO.selectGlAccountMonClsList", searchVO);
	}

	/**
	 * 계정과목 월마감 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 계정과목 월마감 총 갯수
	 * @exception
	 */
	public int selectGlAccountMonClsListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("glAccountMonClsDAO.selectGlAccountMonClsListTotCnt", searchVO);
	}

}
