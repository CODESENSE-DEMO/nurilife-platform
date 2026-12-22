package kr.co.nurilife.fis.ap.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : ApVendorCrctService.java
 * @Description : 거래처 정정 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.24     한승우         최초생성
 *
 * @author 누리생명 회계·결산시스템 개발팀 (한승우)
 * @since 2012.04.24
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface ApVendorCrctService {

	/**
	 * 거래처 정정을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 ApVendorCrctVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertApVendorCrct(ApVendorCrctVO vo) throws Exception;

	/**
	 * 거래처 정정을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 ApVendorCrctVO
	 * @return void형
	 * @exception Exception
	 */
	void updateApVendorCrct(ApVendorCrctVO vo) throws Exception;

	/**
	 * 거래처 정정을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 ApVendorCrctVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteApVendorCrct(ApVendorCrctVO vo) throws Exception;

	/**
	 * 거래처 정정을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 ApVendorCrctVO
	 * @return 조회한 거래처 정정
	 * @exception Exception
	 */
	ApVendorCrctVO selectApVendorCrct(ApVendorCrctVO vo) throws Exception;

	/**
	 * 거래처 정정 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 거래처 정정 목록
	 * @exception Exception
	 */
	List<?> selectApVendorCrctList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 거래처 정정 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 거래처 정정 총 갯수
	 * @exception
	 */
	int selectApVendorCrctListTotCnt(CmmDefaultVO searchVO);

}
