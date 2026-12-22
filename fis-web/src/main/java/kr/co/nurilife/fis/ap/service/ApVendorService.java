package kr.co.nurilife.fis.ap.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : ApVendorService.java
 * @Description : 거래처 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.07     오지은         최초생성
 * @ 2019.03.10     신미경         CSR-2019-0799 화면 항목 변경
 * @ 2019.10.18     조은비         CSR-2019-0679 예외처리 보완
 *
 * @author 누리생명 회계·결산시스템 개발팀 (오지은)
 * @since 2012.04.07
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface ApVendorService {

	/**
	 * 거래처을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 ApVendorVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertApVendor(ApVendorVO vo) throws Exception;

	/**
	 * 거래처을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 ApVendorVO
	 * @return void형
	 * @exception Exception
	 */
	void updateApVendor(ApVendorVO vo) throws Exception;

	/**
	 * 거래처을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 ApVendorVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteApVendor(ApVendorVO vo) throws Exception;

	/**
	 * 거래처을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 ApVendorVO
	 * @return 조회한 거래처
	 * @exception Exception
	 */
	ApVendorVO selectApVendor(ApVendorVO vo) throws Exception;

	/**
	 * 거래처 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 거래처 목록
	 * @exception Exception
	 */
	List<?> selectApVendorList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 거래처 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 거래처 총 갯수
	 * @exception
	 */
	int selectApVendorListTotCnt(CmmDefaultVO searchVO);

}
