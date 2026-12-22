package kr.co.nurilife.ccs.cb.service.impl;

import java.util.List;

import kr.co.nurilife.ccs.cb.service.CbCallbackVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : CbCallbackDAO.java
 * @Description : 콜백에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.09     강민호         최초생성
 * @ 2014.05.24     신미경         CSR-2014-0237 권한 체크 추가
 * @ 2023.11.20     서준호         CSR-2023-0336 컬럼 추가에 따른 수정
 *
 * @author 누리생명 콜센터시스템 개발팀 (강민호)
 * @since 2013.09.09
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("cbCallbackDAO")
public class CbCallbackDAO extends EgovAbstractMapper {

	/**
	 * 콜백을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CbCallbackVO
	 * @exception Exception
	 */
	public void insertCbCallback(CbCallbackVO vo) throws Exception {
		insert("cbCallbackDAO.insertCbCallback", vo);
	}

	/**
	 * 콜백을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CbCallbackVO
	 * @exception Exception
	 */
	public void updateCbCallback(CbCallbackVO vo) throws Exception {
		update("cbCallbackDAO.updateCbCallback", vo);
	}

	/**
	 * 콜백을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CbCallbackVO
	 * @exception Exception
	 */
	public void deleteCbCallback(CbCallbackVO vo) throws Exception {
		delete("cbCallbackDAO.deleteCbCallback", vo);
	}

	/**
	 * 콜백을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CbCallbackVO
	 * @return 조회한 콜백
	 * @exception Exception
	 */
	public CbCallbackVO selectCbCallback(CbCallbackVO vo) throws Exception {
		return (CbCallbackVO) selectOne("cbCallbackDAO.selectCbCallback", vo);
	}

	/**
	 * 콜백 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 콜백 목록
	 * @exception Exception
	 */
	public List<?> selectCbCallbackList(CmmDefaultVO searchVO) throws Exception {
		return selectList("cbCallbackDAO.selectCbCallbackList", searchVO);
	}

	/**
	 * 콜백 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 콜백 총 갯수
	 * @exception
	 */
	public int selectCbCallbackListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("cbCallbackDAO.selectCbCallbackListTotCnt", searchVO);
	}

}
