package kr.co.nurilife.ccs.ct.service.impl;

import java.util.List;

import kr.co.nurilife.ccs.ct.service.CtKnowledgeVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : CtKnowledgeDAO.java
 * @Description : 지식정보에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.07     장혜린         최초생성
 *
 * @author 누리생명 콜센터시스템 개발팀 (장혜린)
 * @since 2013.09.07
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("ctKnowledgeDAO")
public class CtKnowledgeDAO extends EgovAbstractMapper {

	/**
	 * 지식정보을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CtKnowledgeVO
	 * @exception Exception
	 */
	public void insertCtKnowledge(CtKnowledgeVO vo) throws Exception {
		insert("ctKnowledgeDAO.insertCtKnowledge", vo);
	}

	/**
	 * 지식정보을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CtKnowledgeVO
	 * @exception Exception
	 */
	public void updateCtKnowledge(CtKnowledgeVO vo) throws Exception {
		update("ctKnowledgeDAO.updateCtKnowledge", vo);
	}

	/**
	 * 지식정보을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CtKnowledgeVO
	 * @exception Exception
	 */
	public void deleteCtKnowledge(CtKnowledgeVO vo) throws Exception {
		delete("ctKnowledgeDAO.deleteCtKnowledge", vo);
	}

	/**
	 * 지식정보을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CtKnowledgeVO
	 * @return 조회한 지식정보
	 * @exception Exception
	 */
	public CtKnowledgeVO selectCtKnowledge(CtKnowledgeVO vo) throws Exception {
		return (CtKnowledgeVO) selectOne("ctKnowledgeDAO.selectCtKnowledge", vo);
	}

	/**
	 * 지식정보 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 지식정보 목록
	 * @exception Exception
	 */
	public List<?> selectCtKnowledgeList(CmmDefaultVO searchVO) throws Exception {
		return selectList("ctKnowledgeDAO.selectCtKnowledgeList", searchVO);
	}

	/**
	 * 지식정보 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 지식정보 총 갯수
	 * @exception
	 */
	public int selectCtKnowledgeListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("ctKnowledgeDAO.selectCtKnowledgeListTotCnt", searchVO);
	}

}
