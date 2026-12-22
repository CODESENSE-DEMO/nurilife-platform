package kr.co.nurilife.ccs.ct.service.impl;

import java.util.List;

import kr.co.nurilife.ccs.ct.service.CtJobRequestAprvVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : CtJobRequestAprvDAO.java
 * @Description : 업무의뢰 결재에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.06     황보람         최초생성
 *
 * @author 누리생명 콜센터시스템 개발팀 (황보람)
 * @since 2013.09.06
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("ctJobRequestAprvDAO")
public class CtJobRequestAprvDAO extends EgovAbstractMapper {

	/**
	 * 업무의뢰 결재을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CtJobRequestAprvVO
	 * @exception Exception
	 */
	public void insertCtJobRequestAprv(CtJobRequestAprvVO vo) throws Exception {
		insert("ctJobRequestAprvDAO.insertCtJobRequestAprv", vo);
	}

	/**
	 * 업무의뢰 결재을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CtJobRequestAprvVO
	 * @exception Exception
	 */
	public void updateCtJobRequestAprv(CtJobRequestAprvVO vo) throws Exception {
		update("ctJobRequestAprvDAO.updateCtJobRequestAprv", vo);
	}

	/**
	 * 업무의뢰 결재을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CtJobRequestAprvVO
	 * @exception Exception
	 */
	public void deleteCtJobRequestAprv(CtJobRequestAprvVO vo) throws Exception {
		delete("ctJobRequestAprvDAO.deleteCtJobRequestAprv", vo);
	}

	/**
	 * 업무의뢰 결재을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CtJobRequestAprvVO
	 * @return 조회한 업무의뢰 결재
	 * @exception Exception
	 */
	public CtJobRequestAprvVO selectCtJobRequestAprv(CtJobRequestAprvVO vo) throws Exception {
		return (CtJobRequestAprvVO) selectOne("ctJobRequestAprvDAO.selectCtJobRequestAprv", vo);
	}

	/**
	 * 업무의뢰 결재 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 업무의뢰 결재 목록
	 * @exception Exception
	 */
	public List<?> selectCtJobRequestAprvList(CmmDefaultVO searchVO) throws Exception {
		return selectList("ctJobRequestAprvDAO.selectCtJobRequestAprvList", searchVO);
	}

	/**
	 * 업무의뢰 결재 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 업무의뢰 결재 총 갯수
	 * @exception
	 */
	public int selectCtJobRequestAprvListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("ctJobRequestAprvDAO.selectCtJobRequestAprvListTotCnt", searchVO);
	}

}
