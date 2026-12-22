package kr.co.nurilife.cpt.sc.service.impl;

import java.util.List;

import kr.co.nurilife.cpt.sc.service.ScOtpIssueHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : ScOtpIssueHistMapper.java
 * @Description : 인증번호발급 변경이력 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.12     윤태식         최초생성
 * @ 2019.07.05     김성훈         CSR-2019-0138 상품 개정 반영
 *
 * @author 누리생명 고객포털 개발팀 (윤태식)
 * @since 2018.03.12
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("scOtpIssueHistMapper")
public interface ScOtpIssueHistMapper {

	/** 인증번호발급 변경이력 등록 */
	void registScOtpIssueHist(ScOtpIssueHistVO vo) throws Exception;

	/** 인증번호발급 변경이력 수정 */
	void modifyScOtpIssueHist(ScOtpIssueHistVO vo) throws Exception;

	/** 인증번호발급 변경이력 삭제 */
	void removeScOtpIssueHist(ScOtpIssueHistVO vo) throws Exception;

	/** 인증번호발급 변경이력 상세조회 */
	ScOtpIssueHistVO retrieveScOtpIssueHist(ScOtpIssueHistVO vo) throws Exception;

	/** 인증번호발급 변경이력 목록조회 */
	List<?> retrieveScOtpIssueHistList(CmmDefaultVO searchVO) throws Exception;

	/** 인증번호발급 변경이력 목록 건수 */
	int retrieveScOtpIssueHistListCnt(CmmDefaultVO searchVO);

}
