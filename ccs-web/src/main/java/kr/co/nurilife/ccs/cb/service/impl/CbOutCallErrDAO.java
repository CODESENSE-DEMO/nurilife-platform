package kr.co.nurilife.ccs.cb.service.impl;

import java.util.List;

import kr.co.nurilife.ccs.cb.service.CbOutCallErrVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : CbOutCallErrDAO.java
 * @Description : 아웃바운드콜 오류에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.04     서준호         최초생성
 * @ 2016.07.05     김성훈         CSR-2016-0768 컬럼 추가에 따른 수정
 * @ 2020.09.11     한승우         CSR-2020-0873 화면 항목 변경
 * @ 2021.04.25     황보람         CSR-2021-0709 금감원 지적사항 반영
 *
 * @author 누리생명 콜센터시스템 개발팀 (서준호)
 * @since 2013.09.04
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("cbOutCallErrDAO")
public class CbOutCallErrDAO extends EgovAbstractMapper {

	/**
	 * 아웃바운드콜 오류을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CbOutCallErrVO
	 * @exception Exception
	 */
	public void insertCbOutCallErr(CbOutCallErrVO vo) throws Exception {
		insert("cbOutCallErrDAO.insertCbOutCallErr", vo);
	}

	/**
	 * 아웃바운드콜 오류을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CbOutCallErrVO
	 * @exception Exception
	 */
	public void updateCbOutCallErr(CbOutCallErrVO vo) throws Exception {
		update("cbOutCallErrDAO.updateCbOutCallErr", vo);
	}

	/**
	 * 아웃바운드콜 오류을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CbOutCallErrVO
	 * @exception Exception
	 */
	public void deleteCbOutCallErr(CbOutCallErrVO vo) throws Exception {
		delete("cbOutCallErrDAO.deleteCbOutCallErr", vo);
	}

	/**
	 * 아웃바운드콜 오류을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CbOutCallErrVO
	 * @return 조회한 아웃바운드콜 오류
	 * @exception Exception
	 */
	public CbOutCallErrVO selectCbOutCallErr(CbOutCallErrVO vo) throws Exception {
		return (CbOutCallErrVO) selectOne("cbOutCallErrDAO.selectCbOutCallErr", vo);
	}

	/**
	 * 아웃바운드콜 오류 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 아웃바운드콜 오류 목록
	 * @exception Exception
	 */
	public List<?> selectCbOutCallErrList(CmmDefaultVO searchVO) throws Exception {
		return selectList("cbOutCallErrDAO.selectCbOutCallErrList", searchVO);
	}

	/**
	 * 아웃바운드콜 오류 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 아웃바운드콜 오류 총 갯수
	 * @exception
	 */
	public int selectCbOutCallErrListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("cbOutCallErrDAO.selectCbOutCallErrListTotCnt", searchVO);
	}

}
