package kr.co.nurilife.ccs.ct.service.impl;

import java.util.List;

import kr.co.nurilife.ccs.ct.service.CtScriptVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : CtScriptDAO.java
 * @Description : 상담스크립트에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.17     이정민         최초생성
 * @ 2016.02.09     한승우         CSR-2016-0887 조회조건 추가
 * @ 2020.09.09     윤태식         CSR-2020-0827 금감원 지적사항 반영
 *
 * @author 누리생명 콜센터시스템 개발팀 (이정민)
 * @since 2013.09.17
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("ctScriptDAO")
public class CtScriptDAO extends EgovAbstractMapper {

	/**
	 * 상담스크립트을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CtScriptVO
	 * @exception Exception
	 */
	public void insertCtScript(CtScriptVO vo) throws Exception {
		insert("ctScriptDAO.insertCtScript", vo);
	}

	/**
	 * 상담스크립트을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CtScriptVO
	 * @exception Exception
	 */
	public void updateCtScript(CtScriptVO vo) throws Exception {
		update("ctScriptDAO.updateCtScript", vo);
	}

	/**
	 * 상담스크립트을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CtScriptVO
	 * @exception Exception
	 */
	public void deleteCtScript(CtScriptVO vo) throws Exception {
		delete("ctScriptDAO.deleteCtScript", vo);
	}

	/**
	 * 상담스크립트을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CtScriptVO
	 * @return 조회한 상담스크립트
	 * @exception Exception
	 */
	public CtScriptVO selectCtScript(CtScriptVO vo) throws Exception {
		return (CtScriptVO) selectOne("ctScriptDAO.selectCtScript", vo);
	}

	/**
	 * 상담스크립트 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 상담스크립트 목록
	 * @exception Exception
	 */
	public List<?> selectCtScriptList(CmmDefaultVO searchVO) throws Exception {
		return selectList("ctScriptDAO.selectCtScriptList", searchVO);
	}

	/**
	 * 상담스크립트 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 상담스크립트 총 갯수
	 * @exception
	 */
	public int selectCtScriptListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("ctScriptDAO.selectCtScriptListTotCnt", searchVO);
	}

}
