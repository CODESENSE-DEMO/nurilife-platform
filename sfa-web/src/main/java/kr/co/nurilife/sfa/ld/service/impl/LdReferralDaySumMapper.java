package kr.co.nurilife.sfa.ld.service.impl;

import java.util.List;

import kr.co.nurilife.sfa.ld.service.LdReferralDaySumVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : LdReferralDaySumMapper.java
 * @Description : 소개 일집계 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.22     한승우         최초생성
 * @ 2016.04.25     이정민         CSR-2016-0216 성능 개선(인덱스 힌트 추가)
 * @ 2021.09.20     강민호         CSR-2021-0236 조회조건 추가
 *
 * @author 누리생명 영업지원시스템 개발팀 (한승우)
 * @since 2015.07.22
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("ldReferralDaySumMapper")
public interface LdReferralDaySumMapper {

	/** 소개 일집계 등록 */
	void registLdReferralDaySum(LdReferralDaySumVO vo) throws Exception;

	/** 소개 일집계 수정 */
	void modifyLdReferralDaySum(LdReferralDaySumVO vo) throws Exception;

	/** 소개 일집계 삭제 */
	void removeLdReferralDaySum(LdReferralDaySumVO vo) throws Exception;

	/** 소개 일집계 상세조회 */
	LdReferralDaySumVO retrieveLdReferralDaySum(LdReferralDaySumVO vo) throws Exception;

	/** 소개 일집계 목록조회 */
	List<?> retrieveLdReferralDaySumList(CmmDefaultVO searchVO) throws Exception;

	/** 소개 일집계 목록 건수 */
	int retrieveLdReferralDaySumListCnt(CmmDefaultVO searchVO);

}
