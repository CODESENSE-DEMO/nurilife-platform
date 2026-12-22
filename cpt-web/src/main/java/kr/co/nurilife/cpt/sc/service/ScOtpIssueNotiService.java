package kr.co.nurilife.cpt.sc.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : ScOtpIssueNotiService.java
 * @Description : 인증번호발급 통지 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.14     이정민         최초생성
 * @ 2020.08.11     박지영         CSR-2020-0259 불필요 로그 정리
 * @ 2022.10.09     신미경         CSR-2022-0320 차세대 전환 대응
 * @ 2024.10.28     윤태식         CSR-2024-0353 불필요 로그 정리
 *
 * @author 누리생명 고객포털 개발팀 (이정민)
 * @since 2018.03.14
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface ScOtpIssueNotiService {

	/**
	 * 인증번호발급 통지을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 ScOtpIssueNotiVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registScOtpIssueNoti(ScOtpIssueNotiVO vo) throws Exception;

	/**
	 * 인증번호발급 통지을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 ScOtpIssueNotiVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyScOtpIssueNoti(ScOtpIssueNotiVO vo) throws Exception;

	/**
	 * 인증번호발급 통지을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 ScOtpIssueNotiVO
	 * @return void형
	 * @exception Exception
	 */
	void removeScOtpIssueNoti(ScOtpIssueNotiVO vo) throws Exception;

	/**
	 * 인증번호발급 통지을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 ScOtpIssueNotiVO
	 * @return 조회한 인증번호발급 통지
	 * @exception Exception
	 */
	ScOtpIssueNotiVO retrieveScOtpIssueNoti(ScOtpIssueNotiVO vo) throws Exception;

	/**
	 * 인증번호발급 통지 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 인증번호발급 통지 목록
	 * @exception Exception
	 */
	List<?> retrieveScOtpIssueNotiList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 인증번호발급 통지 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 인증번호발급 통지 총 갯수
	 * @exception
	 */
	int retrieveScOtpIssueNotiListCnt(CmmDefaultVO searchVO);

}
