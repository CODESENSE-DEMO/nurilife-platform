package kr.co.nurilife.dws.dq.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : DqQualityRuleErrService.java
 * @Description : 품질규칙 오류 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.21     강민호         최초생성
 *
 * @author 누리생명 정보계시스템 개발팀 (강민호)
 * @since 2017.01.21
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface DqQualityRuleErrService {

	/**
	 * 품질규칙 오류을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 DqQualityRuleErrVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registDqQualityRuleErr(DqQualityRuleErrVO vo) throws Exception;

	/**
	 * 품질규칙 오류을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 DqQualityRuleErrVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyDqQualityRuleErr(DqQualityRuleErrVO vo) throws Exception;

	/**
	 * 품질규칙 오류을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 DqQualityRuleErrVO
	 * @return void형
	 * @exception Exception
	 */
	void removeDqQualityRuleErr(DqQualityRuleErrVO vo) throws Exception;

	/**
	 * 품질규칙 오류을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 DqQualityRuleErrVO
	 * @return 조회한 품질규칙 오류
	 * @exception Exception
	 */
	DqQualityRuleErrVO retrieveDqQualityRuleErr(DqQualityRuleErrVO vo) throws Exception;

	/**
	 * 품질규칙 오류 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 품질규칙 오류 목록
	 * @exception Exception
	 */
	List<?> retrieveDqQualityRuleErrList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 품질규칙 오류 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 품질규칙 오류 총 갯수
	 * @exception
	 */
	int retrieveDqQualityRuleErrListCnt(CmmDefaultVO searchVO);

}
