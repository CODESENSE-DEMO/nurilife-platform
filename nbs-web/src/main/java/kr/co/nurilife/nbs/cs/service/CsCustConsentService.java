package kr.co.nurilife.nbs.cs.service;

import java.util.List;

import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

/**
 * @Class Name : CsCustConsentService.java
 * @Description : 고객동의 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.18     서준호         최초생성
 *
 * @author 누리생명 신계약시스템 구축 TF (서준호)
 * @since 2011.03.18
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface CsCustConsentService {

	/**
	 * 고객동의을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CsCustConsentVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertCsCustConsent(CsCustConsentVO vo) throws Exception;

	/**
	 * 고객동의을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CsCustConsentVO
	 * @return void형
	 * @exception Exception
	 */
	void updateCsCustConsent(CsCustConsentVO vo) throws Exception;

	/**
	 * 고객동의을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CsCustConsentVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteCsCustConsent(CsCustConsentVO vo) throws Exception;

	/**
	 * 고객동의을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CsCustConsentVO
	 * @return 조회한 고객동의
	 * @exception Exception
	 */
	CsCustConsentVO selectCsCustConsent(CsCustConsentVO vo) throws Exception;

	/**
	 * 고객동의 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 고객동의 목록
	 * @exception Exception
	 */
	List<?> selectCsCustConsentList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 고객동의 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 고객동의 총 갯수
	 * @exception
	 */
	int selectCsCustConsentListTotCnt(CmmDefaultVO searchVO);

}
