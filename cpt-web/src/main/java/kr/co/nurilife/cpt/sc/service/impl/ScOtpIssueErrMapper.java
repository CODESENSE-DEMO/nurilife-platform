package kr.co.nurilife.cpt.sc.service.impl;

import java.util.List;

import kr.co.nurilife.cpt.sc.service.ScOtpIssueErrVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : ScOtpIssueErrMapper.java
 * @Description : 인증번호발급 오류 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.14     한승우         최초생성
 * @ 2023.12.27     최동욱         CSR-2023-0219 화면 항목 변경
 *
 * @author 누리생명 고객포털 개발팀 (한승우)
 * @since 2018.03.14
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("scOtpIssueErrMapper")
public interface ScOtpIssueErrMapper {

	/** 인증번호발급 오류 등록 */
	void registScOtpIssueErr(ScOtpIssueErrVO vo) throws Exception;

	/** 인증번호발급 오류 수정 */
	void modifyScOtpIssueErr(ScOtpIssueErrVO vo) throws Exception;

	/** 인증번호발급 오류 삭제 */
	void removeScOtpIssueErr(ScOtpIssueErrVO vo) throws Exception;

	/** 인증번호발급 오류 상세조회 */
	ScOtpIssueErrVO retrieveScOtpIssueErr(ScOtpIssueErrVO vo) throws Exception;

	/** 인증번호발급 오류 목록조회 */
	List<?> retrieveScOtpIssueErrList(CmmDefaultVO searchVO) throws Exception;

	/** 인증번호발급 오류 목록 건수 */
	int retrieveScOtpIssueErrListCnt(CmmDefaultVO searchVO);

}
