package kr.co.nurilife.ccs.cb.service.impl;

import java.util.List;

import kr.co.nurilife.ccs.cb.service.CbIvrFlowVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : CbIvrFlowDAO.java
 * @Description : ARS시나리오에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.24     오지은         최초생성
 *
 * @author 누리생명 콜센터시스템 개발팀 (오지은)
 * @since 2013.09.24
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("cbIvrFlowDAO")
public class CbIvrFlowDAO extends EgovAbstractMapper {

	/**
	 * ARS시나리오을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CbIvrFlowVO
	 * @exception Exception
	 */
	public void insertCbIvrFlow(CbIvrFlowVO vo) throws Exception {
		insert("cbIvrFlowDAO.insertCbIvrFlow", vo);
	}

	/**
	 * ARS시나리오을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CbIvrFlowVO
	 * @exception Exception
	 */
	public void updateCbIvrFlow(CbIvrFlowVO vo) throws Exception {
		update("cbIvrFlowDAO.updateCbIvrFlow", vo);
	}

	/**
	 * ARS시나리오을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CbIvrFlowVO
	 * @exception Exception
	 */
	public void deleteCbIvrFlow(CbIvrFlowVO vo) throws Exception {
		delete("cbIvrFlowDAO.deleteCbIvrFlow", vo);
	}

	/**
	 * ARS시나리오을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CbIvrFlowVO
	 * @return 조회한 ARS시나리오
	 * @exception Exception
	 */
	public CbIvrFlowVO selectCbIvrFlow(CbIvrFlowVO vo) throws Exception {
		return (CbIvrFlowVO) selectOne("cbIvrFlowDAO.selectCbIvrFlow", vo);
	}

	/**
	 * ARS시나리오 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return ARS시나리오 목록
	 * @exception Exception
	 */
	public List<?> selectCbIvrFlowList(CmmDefaultVO searchVO) throws Exception {
		return selectList("cbIvrFlowDAO.selectCbIvrFlowList", searchVO);
	}

	/**
	 * ARS시나리오 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return ARS시나리오 총 갯수
	 * @exception
	 */
	public int selectCbIvrFlowListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("cbIvrFlowDAO.selectCbIvrFlowListTotCnt", searchVO);
	}

}
