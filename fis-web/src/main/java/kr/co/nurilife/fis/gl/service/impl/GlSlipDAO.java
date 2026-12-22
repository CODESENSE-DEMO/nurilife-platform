package kr.co.nurilife.fis.gl.service.impl;

import java.util.List;

import kr.co.nurilife.fis.gl.service.GlSlipVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : GlSlipDAO.java
 * @Description : 회계전표에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.28     장혜린         최초생성
 *
 * @author 누리생명 회계·결산시스템 개발팀 (장혜린)
 * @since 2012.04.28
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("glSlipDAO")
public class GlSlipDAO extends EgovAbstractMapper {

	/**
	 * 회계전표을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 GlSlipVO
	 * @exception Exception
	 */
	public void insertGlSlip(GlSlipVO vo) throws Exception {
		insert("glSlipDAO.insertGlSlip", vo);
	}

	/**
	 * 회계전표을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 GlSlipVO
	 * @exception Exception
	 */
	public void updateGlSlip(GlSlipVO vo) throws Exception {
		update("glSlipDAO.updateGlSlip", vo);
	}

	/**
	 * 회계전표을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 GlSlipVO
	 * @exception Exception
	 */
	public void deleteGlSlip(GlSlipVO vo) throws Exception {
		delete("glSlipDAO.deleteGlSlip", vo);
	}

	/**
	 * 회계전표을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 GlSlipVO
	 * @return 조회한 회계전표
	 * @exception Exception
	 */
	public GlSlipVO selectGlSlip(GlSlipVO vo) throws Exception {
		return (GlSlipVO) selectOne("glSlipDAO.selectGlSlip", vo);
	}

	/**
	 * 회계전표 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 회계전표 목록
	 * @exception Exception
	 */
	public List<?> selectGlSlipList(CmmDefaultVO searchVO) throws Exception {
		return selectList("glSlipDAO.selectGlSlipList", searchVO);
	}

	/**
	 * 회계전표 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 회계전표 총 갯수
	 * @exception
	 */
	public int selectGlSlipListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("glSlipDAO.selectGlSlipListTotCnt", searchVO);
	}

}
