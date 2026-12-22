package kr.co.nurilife.ccs.ct.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : CtKnowledgeHistService.java
 * @Description : 지식정보 변경이력 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.26     윤태식         최초생성
 * @ 2015.04.21     서준호         CSR-2015-0578 신규 상품 대응
 * @ 2024.06.16     권혁진         CSR-2024-0501 예외처리 보완
 *
 * @author 누리생명 콜센터시스템 개발팀 (윤태식)
 * @since 2013.09.26
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface CtKnowledgeHistService {

	/**
	 * 지식정보 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CtKnowledgeHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertCtKnowledgeHist(CtKnowledgeHistVO vo) throws Exception;

	/**
	 * 지식정보 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CtKnowledgeHistVO
	 * @return void형
	 * @exception Exception
	 */
	void updateCtKnowledgeHist(CtKnowledgeHistVO vo) throws Exception;

	/**
	 * 지식정보 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CtKnowledgeHistVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteCtKnowledgeHist(CtKnowledgeHistVO vo) throws Exception;

	/**
	 * 지식정보 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CtKnowledgeHistVO
	 * @return 조회한 지식정보 변경이력
	 * @exception Exception
	 */
	CtKnowledgeHistVO selectCtKnowledgeHist(CtKnowledgeHistVO vo) throws Exception;

	/**
	 * 지식정보 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 지식정보 변경이력 목록
	 * @exception Exception
	 */
	List<?> selectCtKnowledgeHistList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 지식정보 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 지식정보 변경이력 총 갯수
	 * @exception
	 */
	int selectCtKnowledgeHistListTotCnt(CmmDefaultVO searchVO);

}
