package kr.co.nurilife.fis.gl.service.impl;

import java.util.List;

import kr.co.nurilife.fis.gl.service.GlClosingAprvVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : GlClosingAprvDAO.java
 * @Description : 결산작업 결재에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.19     권혁진         최초생성
 *
 * @author 누리생명 회계·결산시스템 개발팀 (권혁진)
 * @since 2012.04.19
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("glClosingAprvDAO")
public class GlClosingAprvDAO extends EgovAbstractMapper {

	/**
	 * 결산작업 결재을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 GlClosingAprvVO
	 * @exception Exception
	 */
	public void insertGlClosingAprv(GlClosingAprvVO vo) throws Exception {
		insert("glClosingAprvDAO.insertGlClosingAprv", vo);
	}

	/**
	 * 결산작업 결재을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 GlClosingAprvVO
	 * @exception Exception
	 */
	public void updateGlClosingAprv(GlClosingAprvVO vo) throws Exception {
		update("glClosingAprvDAO.updateGlClosingAprv", vo);
	}

	/**
	 * 결산작업 결재을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 GlClosingAprvVO
	 * @exception Exception
	 */
	public void deleteGlClosingAprv(GlClosingAprvVO vo) throws Exception {
		delete("glClosingAprvDAO.deleteGlClosingAprv", vo);
	}

	/**
	 * 결산작업 결재을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 GlClosingAprvVO
	 * @return 조회한 결산작업 결재
	 * @exception Exception
	 */
	public GlClosingAprvVO selectGlClosingAprv(GlClosingAprvVO vo) throws Exception {
		return (GlClosingAprvVO) selectOne("glClosingAprvDAO.selectGlClosingAprv", vo);
	}

	/**
	 * 결산작업 결재 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 결산작업 결재 목록
	 * @exception Exception
	 */
	public List<?> selectGlClosingAprvList(CmmDefaultVO searchVO) throws Exception {
		return selectList("glClosingAprvDAO.selectGlClosingAprvList", searchVO);
	}

	/**
	 * 결산작업 결재 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 결산작업 결재 총 갯수
	 * @exception
	 */
	public int selectGlClosingAprvListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("glClosingAprvDAO.selectGlClosingAprvListTotCnt", searchVO);
	}

}
