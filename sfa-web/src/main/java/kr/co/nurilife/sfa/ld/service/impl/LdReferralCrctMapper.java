package kr.co.nurilife.sfa.ld.service.impl;

import java.util.List;

import kr.co.nurilife.sfa.ld.service.LdReferralCrctVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : LdReferralCrctMapper.java
 * @Description : 소개 정정 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.14     권혁진         최초생성
 *
 * @author 누리생명 영업지원시스템 개발팀 (권혁진)
 * @since 2015.07.14
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("ldReferralCrctMapper")
public interface LdReferralCrctMapper {

	/** 소개 정정 등록 */
	void registLdReferralCrct(LdReferralCrctVO vo) throws Exception;

	/** 소개 정정 수정 */
	void modifyLdReferralCrct(LdReferralCrctVO vo) throws Exception;

	/** 소개 정정 삭제 */
	void removeLdReferralCrct(LdReferralCrctVO vo) throws Exception;

	/** 소개 정정 상세조회 */
	LdReferralCrctVO retrieveLdReferralCrct(LdReferralCrctVO vo) throws Exception;

	/** 소개 정정 목록조회 */
	List<?> retrieveLdReferralCrctList(CmmDefaultVO searchVO) throws Exception;

	/** 소개 정정 목록 건수 */
	int retrieveLdReferralCrctListCnt(CmmDefaultVO searchVO);

}
