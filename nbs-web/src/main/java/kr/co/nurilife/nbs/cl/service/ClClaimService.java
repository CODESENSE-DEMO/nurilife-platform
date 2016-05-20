package kr.co.nurilife.nbs.cl.service;

import java.util.List;

import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

/**
 * @Class Name : ClClaimService.java
 * @Description : 보험금청구 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.10     임재현         최초생성
 *
 * @author 누리생명 신계약시스템 구축 TF (임재현)
 * @since 2016.05.10
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface ClClaimService {

	/**
	 * 보험금청구을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 ClClaimVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registClClaim(ClClaimVO vo) throws Exception;

	/**
	 * 보험금청구을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 ClClaimVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyClClaim(ClClaimVO vo) throws Exception;

	/**
	 * 보험금청구을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 ClClaimVO
	 * @return void형
	 * @exception Exception
	 */
	void removeClClaim(ClClaimVO vo) throws Exception;

	/**
	 * 보험금청구을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 ClClaimVO
	 * @return 조회한 보험금청구
	 * @exception Exception
	 */
	ClClaimVO retrieveClClaim(ClClaimVO vo) throws Exception;

	/**
	 * 보험금청구 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 보험금청구 목록
	 * @exception Exception
	 */
	List<?> retrieveClClaimList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 보험금청구 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 보험금청구 총 갯수
	 * @exception
	 */
	int retrieveClClaimListCnt(CmmDefaultVO searchVO);

}
