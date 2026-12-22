package kr.co.nurilife.sfa.ld.service.impl;

import java.util.List;

import kr.co.nurilife.sfa.ld.service.LdReferralHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : LdReferralHistMapper.java
 * @Description : 소개 변경이력 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.22     박지영         최초생성
 *
 * @author 누리생명 영업지원시스템 개발팀 (박지영)
 * @since 2015.07.22
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("ldReferralHistMapper")
public interface LdReferralHistMapper {

	/** 소개 변경이력 등록 */
	void registLdReferralHist(LdReferralHistVO vo) throws Exception;

	/** 소개 변경이력 수정 */
	void modifyLdReferralHist(LdReferralHistVO vo) throws Exception;

	/** 소개 변경이력 삭제 */
	void removeLdReferralHist(LdReferralHistVO vo) throws Exception;

	/** 소개 변경이력 상세조회 */
	LdReferralHistVO retrieveLdReferralHist(LdReferralHistVO vo) throws Exception;

	/** 소개 변경이력 목록조회 */
	List<?> retrieveLdReferralHistList(CmmDefaultVO searchVO) throws Exception;

	/** 소개 변경이력 목록 건수 */
	int retrieveLdReferralHistListCnt(CmmDefaultVO searchVO);

}
