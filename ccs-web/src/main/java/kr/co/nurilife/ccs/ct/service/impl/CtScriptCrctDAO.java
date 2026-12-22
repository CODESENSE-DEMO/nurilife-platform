package kr.co.nurilife.ccs.ct.service.impl;

import java.util.List;

import kr.co.nurilife.ccs.ct.service.CtScriptCrctVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : CtScriptCrctDAO.java
 * @Description : 상담스크립트 정정에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.18     서준호         최초생성
 * @ 2014.05.27     강민호         CSR-2014-0726 운영 오류 수정
 * @ 2018.03.21     권혁진         CSR-2018-0261 검색조건 기본값 변경
 * @ 2023.08.02     권혁진         CSR-2023-0234 조회조건 추가
 *
 * @author 누리생명 콜센터시스템 개발팀 (서준호)
 * @since 2013.09.18
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("ctScriptCrctDAO")
public class CtScriptCrctDAO extends EgovAbstractMapper {

	/**
	 * 상담스크립트 정정을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CtScriptCrctVO
	 * @exception Exception
	 */
	public void insertCtScriptCrct(CtScriptCrctVO vo) throws Exception {
		insert("ctScriptCrctDAO.insertCtScriptCrct", vo);
	}

	/**
	 * 상담스크립트 정정을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CtScriptCrctVO
	 * @exception Exception
	 */
	public void updateCtScriptCrct(CtScriptCrctVO vo) throws Exception {
		update("ctScriptCrctDAO.updateCtScriptCrct", vo);
	}

	/**
	 * 상담스크립트 정정을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CtScriptCrctVO
	 * @exception Exception
	 */
	public void deleteCtScriptCrct(CtScriptCrctVO vo) throws Exception {
		delete("ctScriptCrctDAO.deleteCtScriptCrct", vo);
	}

	/**
	 * 상담스크립트 정정을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CtScriptCrctVO
	 * @return 조회한 상담스크립트 정정
	 * @exception Exception
	 */
	public CtScriptCrctVO selectCtScriptCrct(CtScriptCrctVO vo) throws Exception {
		return (CtScriptCrctVO) selectOne("ctScriptCrctDAO.selectCtScriptCrct", vo);
	}

	/**
	 * 상담스크립트 정정 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 상담스크립트 정정 목록
	 * @exception Exception
	 */
	public List<?> selectCtScriptCrctList(CmmDefaultVO searchVO) throws Exception {
		return selectList("ctScriptCrctDAO.selectCtScriptCrctList", searchVO);
	}

	/**
	 * 상담스크립트 정정 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 상담스크립트 정정 총 갯수
	 * @exception
	 */
	public int selectCtScriptCrctListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("ctScriptCrctDAO.selectCtScriptCrctListTotCnt", searchVO);
	}

}
