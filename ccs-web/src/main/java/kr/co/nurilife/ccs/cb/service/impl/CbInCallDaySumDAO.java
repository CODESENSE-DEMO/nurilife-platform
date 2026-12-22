package kr.co.nurilife.ccs.cb.service.impl;

import java.util.List;

import kr.co.nurilife.ccs.cb.service.CbInCallDaySumVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : CbInCallDaySumDAO.java
 * @Description : 인바운드콜 일집계에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.21     권혁진         최초생성
 *
 * @author 누리생명 콜센터시스템 개발팀 (권혁진)
 * @since 2013.09.21
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("cbInCallDaySumDAO")
public class CbInCallDaySumDAO extends EgovAbstractMapper {

	/**
	 * 인바운드콜 일집계을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CbInCallDaySumVO
	 * @exception Exception
	 */
	public void insertCbInCallDaySum(CbInCallDaySumVO vo) throws Exception {
		insert("cbInCallDaySumDAO.insertCbInCallDaySum", vo);
	}

	/**
	 * 인바운드콜 일집계을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CbInCallDaySumVO
	 * @exception Exception
	 */
	public void updateCbInCallDaySum(CbInCallDaySumVO vo) throws Exception {
		update("cbInCallDaySumDAO.updateCbInCallDaySum", vo);
	}

	/**
	 * 인바운드콜 일집계을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CbInCallDaySumVO
	 * @exception Exception
	 */
	public void deleteCbInCallDaySum(CbInCallDaySumVO vo) throws Exception {
		delete("cbInCallDaySumDAO.deleteCbInCallDaySum", vo);
	}

	/**
	 * 인바운드콜 일집계을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CbInCallDaySumVO
	 * @return 조회한 인바운드콜 일집계
	 * @exception Exception
	 */
	public CbInCallDaySumVO selectCbInCallDaySum(CbInCallDaySumVO vo) throws Exception {
		return (CbInCallDaySumVO) selectOne("cbInCallDaySumDAO.selectCbInCallDaySum", vo);
	}

	/**
	 * 인바운드콜 일집계 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 인바운드콜 일집계 목록
	 * @exception Exception
	 */
	public List<?> selectCbInCallDaySumList(CmmDefaultVO searchVO) throws Exception {
		return selectList("cbInCallDaySumDAO.selectCbInCallDaySumList", searchVO);
	}

	/**
	 * 인바운드콜 일집계 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 인바운드콜 일집계 총 갯수
	 * @exception
	 */
	public int selectCbInCallDaySumListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("cbInCallDaySumDAO.selectCbInCallDaySumListTotCnt", searchVO);
	}

}
