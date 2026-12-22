package kr.co.nurilife.sfa.ld.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : LdDbPurchaseHistService.java
 * @Description : DB구매 변경이력 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.24     박지영         최초생성
 *
 * @author 누리생명 영업지원시스템 개발팀 (박지영)
 * @since 2015.07.24
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface LdDbPurchaseHistService {

	/**
	 * DB구매 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 LdDbPurchaseHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registLdDbPurchaseHist(LdDbPurchaseHistVO vo) throws Exception;

	/**
	 * DB구매 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 LdDbPurchaseHistVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyLdDbPurchaseHist(LdDbPurchaseHistVO vo) throws Exception;

	/**
	 * DB구매 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 LdDbPurchaseHistVO
	 * @return void형
	 * @exception Exception
	 */
	void removeLdDbPurchaseHist(LdDbPurchaseHistVO vo) throws Exception;

	/**
	 * DB구매 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 LdDbPurchaseHistVO
	 * @return 조회한 DB구매 변경이력
	 * @exception Exception
	 */
	LdDbPurchaseHistVO retrieveLdDbPurchaseHist(LdDbPurchaseHistVO vo) throws Exception;

	/**
	 * DB구매 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return DB구매 변경이력 목록
	 * @exception Exception
	 */
	List<?> retrieveLdDbPurchaseHistList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * DB구매 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return DB구매 변경이력 총 갯수
	 * @exception
	 */
	int retrieveLdDbPurchaseHistListCnt(CmmDefaultVO searchVO);

}
