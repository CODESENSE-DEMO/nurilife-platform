package kr.co.nurilife.ccs.ct.service.impl;

import java.util.List;

import kr.co.nurilife.ccs.ct.service.CtScriptAtchVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : CtScriptAtchDAO.java
 * @Description : 상담스크립트 첨부에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.28     이정민         최초생성
 * @ 2014.07.21     오지은         CSR-2014-0892 신규 상품 대응
 * @ 2019.10.16     조은비         CSR-2019-0248 페이징 오류 수정
 * @ 2020.01.23     강민호         CSR-2020-0826 검색조건 기본값 변경
 *
 * @author 누리생명 콜센터시스템 개발팀 (이정민)
 * @since 2013.09.28
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("ctScriptAtchDAO")
public class CtScriptAtchDAO extends EgovAbstractMapper {

	/**
	 * 상담스크립트 첨부을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CtScriptAtchVO
	 * @exception Exception
	 */
	public void insertCtScriptAtch(CtScriptAtchVO vo) throws Exception {
		insert("ctScriptAtchDAO.insertCtScriptAtch", vo);
	}

	/**
	 * 상담스크립트 첨부을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CtScriptAtchVO
	 * @exception Exception
	 */
	public void updateCtScriptAtch(CtScriptAtchVO vo) throws Exception {
		update("ctScriptAtchDAO.updateCtScriptAtch", vo);
	}

	/**
	 * 상담스크립트 첨부을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CtScriptAtchVO
	 * @exception Exception
	 */
	public void deleteCtScriptAtch(CtScriptAtchVO vo) throws Exception {
		delete("ctScriptAtchDAO.deleteCtScriptAtch", vo);
	}

	/**
	 * 상담스크립트 첨부을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CtScriptAtchVO
	 * @return 조회한 상담스크립트 첨부
	 * @exception Exception
	 */
	public CtScriptAtchVO selectCtScriptAtch(CtScriptAtchVO vo) throws Exception {
		return (CtScriptAtchVO) selectOne("ctScriptAtchDAO.selectCtScriptAtch", vo);
	}

	/**
	 * 상담스크립트 첨부 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 상담스크립트 첨부 목록
	 * @exception Exception
	 */
	public List<?> selectCtScriptAtchList(CmmDefaultVO searchVO) throws Exception {
		return selectList("ctScriptAtchDAO.selectCtScriptAtchList", searchVO);
	}

	/**
	 * 상담스크립트 첨부 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 상담스크립트 첨부 총 갯수
	 * @exception
	 */
	public int selectCtScriptAtchListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("ctScriptAtchDAO.selectCtScriptAtchListTotCnt", searchVO);
	}

}
