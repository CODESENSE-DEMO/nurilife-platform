package kr.co.nurilife.fis.gl.service.impl;

import java.util.List;

import kr.co.nurilife.fis.gl.service.GlSlipDtlVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : GlSlipDtlDAO.java
 * @Description : 회계전표 상세에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.06     박지영         최초생성
 * @ 2017.04.02     정수진         CSR-2017-0692 정렬순서 변경
 *
 * @author 누리생명 회계·결산시스템 개발팀 (박지영)
 * @since 2012.04.06
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("glSlipDtlDAO")
public class GlSlipDtlDAO extends EgovAbstractMapper {

	/**
	 * 회계전표 상세을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 GlSlipDtlVO
	 * @exception Exception
	 */
	public void insertGlSlipDtl(GlSlipDtlVO vo) throws Exception {
		insert("glSlipDtlDAO.insertGlSlipDtl", vo);
	}

	/**
	 * 회계전표 상세을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 GlSlipDtlVO
	 * @exception Exception
	 */
	public void updateGlSlipDtl(GlSlipDtlVO vo) throws Exception {
		update("glSlipDtlDAO.updateGlSlipDtl", vo);
	}

	/**
	 * 회계전표 상세을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 GlSlipDtlVO
	 * @exception Exception
	 */
	public void deleteGlSlipDtl(GlSlipDtlVO vo) throws Exception {
		delete("glSlipDtlDAO.deleteGlSlipDtl", vo);
	}

	/**
	 * 회계전표 상세을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 GlSlipDtlVO
	 * @return 조회한 회계전표 상세
	 * @exception Exception
	 */
	public GlSlipDtlVO selectGlSlipDtl(GlSlipDtlVO vo) throws Exception {
		return (GlSlipDtlVO) selectOne("glSlipDtlDAO.selectGlSlipDtl", vo);
	}

	/**
	 * 회계전표 상세 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 회계전표 상세 목록
	 * @exception Exception
	 */
	public List<?> selectGlSlipDtlList(CmmDefaultVO searchVO) throws Exception {
		return selectList("glSlipDtlDAO.selectGlSlipDtlList", searchVO);
	}

	/**
	 * 회계전표 상세 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 회계전표 상세 총 갯수
	 * @exception
	 */
	public int selectGlSlipDtlListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("glSlipDtlDAO.selectGlSlipDtlListTotCnt", searchVO);
	}

}
