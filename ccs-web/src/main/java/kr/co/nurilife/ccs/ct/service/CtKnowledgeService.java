package kr.co.nurilife.ccs.ct.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : CtKnowledgeService.java
 * @Description : 지식정보 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.20     한승우         최초생성
 * @ 2014.08.23     윤태식         CSR-2014-0777 검색조건 기본값 변경
 * @ 2015.05.16     최동욱         CSR-2015-0021 불필요 로그 정리
 * @ 2021.12.20     임재현         CSR-2021-0196 화면 항목 변경
 * @ 2021.12.26     장혜린         CSR-2021-0621 정렬순서 변경
 *
 * @author 누리생명 콜센터시스템 개발팀 (한승우)
 * @since 2013.09.20
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface CtKnowledgeService {

	/**
	 * 지식정보을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CtKnowledgeVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertCtKnowledge(CtKnowledgeVO vo) throws Exception;

	/**
	 * 지식정보을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CtKnowledgeVO
	 * @return void형
	 * @exception Exception
	 */
	void updateCtKnowledge(CtKnowledgeVO vo) throws Exception;

	/**
	 * 지식정보을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CtKnowledgeVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteCtKnowledge(CtKnowledgeVO vo) throws Exception;

	/**
	 * 지식정보을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CtKnowledgeVO
	 * @return 조회한 지식정보
	 * @exception Exception
	 */
	CtKnowledgeVO selectCtKnowledge(CtKnowledgeVO vo) throws Exception;

	/**
	 * 지식정보 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 지식정보 목록
	 * @exception Exception
	 */
	List<?> selectCtKnowledgeList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 지식정보 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 지식정보 총 갯수
	 * @exception
	 */
	int selectCtKnowledgeListTotCnt(CmmDefaultVO searchVO);

}
