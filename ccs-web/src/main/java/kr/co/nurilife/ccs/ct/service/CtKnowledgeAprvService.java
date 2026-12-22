package kr.co.nurilife.ccs.ct.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : CtKnowledgeAprvService.java
 * @Description : 지식정보 결재 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.03     이정민         최초생성
 *
 * @author 누리생명 콜센터시스템 개발팀 (이정민)
 * @since 2013.09.03
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface CtKnowledgeAprvService {

	/**
	 * 지식정보 결재을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CtKnowledgeAprvVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertCtKnowledgeAprv(CtKnowledgeAprvVO vo) throws Exception;

	/**
	 * 지식정보 결재을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CtKnowledgeAprvVO
	 * @return void형
	 * @exception Exception
	 */
	void updateCtKnowledgeAprv(CtKnowledgeAprvVO vo) throws Exception;

	/**
	 * 지식정보 결재을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CtKnowledgeAprvVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteCtKnowledgeAprv(CtKnowledgeAprvVO vo) throws Exception;

	/**
	 * 지식정보 결재을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CtKnowledgeAprvVO
	 * @return 조회한 지식정보 결재
	 * @exception Exception
	 */
	CtKnowledgeAprvVO selectCtKnowledgeAprv(CtKnowledgeAprvVO vo) throws Exception;

	/**
	 * 지식정보 결재 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 지식정보 결재 목록
	 * @exception Exception
	 */
	List<?> selectCtKnowledgeAprvList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 지식정보 결재 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 지식정보 결재 총 갯수
	 * @exception
	 */
	int selectCtKnowledgeAprvListTotCnt(CmmDefaultVO searchVO);

}
