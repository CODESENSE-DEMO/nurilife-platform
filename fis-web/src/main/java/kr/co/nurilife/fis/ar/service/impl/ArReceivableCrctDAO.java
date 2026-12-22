package kr.co.nurilife.fis.ar.service.impl;

import java.util.List;

import kr.co.nurilife.fis.ar.service.ArReceivableCrctVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : ArReceivableCrctDAO.java
 * @Description : 미수채권 정정에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.21     정수진         최초생성
 * @ 2015.01.26     장혜린         CSR-2015-0294 조회조건 추가
 *
 * @author 누리생명 회계·결산시스템 개발팀 (정수진)
 * @since 2012.04.21
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("arReceivableCrctDAO")
public class ArReceivableCrctDAO extends EgovAbstractMapper {

	/**
	 * 미수채권 정정을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 ArReceivableCrctVO
	 * @exception Exception
	 */
	public void insertArReceivableCrct(ArReceivableCrctVO vo) throws Exception {
		insert("arReceivableCrctDAO.insertArReceivableCrct", vo);
	}

	/**
	 * 미수채권 정정을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 ArReceivableCrctVO
	 * @exception Exception
	 */
	public void updateArReceivableCrct(ArReceivableCrctVO vo) throws Exception {
		update("arReceivableCrctDAO.updateArReceivableCrct", vo);
	}

	/**
	 * 미수채권 정정을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 ArReceivableCrctVO
	 * @exception Exception
	 */
	public void deleteArReceivableCrct(ArReceivableCrctVO vo) throws Exception {
		delete("arReceivableCrctDAO.deleteArReceivableCrct", vo);
	}

	/**
	 * 미수채권 정정을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 ArReceivableCrctVO
	 * @return 조회한 미수채권 정정
	 * @exception Exception
	 */
	public ArReceivableCrctVO selectArReceivableCrct(ArReceivableCrctVO vo) throws Exception {
		return (ArReceivableCrctVO) selectOne("arReceivableCrctDAO.selectArReceivableCrct", vo);
	}

	/**
	 * 미수채권 정정 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 미수채권 정정 목록
	 * @exception Exception
	 */
	public List<?> selectArReceivableCrctList(CmmDefaultVO searchVO) throws Exception {
		return selectList("arReceivableCrctDAO.selectArReceivableCrctList", searchVO);
	}

	/**
	 * 미수채권 정정 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 미수채권 정정 총 갯수
	 * @exception
	 */
	public int selectArReceivableCrctListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("arReceivableCrctDAO.selectArReceivableCrctListTotCnt", searchVO);
	}

}
