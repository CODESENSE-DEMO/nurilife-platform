package kr.co.nurilife.fis.gl.service.impl;

import java.util.List;

import kr.co.nurilife.fis.gl.service.GlClosingVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : GlClosingDAO.java
 * @Description : 결산작업에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.09     조은비         최초생성
 * @ 2016.07.02     서준호         CSR-2016-0572 차세대 전환 대응
 * @ 2022.04.22     권혁진         CSR-2022-0255 조회조건 추가
 *
 * @author 누리생명 회계·결산시스템 개발팀 (조은비)
 * @since 2012.04.09
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("glClosingDAO")
public class GlClosingDAO extends EgovAbstractMapper {

	/**
	 * 결산작업을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 GlClosingVO
	 * @exception Exception
	 */
	public void insertGlClosing(GlClosingVO vo) throws Exception {
		insert("glClosingDAO.insertGlClosing", vo);
	}

	/**
	 * 결산작업을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 GlClosingVO
	 * @exception Exception
	 */
	public void updateGlClosing(GlClosingVO vo) throws Exception {
		update("glClosingDAO.updateGlClosing", vo);
	}

	/**
	 * 결산작업을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 GlClosingVO
	 * @exception Exception
	 */
	public void deleteGlClosing(GlClosingVO vo) throws Exception {
		delete("glClosingDAO.deleteGlClosing", vo);
	}

	/**
	 * 결산작업을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 GlClosingVO
	 * @return 조회한 결산작업
	 * @exception Exception
	 */
	public GlClosingVO selectGlClosing(GlClosingVO vo) throws Exception {
		return (GlClosingVO) selectOne("glClosingDAO.selectGlClosing", vo);
	}

	/**
	 * 결산작업 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 결산작업 목록
	 * @exception Exception
	 */
	public List<?> selectGlClosingList(CmmDefaultVO searchVO) throws Exception {
		return selectList("glClosingDAO.selectGlClosingList", searchVO);
	}

	/**
	 * 결산작업 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 결산작업 총 갯수
	 * @exception
	 */
	public int selectGlClosingListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("glClosingDAO.selectGlClosingListTotCnt", searchVO);
	}

}
