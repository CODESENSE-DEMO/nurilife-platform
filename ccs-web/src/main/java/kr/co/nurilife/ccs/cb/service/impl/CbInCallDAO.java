package kr.co.nurilife.ccs.cb.service.impl;

import java.util.List;

import kr.co.nurilife.ccs.cb.service.CbInCallVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : CbInCallDAO.java
 * @Description : 인바운드콜에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.21     장혜린         최초생성
 * @ 2014.11.22     윤태식         CSR-2014-0220 화면 항목 변경
 * @ 2015.05.15     이정민         CSR-2015-0399 신규 상품 대응
 * @ 2020.03.19     정수진         CSR-2020-0272 금감원 지적사항 반영
 * @ 2021.10.25     강민호         CSR-2021-0521 운영 오류 수정
 *
 * @author 누리생명 콜센터시스템 개발팀 (장혜린)
 * @since 2013.09.21
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("cbInCallDAO")
public class CbInCallDAO extends EgovAbstractMapper {

	/**
	 * 인바운드콜을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CbInCallVO
	 * @exception Exception
	 */
	public void insertCbInCall(CbInCallVO vo) throws Exception {
		insert("cbInCallDAO.insertCbInCall", vo);
	}

	/**
	 * 인바운드콜을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CbInCallVO
	 * @exception Exception
	 */
	public void updateCbInCall(CbInCallVO vo) throws Exception {
		update("cbInCallDAO.updateCbInCall", vo);
	}

	/**
	 * 인바운드콜을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CbInCallVO
	 * @exception Exception
	 */
	public void deleteCbInCall(CbInCallVO vo) throws Exception {
		delete("cbInCallDAO.deleteCbInCall", vo);
	}

	/**
	 * 인바운드콜을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CbInCallVO
	 * @return 조회한 인바운드콜
	 * @exception Exception
	 */
	public CbInCallVO selectCbInCall(CbInCallVO vo) throws Exception {
		return (CbInCallVO) selectOne("cbInCallDAO.selectCbInCall", vo);
	}

	/**
	 * 인바운드콜 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 인바운드콜 목록
	 * @exception Exception
	 */
	public List<?> selectCbInCallList(CmmDefaultVO searchVO) throws Exception {
		return selectList("cbInCallDAO.selectCbInCallList", searchVO);
	}

	/**
	 * 인바운드콜 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 인바운드콜 총 갯수
	 * @exception
	 */
	public int selectCbInCallListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("cbInCallDAO.selectCbInCallListTotCnt", searchVO);
	}

}
