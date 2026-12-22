package kr.co.nurilife.ccs.cb.service.impl;

import java.util.List;

import kr.co.nurilife.ccs.cb.service.CbCallbackHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : CbCallbackHistDAO.java
 * @Description : 콜백 변경이력에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.05     오지은         최초생성
 * @ 2019.04.23     최동욱         CSR-2019-0549 금감원 지적사항 반영
 *
 * @author 누리생명 콜센터시스템 개발팀 (오지은)
 * @since 2013.09.05
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("cbCallbackHistDAO")
public class CbCallbackHistDAO extends EgovAbstractMapper {

	/**
	 * 콜백 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CbCallbackHistVO
	 * @exception Exception
	 */
	public void insertCbCallbackHist(CbCallbackHistVO vo) throws Exception {
		insert("cbCallbackHistDAO.insertCbCallbackHist", vo);
	}

	/**
	 * 콜백 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CbCallbackHistVO
	 * @exception Exception
	 */
	public void updateCbCallbackHist(CbCallbackHistVO vo) throws Exception {
		update("cbCallbackHistDAO.updateCbCallbackHist", vo);
	}

	/**
	 * 콜백 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CbCallbackHistVO
	 * @exception Exception
	 */
	public void deleteCbCallbackHist(CbCallbackHistVO vo) throws Exception {
		delete("cbCallbackHistDAO.deleteCbCallbackHist", vo);
	}

	/**
	 * 콜백 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CbCallbackHistVO
	 * @return 조회한 콜백 변경이력
	 * @exception Exception
	 */
	public CbCallbackHistVO selectCbCallbackHist(CbCallbackHistVO vo) throws Exception {
		return (CbCallbackHistVO) selectOne("cbCallbackHistDAO.selectCbCallbackHist", vo);
	}

	/**
	 * 콜백 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 콜백 변경이력 목록
	 * @exception Exception
	 */
	public List<?> selectCbCallbackHistList(CmmDefaultVO searchVO) throws Exception {
		return selectList("cbCallbackHistDAO.selectCbCallbackHistList", searchVO);
	}

	/**
	 * 콜백 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 콜백 변경이력 총 갯수
	 * @exception
	 */
	public int selectCbCallbackHistListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("cbCallbackHistDAO.selectCbCallbackHistListTotCnt", searchVO);
	}

}
