package kr.co.nurilife.sfa.ld.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : LdDbPurchaseAprvService.java
 * @Description : DB구매 결재 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.16     장혜린         최초생성
 * @ 2018.07.25     임재현         CSR-2018-0164 검색조건 기본값 변경
 *
 * @author 누리생명 영업지원시스템 개발팀 (장혜린)
 * @since 2015.07.16
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface LdDbPurchaseAprvService {

	/**
	 * DB구매 결재을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 LdDbPurchaseAprvVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registLdDbPurchaseAprv(LdDbPurchaseAprvVO vo) throws Exception;

	/**
	 * DB구매 결재을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 LdDbPurchaseAprvVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyLdDbPurchaseAprv(LdDbPurchaseAprvVO vo) throws Exception;

	/**
	 * DB구매 결재을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 LdDbPurchaseAprvVO
	 * @return void형
	 * @exception Exception
	 */
	void removeLdDbPurchaseAprv(LdDbPurchaseAprvVO vo) throws Exception;

	/**
	 * DB구매 결재을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 LdDbPurchaseAprvVO
	 * @return 조회한 DB구매 결재
	 * @exception Exception
	 */
	LdDbPurchaseAprvVO retrieveLdDbPurchaseAprv(LdDbPurchaseAprvVO vo) throws Exception;

	/**
	 * DB구매 결재 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return DB구매 결재 목록
	 * @exception Exception
	 */
	List<?> retrieveLdDbPurchaseAprvList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * DB구매 결재 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return DB구매 결재 총 갯수
	 * @exception
	 */
	int retrieveLdDbPurchaseAprvListCnt(CmmDefaultVO searchVO);

}
