package kr.co.nurilife.cpt.sc.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : ScOtpIssueErrService.java
 * @Description : 인증번호발급 오류 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.18     박지영         최초생성
 * @ 2020.11.04     오지은         CSR-2020-0048 불필요 로그 정리
 * @ 2023.01.13     박지영         CSR-2023-0899 운영 오류 수정
 * @ 2024.02.11     임재현         CSR-2024-0805 정렬순서 변경
 *
 * @author 누리생명 고객포털 개발팀 (박지영)
 * @since 2018.03.18
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface ScOtpIssueErrService {

	/**
	 * 인증번호발급 오류을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 ScOtpIssueErrVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registScOtpIssueErr(ScOtpIssueErrVO vo) throws Exception;

	/**
	 * 인증번호발급 오류을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 ScOtpIssueErrVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyScOtpIssueErr(ScOtpIssueErrVO vo) throws Exception;

	/**
	 * 인증번호발급 오류을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 ScOtpIssueErrVO
	 * @return void형
	 * @exception Exception
	 */
	void removeScOtpIssueErr(ScOtpIssueErrVO vo) throws Exception;

	/**
	 * 인증번호발급 오류을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 ScOtpIssueErrVO
	 * @return 조회한 인증번호발급 오류
	 * @exception Exception
	 */
	ScOtpIssueErrVO retrieveScOtpIssueErr(ScOtpIssueErrVO vo) throws Exception;

	/**
	 * 인증번호발급 오류 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 인증번호발급 오류 목록
	 * @exception Exception
	 */
	List<?> retrieveScOtpIssueErrList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 인증번호발급 오류 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 인증번호발급 오류 총 갯수
	 * @exception
	 */
	int retrieveScOtpIssueErrListCnt(CmmDefaultVO searchVO);

}
