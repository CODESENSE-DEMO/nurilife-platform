package kr.co.nurilife.ccs.ct.service.impl;

import java.util.List;

import kr.co.nurilife.ccs.ct.service.CtKnowledgeHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : CtKnowledgeHistDAO.java
 * @Description : 지식정보 변경이력에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.24     이정민         최초생성
 * @ 2020.02.28     윤태식         CSR-2020-0099 예외처리 보완
 * @ 2023.06.03     김성훈         CSR-2023-0762 예외처리 보완
 *
 * @author 누리생명 콜센터시스템 개발팀 (이정민)
 * @since 2013.09.24
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("ctKnowledgeHistDAO")
public class CtKnowledgeHistDAO extends EgovAbstractMapper {

	/**
	 * 지식정보 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CtKnowledgeHistVO
	 * @exception Exception
	 */
	public void insertCtKnowledgeHist(CtKnowledgeHistVO vo) throws Exception {
		insert("ctKnowledgeHistDAO.insertCtKnowledgeHist", vo);
	}

	/**
	 * 지식정보 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CtKnowledgeHistVO
	 * @exception Exception
	 */
	public void updateCtKnowledgeHist(CtKnowledgeHistVO vo) throws Exception {
		update("ctKnowledgeHistDAO.updateCtKnowledgeHist", vo);
	}

	/**
	 * 지식정보 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CtKnowledgeHistVO
	 * @exception Exception
	 */
	public void deleteCtKnowledgeHist(CtKnowledgeHistVO vo) throws Exception {
		delete("ctKnowledgeHistDAO.deleteCtKnowledgeHist", vo);
	}

	/**
	 * 지식정보 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CtKnowledgeHistVO
	 * @return 조회한 지식정보 변경이력
	 * @exception Exception
	 */
	public CtKnowledgeHistVO selectCtKnowledgeHist(CtKnowledgeHistVO vo) throws Exception {
		return (CtKnowledgeHistVO) selectOne("ctKnowledgeHistDAO.selectCtKnowledgeHist", vo);
	}

	/**
	 * 지식정보 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 지식정보 변경이력 목록
	 * @exception Exception
	 */
	public List<?> selectCtKnowledgeHistList(CmmDefaultVO searchVO) throws Exception {
		return selectList("ctKnowledgeHistDAO.selectCtKnowledgeHistList", searchVO);
	}

	/**
	 * 지식정보 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 지식정보 변경이력 총 갯수
	 * @exception
	 */
	public int selectCtKnowledgeHistListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("ctKnowledgeHistDAO.selectCtKnowledgeHistListTotCnt", searchVO);
	}

}
