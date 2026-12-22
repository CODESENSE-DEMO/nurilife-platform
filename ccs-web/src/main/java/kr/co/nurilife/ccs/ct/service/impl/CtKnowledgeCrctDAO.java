package kr.co.nurilife.ccs.ct.service.impl;

import java.util.List;

import kr.co.nurilife.ccs.ct.service.CtKnowledgeCrctVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : CtKnowledgeCrctDAO.java
 * @Description : 지식정보 정정에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.27     윤태식         최초생성
 * @ 2014.04.22     권혁진         CSR-2014-0522 화면 항목 변경
 * @ 2014.09.24     오지은         CSR-2014-0773 신규 상품 대응
 *
 * @author 누리생명 콜센터시스템 개발팀 (윤태식)
 * @since 2013.09.27
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("ctKnowledgeCrctDAO")
public class CtKnowledgeCrctDAO extends EgovAbstractMapper {

	/**
	 * 지식정보 정정을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CtKnowledgeCrctVO
	 * @exception Exception
	 */
	public void insertCtKnowledgeCrct(CtKnowledgeCrctVO vo) throws Exception {
		insert("ctKnowledgeCrctDAO.insertCtKnowledgeCrct", vo);
	}

	/**
	 * 지식정보 정정을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CtKnowledgeCrctVO
	 * @exception Exception
	 */
	public void updateCtKnowledgeCrct(CtKnowledgeCrctVO vo) throws Exception {
		update("ctKnowledgeCrctDAO.updateCtKnowledgeCrct", vo);
	}

	/**
	 * 지식정보 정정을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CtKnowledgeCrctVO
	 * @exception Exception
	 */
	public void deleteCtKnowledgeCrct(CtKnowledgeCrctVO vo) throws Exception {
		delete("ctKnowledgeCrctDAO.deleteCtKnowledgeCrct", vo);
	}

	/**
	 * 지식정보 정정을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CtKnowledgeCrctVO
	 * @return 조회한 지식정보 정정
	 * @exception Exception
	 */
	public CtKnowledgeCrctVO selectCtKnowledgeCrct(CtKnowledgeCrctVO vo) throws Exception {
		return (CtKnowledgeCrctVO) selectOne("ctKnowledgeCrctDAO.selectCtKnowledgeCrct", vo);
	}

	/**
	 * 지식정보 정정 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 지식정보 정정 목록
	 * @exception Exception
	 */
	public List<?> selectCtKnowledgeCrctList(CmmDefaultVO searchVO) throws Exception {
		return selectList("ctKnowledgeCrctDAO.selectCtKnowledgeCrctList", searchVO);
	}

	/**
	 * 지식정보 정정 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 지식정보 정정 총 갯수
	 * @exception
	 */
	public int selectCtKnowledgeCrctListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("ctKnowledgeCrctDAO.selectCtKnowledgeCrctListTotCnt", searchVO);
	}

}
