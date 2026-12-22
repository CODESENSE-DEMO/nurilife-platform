package kr.co.nurilife.fis.gl.service.impl;

import java.util.List;

import kr.co.nurilife.fis.gl.service.GlClosingErrVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : GlClosingErrDAO.java
 * @Description : 결산작업 오류에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.09     오지은         최초생성
 *
 * @author 누리생명 회계·결산시스템 개발팀 (오지은)
 * @since 2012.04.09
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("glClosingErrDAO")
public class GlClosingErrDAO extends EgovAbstractMapper {

	/**
	 * 결산작업 오류을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 GlClosingErrVO
	 * @exception Exception
	 */
	public void insertGlClosingErr(GlClosingErrVO vo) throws Exception {
		insert("glClosingErrDAO.insertGlClosingErr", vo);
	}

	/**
	 * 결산작업 오류을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 GlClosingErrVO
	 * @exception Exception
	 */
	public void updateGlClosingErr(GlClosingErrVO vo) throws Exception {
		update("glClosingErrDAO.updateGlClosingErr", vo);
	}

	/**
	 * 결산작업 오류을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 GlClosingErrVO
	 * @exception Exception
	 */
	public void deleteGlClosingErr(GlClosingErrVO vo) throws Exception {
		delete("glClosingErrDAO.deleteGlClosingErr", vo);
	}

	/**
	 * 결산작업 오류을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 GlClosingErrVO
	 * @return 조회한 결산작업 오류
	 * @exception Exception
	 */
	public GlClosingErrVO selectGlClosingErr(GlClosingErrVO vo) throws Exception {
		return (GlClosingErrVO) selectOne("glClosingErrDAO.selectGlClosingErr", vo);
	}

	/**
	 * 결산작업 오류 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 결산작업 오류 목록
	 * @exception Exception
	 */
	public List<?> selectGlClosingErrList(CmmDefaultVO searchVO) throws Exception {
		return selectList("glClosingErrDAO.selectGlClosingErrList", searchVO);
	}

	/**
	 * 결산작업 오류 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 결산작업 오류 총 갯수
	 * @exception
	 */
	public int selectGlClosingErrListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("glClosingErrDAO.selectGlClosingErrListTotCnt", searchVO);
	}

}
