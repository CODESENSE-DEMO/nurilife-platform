package kr.co.nurilife.ccs.ct.service.impl;

import java.util.List;

import kr.co.nurilife.ccs.ct.service.CtKnowledgeAtchVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : CtKnowledgeAtchDAO.java
 * @Description : 지식정보 첨부에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.04     정수진         최초생성
 * @ 2014.10.25     최동욱         CSR-2014-0737 신규 상품 대응
 *
 * @author 누리생명 콜센터시스템 개발팀 (정수진)
 * @since 2013.09.04
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("ctKnowledgeAtchDAO")
public class CtKnowledgeAtchDAO extends EgovAbstractMapper {

	/**
	 * 지식정보 첨부을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CtKnowledgeAtchVO
	 * @exception Exception
	 */
	public void insertCtKnowledgeAtch(CtKnowledgeAtchVO vo) throws Exception {
		insert("ctKnowledgeAtchDAO.insertCtKnowledgeAtch", vo);
	}

	/**
	 * 지식정보 첨부을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CtKnowledgeAtchVO
	 * @exception Exception
	 */
	public void updateCtKnowledgeAtch(CtKnowledgeAtchVO vo) throws Exception {
		update("ctKnowledgeAtchDAO.updateCtKnowledgeAtch", vo);
	}

	/**
	 * 지식정보 첨부을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CtKnowledgeAtchVO
	 * @exception Exception
	 */
	public void deleteCtKnowledgeAtch(CtKnowledgeAtchVO vo) throws Exception {
		delete("ctKnowledgeAtchDAO.deleteCtKnowledgeAtch", vo);
	}

	/**
	 * 지식정보 첨부을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CtKnowledgeAtchVO
	 * @return 조회한 지식정보 첨부
	 * @exception Exception
	 */
	public CtKnowledgeAtchVO selectCtKnowledgeAtch(CtKnowledgeAtchVO vo) throws Exception {
		return (CtKnowledgeAtchVO) selectOne("ctKnowledgeAtchDAO.selectCtKnowledgeAtch", vo);
	}

	/**
	 * 지식정보 첨부 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 지식정보 첨부 목록
	 * @exception Exception
	 */
	public List<?> selectCtKnowledgeAtchList(CmmDefaultVO searchVO) throws Exception {
		return selectList("ctKnowledgeAtchDAO.selectCtKnowledgeAtchList", searchVO);
	}

	/**
	 * 지식정보 첨부 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 지식정보 첨부 총 갯수
	 * @exception
	 */
	public int selectCtKnowledgeAtchListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("ctKnowledgeAtchDAO.selectCtKnowledgeAtchListTotCnt", searchVO);
	}

}
