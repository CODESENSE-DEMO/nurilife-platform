package kr.co.nurilife.sfa.ld.service.impl;

import java.util.List;

import kr.co.nurilife.sfa.ld.service.LdReferralNotiVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : LdReferralNotiMapper.java
 * @Description : 소개 통지 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.10     이정민         최초생성
 * @ 2022.04.28     한승우         CSR-2022-0775 차세대 전환 대응
 * @ 2024.01.13     정수진         CSR-2024-0290 개인정보 마스킹 적용
 * @ 2024.09.22     이정민         CSR-2024-0311 예외처리 보완
 *
 * @author 누리생명 영업지원시스템 개발팀 (이정민)
 * @since 2015.07.10
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("ldReferralNotiMapper")
public interface LdReferralNotiMapper {

	/** 소개 통지 등록 */
	void registLdReferralNoti(LdReferralNotiVO vo) throws Exception;

	/** 소개 통지 수정 */
	void modifyLdReferralNoti(LdReferralNotiVO vo) throws Exception;

	/** 소개 통지 삭제 */
	void removeLdReferralNoti(LdReferralNotiVO vo) throws Exception;

	/** 소개 통지 상세조회 */
	LdReferralNotiVO retrieveLdReferralNoti(LdReferralNotiVO vo) throws Exception;

	/** 소개 통지 목록조회 */
	List<?> retrieveLdReferralNotiList(CmmDefaultVO searchVO) throws Exception;

	/** 소개 통지 목록 건수 */
	int retrieveLdReferralNotiListCnt(CmmDefaultVO searchVO);

}
