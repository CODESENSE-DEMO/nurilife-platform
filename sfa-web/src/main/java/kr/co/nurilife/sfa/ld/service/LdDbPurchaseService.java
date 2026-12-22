package kr.co.nurilife.sfa.ld.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : LdDbPurchaseService.java
 * @Description : DB구매 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.24     강민호         최초생성
 * @ 2019.06.26     정수진         CSR-2019-0501 성능 개선(인덱스 힌트 추가)
 * @ 2020.07.16     이정민         CSR-2020-0803 차세대 전환 대응
 * @ 2021.05.09     강민호         CSR-2021-0534 운영 오류 수정
 *
 * @author 누리생명 영업지원시스템 개발팀 (강민호)
 * @since 2015.07.24
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface LdDbPurchaseService {

	/**
	 * DB구매을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 LdDbPurchaseVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registLdDbPurchase(LdDbPurchaseVO vo) throws Exception;

	/**
	 * DB구매을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 LdDbPurchaseVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyLdDbPurchase(LdDbPurchaseVO vo) throws Exception;

	/**
	 * DB구매을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 LdDbPurchaseVO
	 * @return void형
	 * @exception Exception
	 */
	void removeLdDbPurchase(LdDbPurchaseVO vo) throws Exception;

	/**
	 * DB구매을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 LdDbPurchaseVO
	 * @return 조회한 DB구매
	 * @exception Exception
	 */
	LdDbPurchaseVO retrieveLdDbPurchase(LdDbPurchaseVO vo) throws Exception;

	/**
	 * DB구매 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return DB구매 목록
	 * @exception Exception
	 */
	List<?> retrieveLdDbPurchaseList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * DB구매 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return DB구매 총 갯수
	 * @exception
	 */
	int retrieveLdDbPurchaseListCnt(CmmDefaultVO searchVO);

}
