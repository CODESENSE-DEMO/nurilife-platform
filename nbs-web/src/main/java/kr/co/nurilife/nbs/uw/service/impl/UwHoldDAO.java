package kr.co.nurilife.nbs.uw.service.impl;

import java.util.List;

import kr.co.nurilife.nbs.uw.service.UwHoldVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : UwHoldDAO.java
 * @Description : 심사보류에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.17     이정민         최초생성
 *
 * @author 누리생명 신계약시스템 구축 TF (이정민)
 * @since 2011.03.17
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("uwHoldDAO")
public class UwHoldDAO extends EgovAbstractMapper {

	/**
	 * 심사보류을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 UwHoldVO
	 * @exception Exception
	 */
	public void insertUwHold(UwHoldVO vo) throws Exception {
		insert("uwHoldDAO.insertUwHold", vo);
	}

	/**
	 * 심사보류을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 UwHoldVO
	 * @exception Exception
	 */
	public void updateUwHold(UwHoldVO vo) throws Exception {
		update("uwHoldDAO.updateUwHold", vo);
	}

	/**
	 * 심사보류을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 UwHoldVO
	 * @exception Exception
	 */
	public void deleteUwHold(UwHoldVO vo) throws Exception {
		delete("uwHoldDAO.deleteUwHold", vo);
	}

	/**
	 * 심사보류을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 UwHoldVO
	 * @return 조회한 심사보류
	 * @exception Exception
	 */
	public UwHoldVO selectUwHold(UwHoldVO vo) throws Exception {
		return (UwHoldVO) selectOne("uwHoldDAO.selectUwHold", vo);
	}

	/**
	 * 심사보류 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 심사보류 목록
	 * @exception Exception
	 */
	public List<?> selectUwHoldList(CmmDefaultVO searchVO) throws Exception {
		return selectList("uwHoldDAO.selectUwHoldList", searchVO);
	}

	/**
	 * 심사보류 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 심사보류 총 갯수
	 * @exception
	 */
	public int selectUwHoldListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("uwHoldDAO.selectUwHoldListTotCnt", searchVO);
	}

}
