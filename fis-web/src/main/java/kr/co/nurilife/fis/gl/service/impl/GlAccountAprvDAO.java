package kr.co.nurilife.fis.gl.service.impl;

import java.util.List;

import kr.co.nurilife.fis.gl.service.GlAccountAprvVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : GlAccountAprvDAO.java
 * @Description : 계정과목 결재에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.22     김성훈         최초생성
 * @ 2014.12.26     이정민         CSR-2014-0357 검색조건 기본값 변경
 * @ 2020.07.12     황보람         CSR-2020-0394 불필요 로그 정리
 *
 * @author 누리생명 회계·결산시스템 개발팀 (김성훈)
 * @since 2012.04.22
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("glAccountAprvDAO")
public class GlAccountAprvDAO extends EgovAbstractMapper {

	/**
	 * 계정과목 결재을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 GlAccountAprvVO
	 * @exception Exception
	 */
	public void insertGlAccountAprv(GlAccountAprvVO vo) throws Exception {
		insert("glAccountAprvDAO.insertGlAccountAprv", vo);
	}

	/**
	 * 계정과목 결재을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 GlAccountAprvVO
	 * @exception Exception
	 */
	public void updateGlAccountAprv(GlAccountAprvVO vo) throws Exception {
		update("glAccountAprvDAO.updateGlAccountAprv", vo);
	}

	/**
	 * 계정과목 결재을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 GlAccountAprvVO
	 * @exception Exception
	 */
	public void deleteGlAccountAprv(GlAccountAprvVO vo) throws Exception {
		delete("glAccountAprvDAO.deleteGlAccountAprv", vo);
	}

	/**
	 * 계정과목 결재을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 GlAccountAprvVO
	 * @return 조회한 계정과목 결재
	 * @exception Exception
	 */
	public GlAccountAprvVO selectGlAccountAprv(GlAccountAprvVO vo) throws Exception {
		return (GlAccountAprvVO) selectOne("glAccountAprvDAO.selectGlAccountAprv", vo);
	}

	/**
	 * 계정과목 결재 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 계정과목 결재 목록
	 * @exception Exception
	 */
	public List<?> selectGlAccountAprvList(CmmDefaultVO searchVO) throws Exception {
		return selectList("glAccountAprvDAO.selectGlAccountAprvList", searchVO);
	}

	/**
	 * 계정과목 결재 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 계정과목 결재 총 갯수
	 * @exception
	 */
	public int selectGlAccountAprvListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("glAccountAprvDAO.selectGlAccountAprvListTotCnt", searchVO);
	}

}
