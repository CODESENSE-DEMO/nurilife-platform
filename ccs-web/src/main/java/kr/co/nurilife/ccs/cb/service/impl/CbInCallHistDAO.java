package kr.co.nurilife.ccs.cb.service.impl;

import java.util.List;

import kr.co.nurilife.ccs.cb.service.CbInCallHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : CbInCallHistDAO.java
 * @Description : 인바운드콜 변경이력에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.01     정수진         최초생성
 * @ 2017.01.16     오지은         CSR-2017-0795 상품 개정 반영
 * @ 2021.01.28     서준호         CSR-2021-0189 컬럼 추가에 따른 수정
 * @ 2024.05.18     강민호         CSR-2024-0799 상품 개정 반영
 *
 * @author 누리생명 콜센터시스템 개발팀 (정수진)
 * @since 2013.09.01
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("cbInCallHistDAO")
public class CbInCallHistDAO extends EgovAbstractMapper {

	/**
	 * 인바운드콜 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CbInCallHistVO
	 * @exception Exception
	 */
	public void insertCbInCallHist(CbInCallHistVO vo) throws Exception {
		insert("cbInCallHistDAO.insertCbInCallHist", vo);
	}

	/**
	 * 인바운드콜 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CbInCallHistVO
	 * @exception Exception
	 */
	public void updateCbInCallHist(CbInCallHistVO vo) throws Exception {
		update("cbInCallHistDAO.updateCbInCallHist", vo);
	}

	/**
	 * 인바운드콜 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CbInCallHistVO
	 * @exception Exception
	 */
	public void deleteCbInCallHist(CbInCallHistVO vo) throws Exception {
		delete("cbInCallHistDAO.deleteCbInCallHist", vo);
	}

	/**
	 * 인바운드콜 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CbInCallHistVO
	 * @return 조회한 인바운드콜 변경이력
	 * @exception Exception
	 */
	public CbInCallHistVO selectCbInCallHist(CbInCallHistVO vo) throws Exception {
		return (CbInCallHistVO) selectOne("cbInCallHistDAO.selectCbInCallHist", vo);
	}

	/**
	 * 인바운드콜 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 인바운드콜 변경이력 목록
	 * @exception Exception
	 */
	public List<?> selectCbInCallHistList(CmmDefaultVO searchVO) throws Exception {
		return selectList("cbInCallHistDAO.selectCbInCallHistList", searchVO);
	}

	/**
	 * 인바운드콜 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 인바운드콜 변경이력 총 갯수
	 * @exception
	 */
	public int selectCbInCallHistListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("cbInCallHistDAO.selectCbInCallHistListTotCnt", searchVO);
	}

}
