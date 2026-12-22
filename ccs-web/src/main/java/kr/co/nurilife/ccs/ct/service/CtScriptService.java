package kr.co.nurilife.ccs.ct.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : CtScriptService.java
 * @Description : 상담스크립트 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.12     김성훈         최초생성
 * @ 2018.02.17     한승우         CSR-2018-0854 컬럼 추가에 따른 수정
 * @ 2023.07.16     윤태식         CSR-2023-0638 컬럼 추가에 따른 수정
 * @ 2023.12.28     조은비         CSR-2023-0539 페이징 오류 수정
 *
 * @author 누리생명 콜센터시스템 개발팀 (김성훈)
 * @since 2013.09.12
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface CtScriptService {

	/**
	 * 상담스크립트을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CtScriptVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertCtScript(CtScriptVO vo) throws Exception;

	/**
	 * 상담스크립트을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CtScriptVO
	 * @return void형
	 * @exception Exception
	 */
	void updateCtScript(CtScriptVO vo) throws Exception;

	/**
	 * 상담스크립트을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CtScriptVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteCtScript(CtScriptVO vo) throws Exception;

	/**
	 * 상담스크립트을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CtScriptVO
	 * @return 조회한 상담스크립트
	 * @exception Exception
	 */
	CtScriptVO selectCtScript(CtScriptVO vo) throws Exception;

	/**
	 * 상담스크립트 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 상담스크립트 목록
	 * @exception Exception
	 */
	List<?> selectCtScriptList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 상담스크립트 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 상담스크립트 총 갯수
	 * @exception
	 */
	int selectCtScriptListTotCnt(CmmDefaultVO searchVO);

}
