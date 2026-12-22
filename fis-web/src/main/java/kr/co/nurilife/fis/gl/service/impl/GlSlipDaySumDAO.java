package kr.co.nurilife.fis.gl.service.impl;

import java.util.List;

import kr.co.nurilife.fis.gl.service.GlSlipDaySumVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : GlSlipDaySumDAO.java
 * @Description : 회계전표 일집계에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.16     조은비         최초생성
 * @ 2018.11.18     조은비         CSR-2018-0337 권한 체크 추가
 * @ 2020.02.06     김성훈         CSR-2020-0300 상품 개정 반영
 *
 * @author 누리생명 회계·결산시스템 개발팀 (조은비)
 * @since 2012.04.16
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("glSlipDaySumDAO")
public class GlSlipDaySumDAO extends EgovAbstractMapper {

	/**
	 * 회계전표 일집계을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 GlSlipDaySumVO
	 * @exception Exception
	 */
	public void insertGlSlipDaySum(GlSlipDaySumVO vo) throws Exception {
		insert("glSlipDaySumDAO.insertGlSlipDaySum", vo);
	}

	/**
	 * 회계전표 일집계을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 GlSlipDaySumVO
	 * @exception Exception
	 */
	public void updateGlSlipDaySum(GlSlipDaySumVO vo) throws Exception {
		update("glSlipDaySumDAO.updateGlSlipDaySum", vo);
	}

	/**
	 * 회계전표 일집계을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 GlSlipDaySumVO
	 * @exception Exception
	 */
	public void deleteGlSlipDaySum(GlSlipDaySumVO vo) throws Exception {
		delete("glSlipDaySumDAO.deleteGlSlipDaySum", vo);
	}

	/**
	 * 회계전표 일집계을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 GlSlipDaySumVO
	 * @return 조회한 회계전표 일집계
	 * @exception Exception
	 */
	public GlSlipDaySumVO selectGlSlipDaySum(GlSlipDaySumVO vo) throws Exception {
		return (GlSlipDaySumVO) selectOne("glSlipDaySumDAO.selectGlSlipDaySum", vo);
	}

	/**
	 * 회계전표 일집계 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 회계전표 일집계 목록
	 * @exception Exception
	 */
	public List<?> selectGlSlipDaySumList(CmmDefaultVO searchVO) throws Exception {
		return selectList("glSlipDaySumDAO.selectGlSlipDaySumList", searchVO);
	}

	/**
	 * 회계전표 일집계 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 회계전표 일집계 총 갯수
	 * @exception
	 */
	public int selectGlSlipDaySumListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("glSlipDaySumDAO.selectGlSlipDaySumListTotCnt", searchVO);
	}

}
