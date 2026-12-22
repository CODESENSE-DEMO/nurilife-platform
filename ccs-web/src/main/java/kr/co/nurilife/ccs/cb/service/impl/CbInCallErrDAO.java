package kr.co.nurilife.ccs.cb.service.impl;

import java.util.List;

import kr.co.nurilife.ccs.cb.service.CbInCallErrVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : CbInCallErrDAO.java
 * @Description : 인바운드콜 오류에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.11     조은비         최초생성
 * @ 2015.02.20     신미경         CSR-2015-0265 불필요 로그 정리
 * @ 2024.05.13     강민호         CSR-2024-0820 불필요 로그 정리
 *
 * @author 누리생명 콜센터시스템 개발팀 (조은비)
 * @since 2013.09.11
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("cbInCallErrDAO")
public class CbInCallErrDAO extends EgovAbstractMapper {

	/**
	 * 인바운드콜 오류을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CbInCallErrVO
	 * @exception Exception
	 */
	public void insertCbInCallErr(CbInCallErrVO vo) throws Exception {
		insert("cbInCallErrDAO.insertCbInCallErr", vo);
	}

	/**
	 * 인바운드콜 오류을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CbInCallErrVO
	 * @exception Exception
	 */
	public void updateCbInCallErr(CbInCallErrVO vo) throws Exception {
		update("cbInCallErrDAO.updateCbInCallErr", vo);
	}

	/**
	 * 인바운드콜 오류을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CbInCallErrVO
	 * @exception Exception
	 */
	public void deleteCbInCallErr(CbInCallErrVO vo) throws Exception {
		delete("cbInCallErrDAO.deleteCbInCallErr", vo);
	}

	/**
	 * 인바운드콜 오류을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CbInCallErrVO
	 * @return 조회한 인바운드콜 오류
	 * @exception Exception
	 */
	public CbInCallErrVO selectCbInCallErr(CbInCallErrVO vo) throws Exception {
		return (CbInCallErrVO) selectOne("cbInCallErrDAO.selectCbInCallErr", vo);
	}

	/**
	 * 인바운드콜 오류 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 인바운드콜 오류 목록
	 * @exception Exception
	 */
	public List<?> selectCbInCallErrList(CmmDefaultVO searchVO) throws Exception {
		return selectList("cbInCallErrDAO.selectCbInCallErrList", searchVO);
	}

	/**
	 * 인바운드콜 오류 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 인바운드콜 오류 총 갯수
	 * @exception
	 */
	public int selectCbInCallErrListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("cbInCallErrDAO.selectCbInCallErrListTotCnt", searchVO);
	}

}
