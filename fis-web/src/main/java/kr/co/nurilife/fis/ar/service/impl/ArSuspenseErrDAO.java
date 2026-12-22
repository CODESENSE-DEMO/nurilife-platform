package kr.co.nurilife.fis.ar.service.impl;

import java.util.List;

import kr.co.nurilife.fis.ar.service.ArSuspenseErrVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : ArSuspenseErrDAO.java
 * @Description : 가수금 오류에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.03     강민호         최초생성
 * @ 2020.06.14     정수진         CSR-2020-0219 조회조건 추가
 * @ 2023.01.25     김성훈         CSR-2023-0541 운영 오류 수정
 * @ 2023.07.18     서준호         CSR-2023-0315 상품 개정 반영
 *
 * @author 누리생명 회계·결산시스템 개발팀 (강민호)
 * @since 2012.04.03
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("arSuspenseErrDAO")
public class ArSuspenseErrDAO extends EgovAbstractMapper {

	/**
	 * 가수금 오류을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 ArSuspenseErrVO
	 * @exception Exception
	 */
	public void insertArSuspenseErr(ArSuspenseErrVO vo) throws Exception {
		insert("arSuspenseErrDAO.insertArSuspenseErr", vo);
	}

	/**
	 * 가수금 오류을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 ArSuspenseErrVO
	 * @exception Exception
	 */
	public void updateArSuspenseErr(ArSuspenseErrVO vo) throws Exception {
		update("arSuspenseErrDAO.updateArSuspenseErr", vo);
	}

	/**
	 * 가수금 오류을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 ArSuspenseErrVO
	 * @exception Exception
	 */
	public void deleteArSuspenseErr(ArSuspenseErrVO vo) throws Exception {
		delete("arSuspenseErrDAO.deleteArSuspenseErr", vo);
	}

	/**
	 * 가수금 오류을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 ArSuspenseErrVO
	 * @return 조회한 가수금 오류
	 * @exception Exception
	 */
	public ArSuspenseErrVO selectArSuspenseErr(ArSuspenseErrVO vo) throws Exception {
		return (ArSuspenseErrVO) selectOne("arSuspenseErrDAO.selectArSuspenseErr", vo);
	}

	/**
	 * 가수금 오류 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 가수금 오류 목록
	 * @exception Exception
	 */
	public List<?> selectArSuspenseErrList(CmmDefaultVO searchVO) throws Exception {
		return selectList("arSuspenseErrDAO.selectArSuspenseErrList", searchVO);
	}

	/**
	 * 가수금 오류 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 가수금 오류 총 갯수
	 * @exception
	 */
	public int selectArSuspenseErrListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("arSuspenseErrDAO.selectArSuspenseErrListTotCnt", searchVO);
	}

}
