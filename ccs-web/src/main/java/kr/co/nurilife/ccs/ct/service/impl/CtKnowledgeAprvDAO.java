package kr.co.nurilife.ccs.ct.service.impl;

import java.util.List;

import kr.co.nurilife.ccs.ct.service.CtKnowledgeAprvVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : CtKnowledgeAprvDAO.java
 * @Description : 지식정보 결재에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.20     박지영         최초생성
 * @ 2019.04.14     오지은         CSR-2019-0128 차세대 전환 대응
 * @ 2021.06.04     박지영         CSR-2021-0758 상품 개정 반영
 *
 * @author 누리생명 콜센터시스템 개발팀 (박지영)
 * @since 2013.09.20
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("ctKnowledgeAprvDAO")
public class CtKnowledgeAprvDAO extends EgovAbstractMapper {

	/**
	 * 지식정보 결재을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CtKnowledgeAprvVO
	 * @exception Exception
	 */
	public void insertCtKnowledgeAprv(CtKnowledgeAprvVO vo) throws Exception {
		insert("ctKnowledgeAprvDAO.insertCtKnowledgeAprv", vo);
	}

	/**
	 * 지식정보 결재을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CtKnowledgeAprvVO
	 * @exception Exception
	 */
	public void updateCtKnowledgeAprv(CtKnowledgeAprvVO vo) throws Exception {
		update("ctKnowledgeAprvDAO.updateCtKnowledgeAprv", vo);
	}

	/**
	 * 지식정보 결재을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CtKnowledgeAprvVO
	 * @exception Exception
	 */
	public void deleteCtKnowledgeAprv(CtKnowledgeAprvVO vo) throws Exception {
		delete("ctKnowledgeAprvDAO.deleteCtKnowledgeAprv", vo);
	}

	/**
	 * 지식정보 결재을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CtKnowledgeAprvVO
	 * @return 조회한 지식정보 결재
	 * @exception Exception
	 */
	public CtKnowledgeAprvVO selectCtKnowledgeAprv(CtKnowledgeAprvVO vo) throws Exception {
		return (CtKnowledgeAprvVO) selectOne("ctKnowledgeAprvDAO.selectCtKnowledgeAprv", vo);
	}

	/**
	 * 지식정보 결재 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 지식정보 결재 목록
	 * @exception Exception
	 */
	public List<?> selectCtKnowledgeAprvList(CmmDefaultVO searchVO) throws Exception {
		return selectList("ctKnowledgeAprvDAO.selectCtKnowledgeAprvList", searchVO);
	}

	/**
	 * 지식정보 결재 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 지식정보 결재 총 갯수
	 * @exception
	 */
	public int selectCtKnowledgeAprvListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("ctKnowledgeAprvDAO.selectCtKnowledgeAprvListTotCnt", searchVO);
	}

}
