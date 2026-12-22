package kr.co.nurilife.ccs.ct.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : CtScriptCrctService.java
 * @Description : 상담스크립트 정정 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.18     이정민         최초생성
 * @ 2017.10.11     김성훈         CSR-2017-0868 페이징 오류 수정
 * @ 2020.11.21     윤태식         CSR-2020-0489 예외처리 보완
 * @ 2022.09.02     윤태식         CSR-2022-0431 검색조건 기본값 변경
 *
 * @author 누리생명 콜센터시스템 개발팀 (이정민)
 * @since 2013.09.18
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface CtScriptCrctService {

	/**
	 * 상담스크립트 정정을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CtScriptCrctVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertCtScriptCrct(CtScriptCrctVO vo) throws Exception;

	/**
	 * 상담스크립트 정정을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CtScriptCrctVO
	 * @return void형
	 * @exception Exception
	 */
	void updateCtScriptCrct(CtScriptCrctVO vo) throws Exception;

	/**
	 * 상담스크립트 정정을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CtScriptCrctVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteCtScriptCrct(CtScriptCrctVO vo) throws Exception;

	/**
	 * 상담스크립트 정정을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CtScriptCrctVO
	 * @return 조회한 상담스크립트 정정
	 * @exception Exception
	 */
	CtScriptCrctVO selectCtScriptCrct(CtScriptCrctVO vo) throws Exception;

	/**
	 * 상담스크립트 정정 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 상담스크립트 정정 목록
	 * @exception Exception
	 */
	List<?> selectCtScriptCrctList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 상담스크립트 정정 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 상담스크립트 정정 총 갯수
	 * @exception
	 */
	int selectCtScriptCrctListTotCnt(CmmDefaultVO searchVO);

}
