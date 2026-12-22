package kr.co.nurilife.fis.gl.service.impl;

import java.util.List;

import kr.co.nurilife.fis.gl.service.GlClosingHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : GlClosingHistDAO.java
 * @Description : 결산작업 변경이력에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.09     강민호         최초생성
 * @ 2022.07.24     서준호         CSR-2022-0870 운영 오류 수정
 *
 * @author 누리생명 회계·결산시스템 개발팀 (강민호)
 * @since 2012.04.09
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("glClosingHistDAO")
public class GlClosingHistDAO extends EgovAbstractMapper {

	/**
	 * 결산작업 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 GlClosingHistVO
	 * @exception Exception
	 */
	public void insertGlClosingHist(GlClosingHistVO vo) throws Exception {
		insert("glClosingHistDAO.insertGlClosingHist", vo);
	}

	/**
	 * 결산작업 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 GlClosingHistVO
	 * @exception Exception
	 */
	public void updateGlClosingHist(GlClosingHistVO vo) throws Exception {
		update("glClosingHistDAO.updateGlClosingHist", vo);
	}

	/**
	 * 결산작업 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 GlClosingHistVO
	 * @exception Exception
	 */
	public void deleteGlClosingHist(GlClosingHistVO vo) throws Exception {
		delete("glClosingHistDAO.deleteGlClosingHist", vo);
	}

	/**
	 * 결산작업 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 GlClosingHistVO
	 * @return 조회한 결산작업 변경이력
	 * @exception Exception
	 */
	public GlClosingHistVO selectGlClosingHist(GlClosingHistVO vo) throws Exception {
		return (GlClosingHistVO) selectOne("glClosingHistDAO.selectGlClosingHist", vo);
	}

	/**
	 * 결산작업 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 결산작업 변경이력 목록
	 * @exception Exception
	 */
	public List<?> selectGlClosingHistList(CmmDefaultVO searchVO) throws Exception {
		return selectList("glClosingHistDAO.selectGlClosingHistList", searchVO);
	}

	/**
	 * 결산작업 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 결산작업 변경이력 총 갯수
	 * @exception
	 */
	public int selectGlClosingHistListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("glClosingHistDAO.selectGlClosingHistListTotCnt", searchVO);
	}

}
