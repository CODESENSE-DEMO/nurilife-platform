package kr.co.nurilife.sfa.ld.service.impl;

import java.util.List;

import kr.co.nurilife.sfa.ld.service.LdDbPurchaseAprvVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : LdDbPurchaseAprvMapper.java
 * @Description : DB구매 결재 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.13     윤태식         최초생성
 * @ 2022.10.24     한승우         CSR-2022-0054 개인정보 마스킹 적용
 *
 * @author 누리생명 영업지원시스템 개발팀 (윤태식)
 * @since 2015.07.13
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("ldDbPurchaseAprvMapper")
public interface LdDbPurchaseAprvMapper {

	/** DB구매 결재 등록 */
	void registLdDbPurchaseAprv(LdDbPurchaseAprvVO vo) throws Exception;

	/** DB구매 결재 수정 */
	void modifyLdDbPurchaseAprv(LdDbPurchaseAprvVO vo) throws Exception;

	/** DB구매 결재 삭제 */
	void removeLdDbPurchaseAprv(LdDbPurchaseAprvVO vo) throws Exception;

	/** DB구매 결재 상세조회 */
	LdDbPurchaseAprvVO retrieveLdDbPurchaseAprv(LdDbPurchaseAprvVO vo) throws Exception;

	/** DB구매 결재 목록조회 */
	List<?> retrieveLdDbPurchaseAprvList(CmmDefaultVO searchVO) throws Exception;

	/** DB구매 결재 목록 건수 */
	int retrieveLdDbPurchaseAprvListCnt(CmmDefaultVO searchVO);

}
