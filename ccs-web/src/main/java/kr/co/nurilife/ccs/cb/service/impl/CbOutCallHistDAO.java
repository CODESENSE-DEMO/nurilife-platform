package kr.co.nurilife.ccs.cb.service.impl;

import java.util.List;

import kr.co.nurilife.ccs.cb.service.CbOutCallHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : CbOutCallHistDAO.java
 * @Description : 아웃바운드콜 변경이력에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.23     임재현         최초생성
 * @ 2014.03.22     이정민         CSR-2014-0790 운영 오류 수정
 * @ 2020.04.26     조은비         CSR-2020-0574 운영 오류 수정
 *
 * @author 누리생명 콜센터시스템 개발팀 (임재현)
 * @since 2013.09.23
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("cbOutCallHistDAO")
public class CbOutCallHistDAO extends EgovAbstractMapper {

	/**
	 * 아웃바운드콜 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CbOutCallHistVO
	 * @exception Exception
	 */
	public void insertCbOutCallHist(CbOutCallHistVO vo) throws Exception {
		insert("cbOutCallHistDAO.insertCbOutCallHist", vo);
	}

	/**
	 * 아웃바운드콜 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CbOutCallHistVO
	 * @exception Exception
	 */
	public void updateCbOutCallHist(CbOutCallHistVO vo) throws Exception {
		update("cbOutCallHistDAO.updateCbOutCallHist", vo);
	}

	/**
	 * 아웃바운드콜 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CbOutCallHistVO
	 * @exception Exception
	 */
	public void deleteCbOutCallHist(CbOutCallHistVO vo) throws Exception {
		delete("cbOutCallHistDAO.deleteCbOutCallHist", vo);
	}

	/**
	 * 아웃바운드콜 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CbOutCallHistVO
	 * @return 조회한 아웃바운드콜 변경이력
	 * @exception Exception
	 */
	public CbOutCallHistVO selectCbOutCallHist(CbOutCallHistVO vo) throws Exception {
		return (CbOutCallHistVO) selectOne("cbOutCallHistDAO.selectCbOutCallHist", vo);
	}

	/**
	 * 아웃바운드콜 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 아웃바운드콜 변경이력 목록
	 * @exception Exception
	 */
	public List<?> selectCbOutCallHistList(CmmDefaultVO searchVO) throws Exception {
		return selectList("cbOutCallHistDAO.selectCbOutCallHistList", searchVO);
	}

	/**
	 * 아웃바운드콜 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 아웃바운드콜 변경이력 총 갯수
	 * @exception
	 */
	public int selectCbOutCallHistListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("cbOutCallHistDAO.selectCbOutCallHistListTotCnt", searchVO);
	}

}
