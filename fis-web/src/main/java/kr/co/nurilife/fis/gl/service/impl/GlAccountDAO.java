package kr.co.nurilife.fis.gl.service.impl;

import java.util.List;

import kr.co.nurilife.fis.gl.service.GlAccountVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : GlAccountDAO.java
 * @Description : 계정과목에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.17     장혜린         최초생성
 * @ 2016.11.27     이정민         CSR-2016-0264 예외처리 보완
 * @ 2018.09.20     이정민         CSR-2018-0602 페이징 오류 수정
 * @ 2021.03.13     오지은         CSR-2021-0718 페이징 오류 수정
 * @ 2023.12.15     권혁진         CSR-2023-0637 권한 체크 추가
 *
 * @author 누리생명 회계·결산시스템 개발팀 (장혜린)
 * @since 2012.04.17
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("glAccountDAO")
public class GlAccountDAO extends EgovAbstractMapper {

	/**
	 * 계정과목을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 GlAccountVO
	 * @exception Exception
	 */
	public void insertGlAccount(GlAccountVO vo) throws Exception {
		insert("glAccountDAO.insertGlAccount", vo);
	}

	/**
	 * 계정과목을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 GlAccountVO
	 * @exception Exception
	 */
	public void updateGlAccount(GlAccountVO vo) throws Exception {
		update("glAccountDAO.updateGlAccount", vo);
	}

	/**
	 * 계정과목을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 GlAccountVO
	 * @exception Exception
	 */
	public void deleteGlAccount(GlAccountVO vo) throws Exception {
		delete("glAccountDAO.deleteGlAccount", vo);
	}

	/**
	 * 계정과목을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 GlAccountVO
	 * @return 조회한 계정과목
	 * @exception Exception
	 */
	public GlAccountVO selectGlAccount(GlAccountVO vo) throws Exception {
		return (GlAccountVO) selectOne("glAccountDAO.selectGlAccount", vo);
	}

	/**
	 * 계정과목 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 계정과목 목록
	 * @exception Exception
	 */
	public List<?> selectGlAccountList(CmmDefaultVO searchVO) throws Exception {
		return selectList("glAccountDAO.selectGlAccountList", searchVO);
	}

	/**
	 * 계정과목 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 계정과목 총 갯수
	 * @exception
	 */
	public int selectGlAccountListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("glAccountDAO.selectGlAccountListTotCnt", searchVO);
	}

}
