package kr.co.nurilife.sfa.ld.service.impl;

import java.util.List;

import kr.co.nurilife.sfa.ld.service.LdDbPurchaseVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : LdDbPurchaseMapper.java
 * @Description : DB구매 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.24     윤태식         최초생성
 * @ 2021.08.14     강민호         CSR-2021-0733 컬럼 추가에 따른 수정
 * @ 2024.07.01     김성훈         CSR-2024-0864 조회조건 추가
 *
 * @author 누리생명 영업지원시스템 개발팀 (윤태식)
 * @since 2015.07.24
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("ldDbPurchaseMapper")
public interface LdDbPurchaseMapper {

	/** DB구매 등록 */
	void registLdDbPurchase(LdDbPurchaseVO vo) throws Exception;

	/** DB구매 수정 */
	void modifyLdDbPurchase(LdDbPurchaseVO vo) throws Exception;

	/** DB구매 삭제 */
	void removeLdDbPurchase(LdDbPurchaseVO vo) throws Exception;

	/** DB구매 상세조회 */
	LdDbPurchaseVO retrieveLdDbPurchase(LdDbPurchaseVO vo) throws Exception;

	/** DB구매 목록조회 */
	List<?> retrieveLdDbPurchaseList(CmmDefaultVO searchVO) throws Exception;

	/** DB구매 목록 건수 */
	int retrieveLdDbPurchaseListCnt(CmmDefaultVO searchVO);

}
