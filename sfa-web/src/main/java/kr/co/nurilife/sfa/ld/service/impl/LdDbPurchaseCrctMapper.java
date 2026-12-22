package kr.co.nurilife.sfa.ld.service.impl;

import java.util.List;

import kr.co.nurilife.sfa.ld.service.LdDbPurchaseCrctVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : LdDbPurchaseCrctMapper.java
 * @Description : DB구매 정정 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.07     한승우         최초생성
 * @ 2017.03.18     강민호         CSR-2017-0479 검색조건 기본값 변경
 * @ 2024.11.08     이정민         CSR-2024-0073 검색조건 기본값 변경
 *
 * @author 누리생명 영업지원시스템 개발팀 (한승우)
 * @since 2015.07.07
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("ldDbPurchaseCrctMapper")
public interface LdDbPurchaseCrctMapper {

	/** DB구매 정정 등록 */
	void registLdDbPurchaseCrct(LdDbPurchaseCrctVO vo) throws Exception;

	/** DB구매 정정 수정 */
	void modifyLdDbPurchaseCrct(LdDbPurchaseCrctVO vo) throws Exception;

	/** DB구매 정정 삭제 */
	void removeLdDbPurchaseCrct(LdDbPurchaseCrctVO vo) throws Exception;

	/** DB구매 정정 상세조회 */
	LdDbPurchaseCrctVO retrieveLdDbPurchaseCrct(LdDbPurchaseCrctVO vo) throws Exception;

	/** DB구매 정정 목록조회 */
	List<?> retrieveLdDbPurchaseCrctList(CmmDefaultVO searchVO) throws Exception;

	/** DB구매 정정 목록 건수 */
	int retrieveLdDbPurchaseCrctListCnt(CmmDefaultVO searchVO);

}
