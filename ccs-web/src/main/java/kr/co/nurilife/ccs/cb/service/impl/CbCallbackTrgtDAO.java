package kr.co.nurilife.ccs.cb.service.impl;

import java.util.List;

import kr.co.nurilife.ccs.cb.service.CbCallbackTrgtVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : CbCallbackTrgtDAO.java
 * @Description : 콜백 처리대상에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.02     강민호         최초생성
 *
 * @author 누리생명 콜센터시스템 개발팀 (강민호)
 * @since 2013.09.02
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("cbCallbackTrgtDAO")
public class CbCallbackTrgtDAO extends EgovAbstractMapper {

	/**
	 * 콜백 처리대상을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CbCallbackTrgtVO
	 * @exception Exception
	 */
	public void insertCbCallbackTrgt(CbCallbackTrgtVO vo) throws Exception {
		insert("cbCallbackTrgtDAO.insertCbCallbackTrgt", vo);
	}

	/**
	 * 콜백 처리대상을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CbCallbackTrgtVO
	 * @exception Exception
	 */
	public void updateCbCallbackTrgt(CbCallbackTrgtVO vo) throws Exception {
		update("cbCallbackTrgtDAO.updateCbCallbackTrgt", vo);
	}

	/**
	 * 콜백 처리대상을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CbCallbackTrgtVO
	 * @exception Exception
	 */
	public void deleteCbCallbackTrgt(CbCallbackTrgtVO vo) throws Exception {
		delete("cbCallbackTrgtDAO.deleteCbCallbackTrgt", vo);
	}

	/**
	 * 콜백 처리대상을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CbCallbackTrgtVO
	 * @return 조회한 콜백 처리대상
	 * @exception Exception
	 */
	public CbCallbackTrgtVO selectCbCallbackTrgt(CbCallbackTrgtVO vo) throws Exception {
		return (CbCallbackTrgtVO) selectOne("cbCallbackTrgtDAO.selectCbCallbackTrgt", vo);
	}

	/**
	 * 콜백 처리대상 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 콜백 처리대상 목록
	 * @exception Exception
	 */
	public List<?> selectCbCallbackTrgtList(CmmDefaultVO searchVO) throws Exception {
		return selectList("cbCallbackTrgtDAO.selectCbCallbackTrgtList", searchVO);
	}

	/**
	 * 콜백 처리대상 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 콜백 처리대상 총 갯수
	 * @exception
	 */
	public int selectCbCallbackTrgtListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("cbCallbackTrgtDAO.selectCbCallbackTrgtListTotCnt", searchVO);
	}

}
