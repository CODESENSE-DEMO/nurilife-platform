package kr.co.nurilife.sfa.ld.service.impl;

import java.util.List;

import kr.co.nurilife.sfa.ld.service.LdDbPurchaseHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : LdDbPurchaseHistMapper.java
 * @Description : DB구매 변경이력 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.13     황보람         최초생성
 * @ 2016.06.22     박지영         CSR-2016-0616 상품 개정 반영
 * @ 2021.01.10     장혜린         CSR-2021-0643 운영 오류 수정
 * @ 2021.11.19     한승우         CSR-2021-0097 화면 항목 변경
 * @ 2024.12.05     권혁진         CSR-2024-0483 운영 오류 수정
 *
 * @author 누리생명 영업지원시스템 개발팀 (황보람)
 * @since 2015.07.13
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("ldDbPurchaseHistMapper")
public interface LdDbPurchaseHistMapper {

	/** DB구매 변경이력 등록 */
	void registLdDbPurchaseHist(LdDbPurchaseHistVO vo) throws Exception;

	/** DB구매 변경이력 수정 */
	void modifyLdDbPurchaseHist(LdDbPurchaseHistVO vo) throws Exception;

	/** DB구매 변경이력 삭제 */
	void removeLdDbPurchaseHist(LdDbPurchaseHistVO vo) throws Exception;

	/** DB구매 변경이력 상세조회 */
	LdDbPurchaseHistVO retrieveLdDbPurchaseHist(LdDbPurchaseHistVO vo) throws Exception;

	/** DB구매 변경이력 목록조회 */
	List<?> retrieveLdDbPurchaseHistList(CmmDefaultVO searchVO) throws Exception;

	/** DB구매 변경이력 목록 건수 */
	int retrieveLdDbPurchaseHistListCnt(CmmDefaultVO searchVO);

}
