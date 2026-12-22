package kr.co.nurilife.ccs.ct.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : CtKnowledgeAtchService.java
 * @Description : 지식정보 첨부 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.01     오지은         최초생성
 * @ 2015.09.04     권혁진         CSR-2015-0832 조회조건 추가
 * @ 2024.07.27     장혜린         CSR-2024-0862 불필요 로그 정리
 *
 * @author 누리생명 콜센터시스템 개발팀 (오지은)
 * @since 2013.09.01
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface CtKnowledgeAtchService {

	/**
	 * 지식정보 첨부을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CtKnowledgeAtchVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertCtKnowledgeAtch(CtKnowledgeAtchVO vo) throws Exception;

	/**
	 * 지식정보 첨부을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CtKnowledgeAtchVO
	 * @return void형
	 * @exception Exception
	 */
	void updateCtKnowledgeAtch(CtKnowledgeAtchVO vo) throws Exception;

	/**
	 * 지식정보 첨부을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CtKnowledgeAtchVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteCtKnowledgeAtch(CtKnowledgeAtchVO vo) throws Exception;

	/**
	 * 지식정보 첨부을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CtKnowledgeAtchVO
	 * @return 조회한 지식정보 첨부
	 * @exception Exception
	 */
	CtKnowledgeAtchVO selectCtKnowledgeAtch(CtKnowledgeAtchVO vo) throws Exception;

	/**
	 * 지식정보 첨부 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 지식정보 첨부 목록
	 * @exception Exception
	 */
	List<?> selectCtKnowledgeAtchList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 지식정보 첨부 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 지식정보 첨부 총 갯수
	 * @exception
	 */
	int selectCtKnowledgeAtchListTotCnt(CmmDefaultVO searchVO);

}
