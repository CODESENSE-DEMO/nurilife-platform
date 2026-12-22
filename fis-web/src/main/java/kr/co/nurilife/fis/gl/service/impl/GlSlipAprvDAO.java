package kr.co.nurilife.fis.gl.service.impl;

import java.util.List;

import kr.co.nurilife.fis.gl.service.GlSlipAprvVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : GlSlipAprvDAO.java
 * @Description : 회계전표 결재에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.26     서준호         최초생성
 * @ 2020.02.11     조은비         CSR-2020-0504 검색조건 기본값 변경
 * @ 2020.02.23     임재현         CSR-2020-0003 조회조건 추가
 * @ 2022.09.02     정수진         CSR-2022-0709 예외처리 보완
 *
 * @author 누리생명 회계·결산시스템 개발팀 (서준호)
 * @since 2012.04.26
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("glSlipAprvDAO")
public class GlSlipAprvDAO extends EgovAbstractMapper {

	/**
	 * 회계전표 결재을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 GlSlipAprvVO
	 * @exception Exception
	 */
	public void insertGlSlipAprv(GlSlipAprvVO vo) throws Exception {
		insert("glSlipAprvDAO.insertGlSlipAprv", vo);
	}

	/**
	 * 회계전표 결재을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 GlSlipAprvVO
	 * @exception Exception
	 */
	public void updateGlSlipAprv(GlSlipAprvVO vo) throws Exception {
		update("glSlipAprvDAO.updateGlSlipAprv", vo);
	}

	/**
	 * 회계전표 결재을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 GlSlipAprvVO
	 * @exception Exception
	 */
	public void deleteGlSlipAprv(GlSlipAprvVO vo) throws Exception {
		delete("glSlipAprvDAO.deleteGlSlipAprv", vo);
	}

	/**
	 * 회계전표 결재을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 GlSlipAprvVO
	 * @return 조회한 회계전표 결재
	 * @exception Exception
	 */
	public GlSlipAprvVO selectGlSlipAprv(GlSlipAprvVO vo) throws Exception {
		return (GlSlipAprvVO) selectOne("glSlipAprvDAO.selectGlSlipAprv", vo);
	}

	/**
	 * 회계전표 결재 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 회계전표 결재 목록
	 * @exception Exception
	 */
	public List<?> selectGlSlipAprvList(CmmDefaultVO searchVO) throws Exception {
		return selectList("glSlipAprvDAO.selectGlSlipAprvList", searchVO);
	}

	/**
	 * 회계전표 결재 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 회계전표 결재 총 갯수
	 * @exception
	 */
	public int selectGlSlipAprvListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("glSlipAprvDAO.selectGlSlipAprvListTotCnt", searchVO);
	}

}
