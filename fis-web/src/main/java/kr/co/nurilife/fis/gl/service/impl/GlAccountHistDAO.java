package kr.co.nurilife.fis.gl.service.impl;

import java.util.List;

import kr.co.nurilife.fis.gl.service.GlAccountHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : GlAccountHistDAO.java
 * @Description : 계정과목 변경이력에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.18     한승우         최초생성
 * @ 2021.05.18     서준호         CSR-2021-0414 정렬순서 변경
 *
 * @author 누리생명 회계·결산시스템 개발팀 (한승우)
 * @since 2012.04.18
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("glAccountHistDAO")
public class GlAccountHistDAO extends EgovAbstractMapper {

	/**
	 * 계정과목 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 GlAccountHistVO
	 * @exception Exception
	 */
	public void insertGlAccountHist(GlAccountHistVO vo) throws Exception {
		insert("glAccountHistDAO.insertGlAccountHist", vo);
	}

	/**
	 * 계정과목 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 GlAccountHistVO
	 * @exception Exception
	 */
	public void updateGlAccountHist(GlAccountHistVO vo) throws Exception {
		update("glAccountHistDAO.updateGlAccountHist", vo);
	}

	/**
	 * 계정과목 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 GlAccountHistVO
	 * @exception Exception
	 */
	public void deleteGlAccountHist(GlAccountHistVO vo) throws Exception {
		delete("glAccountHistDAO.deleteGlAccountHist", vo);
	}

	/**
	 * 계정과목 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 GlAccountHistVO
	 * @return 조회한 계정과목 변경이력
	 * @exception Exception
	 */
	public GlAccountHistVO selectGlAccountHist(GlAccountHistVO vo) throws Exception {
		return (GlAccountHistVO) selectOne("glAccountHistDAO.selectGlAccountHist", vo);
	}

	/**
	 * 계정과목 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 계정과목 변경이력 목록
	 * @exception Exception
	 */
	public List<?> selectGlAccountHistList(CmmDefaultVO searchVO) throws Exception {
		return selectList("glAccountHistDAO.selectGlAccountHistList", searchVO);
	}

	/**
	 * 계정과목 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 계정과목 변경이력 총 갯수
	 * @exception
	 */
	public int selectGlAccountHistListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("glAccountHistDAO.selectGlAccountHistListTotCnt", searchVO);
	}

}
