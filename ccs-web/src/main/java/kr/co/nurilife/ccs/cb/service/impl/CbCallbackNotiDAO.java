package kr.co.nurilife.ccs.cb.service.impl;

import java.util.List;

import kr.co.nurilife.ccs.cb.service.CbCallbackNotiVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : CbCallbackNotiDAO.java
 * @Description : 콜백 통지에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.19     박지영         최초생성
 * @ 2016.01.06     이정민         CSR-2016-0011 상품 개정 반영
 * @ 2022.10.23     박지영         CSR-2022-0575 신규 상품 대응
 *
 * @author 누리생명 콜센터시스템 개발팀 (박지영)
 * @since 2013.09.19
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("cbCallbackNotiDAO")
public class CbCallbackNotiDAO extends EgovAbstractMapper {

	/**
	 * 콜백 통지을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CbCallbackNotiVO
	 * @exception Exception
	 */
	public void insertCbCallbackNoti(CbCallbackNotiVO vo) throws Exception {
		insert("cbCallbackNotiDAO.insertCbCallbackNoti", vo);
	}

	/**
	 * 콜백 통지을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CbCallbackNotiVO
	 * @exception Exception
	 */
	public void updateCbCallbackNoti(CbCallbackNotiVO vo) throws Exception {
		update("cbCallbackNotiDAO.updateCbCallbackNoti", vo);
	}

	/**
	 * 콜백 통지을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CbCallbackNotiVO
	 * @exception Exception
	 */
	public void deleteCbCallbackNoti(CbCallbackNotiVO vo) throws Exception {
		delete("cbCallbackNotiDAO.deleteCbCallbackNoti", vo);
	}

	/**
	 * 콜백 통지을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CbCallbackNotiVO
	 * @return 조회한 콜백 통지
	 * @exception Exception
	 */
	public CbCallbackNotiVO selectCbCallbackNoti(CbCallbackNotiVO vo) throws Exception {
		return (CbCallbackNotiVO) selectOne("cbCallbackNotiDAO.selectCbCallbackNoti", vo);
	}

	/**
	 * 콜백 통지 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 콜백 통지 목록
	 * @exception Exception
	 */
	public List<?> selectCbCallbackNotiList(CmmDefaultVO searchVO) throws Exception {
		return selectList("cbCallbackNotiDAO.selectCbCallbackNotiList", searchVO);
	}

	/**
	 * 콜백 통지 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 콜백 통지 총 갯수
	 * @exception
	 */
	public int selectCbCallbackNotiListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("cbCallbackNotiDAO.selectCbCallbackNotiListTotCnt", searchVO);
	}

}
