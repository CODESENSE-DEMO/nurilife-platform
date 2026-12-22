package kr.co.nurilife.fis.gl.service.impl;

import java.util.List;

import kr.co.nurilife.fis.gl.service.GlClosingReconVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : GlClosingReconDAO.java
 * @Description : 결산작업 대사에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.19     최동욱         최초생성
 * @ 2020.03.06     황보람         CSR-2020-0838 조회조건 추가
 *
 * @author 누리생명 회계·결산시스템 개발팀 (최동욱)
 * @since 2012.04.19
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("glClosingReconDAO")
public class GlClosingReconDAO extends EgovAbstractMapper {

	/**
	 * 결산작업 대사을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 GlClosingReconVO
	 * @exception Exception
	 */
	public void insertGlClosingRecon(GlClosingReconVO vo) throws Exception {
		insert("glClosingReconDAO.insertGlClosingRecon", vo);
	}

	/**
	 * 결산작업 대사을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 GlClosingReconVO
	 * @exception Exception
	 */
	public void updateGlClosingRecon(GlClosingReconVO vo) throws Exception {
		update("glClosingReconDAO.updateGlClosingRecon", vo);
	}

	/**
	 * 결산작업 대사을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 GlClosingReconVO
	 * @exception Exception
	 */
	public void deleteGlClosingRecon(GlClosingReconVO vo) throws Exception {
		delete("glClosingReconDAO.deleteGlClosingRecon", vo);
	}

	/**
	 * 결산작업 대사을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 GlClosingReconVO
	 * @return 조회한 결산작업 대사
	 * @exception Exception
	 */
	public GlClosingReconVO selectGlClosingRecon(GlClosingReconVO vo) throws Exception {
		return (GlClosingReconVO) selectOne("glClosingReconDAO.selectGlClosingRecon", vo);
	}

	/**
	 * 결산작업 대사 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 결산작업 대사 목록
	 * @exception Exception
	 */
	public List<?> selectGlClosingReconList(CmmDefaultVO searchVO) throws Exception {
		return selectList("glClosingReconDAO.selectGlClosingReconList", searchVO);
	}

	/**
	 * 결산작업 대사 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 결산작업 대사 총 갯수
	 * @exception
	 */
	public int selectGlClosingReconListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("glClosingReconDAO.selectGlClosingReconListTotCnt", searchVO);
	}

}
