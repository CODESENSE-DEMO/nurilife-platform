package kr.co.nurilife.cpt.sc.service.impl;

import java.util.List;

import kr.co.nurilife.cpt.sc.service.ScOtpIssueVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : ScOtpIssueMapper.java
 * @Description : 인증번호발급 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.13     정수진         최초생성
 * @ 2020.06.10     권혁진         CSR-2020-0559 권한 체크 추가
 * @ 2021.12.14     황보람         CSR-2021-0807 예외처리 보완
 * @ 2022.05.19     박지영         CSR-2022-0835 금감원 지적사항 반영
 * @ 2023.01.15     오지은         CSR-2023-0530 조회조건 추가
 *
 * @author 누리생명 고객포털 개발팀 (정수진)
 * @since 2018.03.13
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("scOtpIssueMapper")
public interface ScOtpIssueMapper {

	/** 인증번호발급 등록 */
	void registScOtpIssue(ScOtpIssueVO vo) throws Exception;

	/** 인증번호발급 수정 */
	void modifyScOtpIssue(ScOtpIssueVO vo) throws Exception;

	/** 인증번호발급 삭제 */
	void removeScOtpIssue(ScOtpIssueVO vo) throws Exception;

	/** 인증번호발급 상세조회 */
	ScOtpIssueVO retrieveScOtpIssue(ScOtpIssueVO vo) throws Exception;

	/** 인증번호발급 목록조회 */
	List<?> retrieveScOtpIssueList(CmmDefaultVO searchVO) throws Exception;

	/** 인증번호발급 목록 건수 */
	int retrieveScOtpIssueListCnt(CmmDefaultVO searchVO);

}
