package kr.co.nurilife.nbs.uw.service;

import java.util.List;

import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

/**
 * @Class Name : UwAuthorityService.java
 * @Description : 심사권한 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.26     강민호         최초생성
 * @ 2014.04.06     이정민         CSR-2014-0858 신규 상품 대응
 *
 * @author 누리생명 신계약시스템 구축 TF (강민호)
 * @since 2011.03.26
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface UwAuthorityService {

	/**
	 * 심사권한을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 UwAuthorityVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertUwAuthority(UwAuthorityVO vo) throws Exception;

	/**
	 * 심사권한을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 UwAuthorityVO
	 * @return void형
	 * @exception Exception
	 */
	void updateUwAuthority(UwAuthorityVO vo) throws Exception;

	/**
	 * 심사권한을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 UwAuthorityVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteUwAuthority(UwAuthorityVO vo) throws Exception;

	/**
	 * 심사권한을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 UwAuthorityVO
	 * @return 조회한 심사권한
	 * @exception Exception
	 */
	UwAuthorityVO selectUwAuthority(UwAuthorityVO vo) throws Exception;

	/**
	 * 심사권한 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 심사권한 목록
	 * @exception Exception
	 */
	List<?> selectUwAuthorityList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 심사권한 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 심사권한 총 갯수
	 * @exception
	 */
	int selectUwAuthorityListTotCnt(CmmDefaultVO searchVO);

}
