package kr.co.nurilife.cpt.sc.service.impl;

import java.util.List;

import kr.co.nurilife.cpt.sc.service.ScOtpIssueNotiVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : ScOtpIssueNotiMapper.java
 * @Description : 인증번호발급 통지 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.25     황보람         최초생성
 * @ 2019.02.10     이정민         CSR-2019-0432 개인정보 마스킹 적용
 * @ 2022.04.12     황보람         CSR-2022-0422 불필요 로그 정리
 * @ 2022.06.25     황보람         CSR-2022-0242 불필요 로그 정리
 * @ 2024.09.11     최동욱         CSR-2024-0778 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 고객포털 개발팀 (황보람)
 * @since 2018.03.25
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("scOtpIssueNotiMapper")
public interface ScOtpIssueNotiMapper {

	/** 인증번호발급 통지 등록 */
	void registScOtpIssueNoti(ScOtpIssueNotiVO vo) throws Exception;

	/** 인증번호발급 통지 수정 */
	void modifyScOtpIssueNoti(ScOtpIssueNotiVO vo) throws Exception;

	/** 인증번호발급 통지 삭제 */
	void removeScOtpIssueNoti(ScOtpIssueNotiVO vo) throws Exception;

	/** 인증번호발급 통지 상세조회 */
	ScOtpIssueNotiVO retrieveScOtpIssueNoti(ScOtpIssueNotiVO vo) throws Exception;

	/** 인증번호발급 통지 목록조회 */
	List<?> retrieveScOtpIssueNotiList(CmmDefaultVO searchVO) throws Exception;

	/** 인증번호발급 통지 목록 건수 */
	int retrieveScOtpIssueNotiListCnt(CmmDefaultVO searchVO);

}
