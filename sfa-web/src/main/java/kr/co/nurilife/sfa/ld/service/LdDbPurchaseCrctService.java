package kr.co.nurilife.sfa.ld.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : LdDbPurchaseCrctService.java
 * @Description : DB구매 정정 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.01     권혁진         최초생성
 * @ 2017.06.12     한승우         CSR-2017-0467 조회조건 추가
 * @ 2018.06.20     최동욱         CSR-2018-0062 신규 상품 대응
 * @ 2024.09.10     최동욱         CSR-2024-0825 상품 개정 반영
 *
 * @author 누리생명 영업지원시스템 개발팀 (권혁진)
 * @since 2015.07.01
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface LdDbPurchaseCrctService {

	/**
	 * DB구매 정정을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 LdDbPurchaseCrctVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registLdDbPurchaseCrct(LdDbPurchaseCrctVO vo) throws Exception;

	/**
	 * DB구매 정정을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 LdDbPurchaseCrctVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyLdDbPurchaseCrct(LdDbPurchaseCrctVO vo) throws Exception;

	/**
	 * DB구매 정정을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 LdDbPurchaseCrctVO
	 * @return void형
	 * @exception Exception
	 */
	void removeLdDbPurchaseCrct(LdDbPurchaseCrctVO vo) throws Exception;

	/**
	 * DB구매 정정을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 LdDbPurchaseCrctVO
	 * @return 조회한 DB구매 정정
	 * @exception Exception
	 */
	LdDbPurchaseCrctVO retrieveLdDbPurchaseCrct(LdDbPurchaseCrctVO vo) throws Exception;

	/**
	 * DB구매 정정 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return DB구매 정정 목록
	 * @exception Exception
	 */
	List<?> retrieveLdDbPurchaseCrctList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * DB구매 정정 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return DB구매 정정 총 갯수
	 * @exception
	 */
	int retrieveLdDbPurchaseCrctListCnt(CmmDefaultVO searchVO);

}
