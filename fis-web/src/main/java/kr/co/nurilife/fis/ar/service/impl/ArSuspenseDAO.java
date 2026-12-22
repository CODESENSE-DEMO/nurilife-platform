package kr.co.nurilife.fis.ar.service.impl;

import java.util.List;

import kr.co.nurilife.fis.ar.service.ArSuspenseVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : ArSuspenseDAO.java
 * @Description : 가수금에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.02     최동욱         최초생성
 * @ 2014.02.12     이정민         CSR-2014-0568 정렬순서 변경
 * @ 2014.03.21     김성훈         CSR-2014-0380 페이징 오류 수정
 * @ 2014.08.04     한승우         CSR-2014-0365 운영 오류 수정
 *
 * @author 누리생명 회계·결산시스템 개발팀 (최동욱)
 * @since 2012.04.02
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("arSuspenseDAO")
public class ArSuspenseDAO extends EgovAbstractMapper {

	/**
	 * 가수금을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 ArSuspenseVO
	 * @exception Exception
	 */
	public void insertArSuspense(ArSuspenseVO vo) throws Exception {
		insert("arSuspenseDAO.insertArSuspense", vo);
	}

	/**
	 * 가수금을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 ArSuspenseVO
	 * @exception Exception
	 */
	public void updateArSuspense(ArSuspenseVO vo) throws Exception {
		update("arSuspenseDAO.updateArSuspense", vo);
	}

	/**
	 * 가수금을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 ArSuspenseVO
	 * @exception Exception
	 */
	public void deleteArSuspense(ArSuspenseVO vo) throws Exception {
		delete("arSuspenseDAO.deleteArSuspense", vo);
	}

	/**
	 * 가수금을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 ArSuspenseVO
	 * @return 조회한 가수금
	 * @exception Exception
	 */
	public ArSuspenseVO selectArSuspense(ArSuspenseVO vo) throws Exception {
		return (ArSuspenseVO) selectOne("arSuspenseDAO.selectArSuspense", vo);
	}

	/**
	 * 가수금 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 가수금 목록
	 * @exception Exception
	 */
	public List<?> selectArSuspenseList(CmmDefaultVO searchVO) throws Exception {
		return selectList("arSuspenseDAO.selectArSuspenseList", searchVO);
	}

	/**
	 * 가수금 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 가수금 총 갯수
	 * @exception
	 */
	public int selectArSuspenseListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("arSuspenseDAO.selectArSuspenseListTotCnt", searchVO);
	}

}
