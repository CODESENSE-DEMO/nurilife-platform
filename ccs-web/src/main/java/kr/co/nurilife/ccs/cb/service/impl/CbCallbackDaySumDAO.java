package kr.co.nurilife.ccs.cb.service.impl;

import java.util.List;

import kr.co.nurilife.ccs.cb.service.CbCallbackDaySumVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : CbCallbackDaySumDAO.java
 * @Description : 콜백 일집계에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.11     이정민         최초생성
 * @ 2019.02.13     오지은         CSR-2019-0003 차세대 전환 대응
 *
 * @author 누리생명 콜센터시스템 개발팀 (이정민)
 * @since 2013.09.11
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("cbCallbackDaySumDAO")
public class CbCallbackDaySumDAO extends EgovAbstractMapper {

	/**
	 * 콜백 일집계을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CbCallbackDaySumVO
	 * @exception Exception
	 */
	public void insertCbCallbackDaySum(CbCallbackDaySumVO vo) throws Exception {
		insert("cbCallbackDaySumDAO.insertCbCallbackDaySum", vo);
	}

	/**
	 * 콜백 일집계을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CbCallbackDaySumVO
	 * @exception Exception
	 */
	public void updateCbCallbackDaySum(CbCallbackDaySumVO vo) throws Exception {
		update("cbCallbackDaySumDAO.updateCbCallbackDaySum", vo);
	}

	/**
	 * 콜백 일집계을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CbCallbackDaySumVO
	 * @exception Exception
	 */
	public void deleteCbCallbackDaySum(CbCallbackDaySumVO vo) throws Exception {
		delete("cbCallbackDaySumDAO.deleteCbCallbackDaySum", vo);
	}

	/**
	 * 콜백 일집계을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CbCallbackDaySumVO
	 * @return 조회한 콜백 일집계
	 * @exception Exception
	 */
	public CbCallbackDaySumVO selectCbCallbackDaySum(CbCallbackDaySumVO vo) throws Exception {
		return (CbCallbackDaySumVO) selectOne("cbCallbackDaySumDAO.selectCbCallbackDaySum", vo);
	}

	/**
	 * 콜백 일집계 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 콜백 일집계 목록
	 * @exception Exception
	 */
	public List<?> selectCbCallbackDaySumList(CmmDefaultVO searchVO) throws Exception {
		return selectList("cbCallbackDaySumDAO.selectCbCallbackDaySumList", searchVO);
	}

	/**
	 * 콜백 일집계 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 콜백 일집계 총 갯수
	 * @exception
	 */
	public int selectCbCallbackDaySumListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("cbCallbackDaySumDAO.selectCbCallbackDaySumListTotCnt", searchVO);
	}

}
