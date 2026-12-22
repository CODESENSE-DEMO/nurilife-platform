package kr.co.nurilife.cpt.sc.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : ScOtpIssueService.java
 * @Description : 인증번호발급 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.13     임재현         최초생성
 * @ 2024.02.18     임재현         CSR-2024-0255 상품 개정 반영
 *
 * @author 누리생명 고객포털 개발팀 (임재현)
 * @since 2018.03.13
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface ScOtpIssueService {

	/**
	 * 인증번호발급을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 ScOtpIssueVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registScOtpIssue(ScOtpIssueVO vo) throws Exception;

	/**
	 * 인증번호발급을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 ScOtpIssueVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyScOtpIssue(ScOtpIssueVO vo) throws Exception;

	/**
	 * 인증번호발급을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 ScOtpIssueVO
	 * @return void형
	 * @exception Exception
	 */
	void removeScOtpIssue(ScOtpIssueVO vo) throws Exception;

	/**
	 * 인증번호발급을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 ScOtpIssueVO
	 * @return 조회한 인증번호발급
	 * @exception Exception
	 */
	ScOtpIssueVO retrieveScOtpIssue(ScOtpIssueVO vo) throws Exception;

	/**
	 * 인증번호발급 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 인증번호발급 목록
	 * @exception Exception
	 */
	List<?> retrieveScOtpIssueList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 인증번호발급 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 인증번호발급 총 갯수
	 * @exception
	 */
	int retrieveScOtpIssueListCnt(CmmDefaultVO searchVO);

}
