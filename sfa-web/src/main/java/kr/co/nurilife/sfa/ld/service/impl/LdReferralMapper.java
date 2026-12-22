package kr.co.nurilife.sfa.ld.service.impl;

import java.util.List;

import kr.co.nurilife.sfa.ld.service.LdReferralVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : LdReferralMapper.java
 * @Description : 소개 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.16     임재현         최초생성
 * @ 2019.02.26     서준호         CSR-2019-0864 권한 체크 추가
 * @ 2020.02.04     조은비         CSR-2020-0209 차세대 전환 대응
 *
 * @author 누리생명 영업지원시스템 개발팀 (임재현)
 * @since 2015.07.16
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("ldReferralMapper")
public interface LdReferralMapper {

	/** 소개 등록 */
	void registLdReferral(LdReferralVO vo) throws Exception;

	/** 소개 수정 */
	void modifyLdReferral(LdReferralVO vo) throws Exception;

	/** 소개 삭제 */
	void removeLdReferral(LdReferralVO vo) throws Exception;

	/** 소개 상세조회 */
	LdReferralVO retrieveLdReferral(LdReferralVO vo) throws Exception;

	/** 소개 목록조회 */
	List<?> retrieveLdReferralList(CmmDefaultVO searchVO) throws Exception;

	/** 소개 목록 건수 */
	int retrieveLdReferralListCnt(CmmDefaultVO searchVO);

}
