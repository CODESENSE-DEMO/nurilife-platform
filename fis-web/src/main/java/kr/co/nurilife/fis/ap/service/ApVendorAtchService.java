package kr.co.nurilife.fis.ap.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : ApVendorAtchService.java
 * @Description : 거래처 첨부 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.18     오지은         최초생성
 * @ 2013.04.07     윤태식         CSR-2013-0106 금감원 지적사항 반영
 * @ 2013.11.07     최동욱         CSR-2013-0616 운영 오류 수정
 * @ 2017.02.07     신미경         CSR-2017-0250 페이징 오류 수정
 * @ 2024.12.28     권혁진         CSR-2024-0665 금감원 지적사항 반영
 *
 * @author 누리생명 회계·결산시스템 개발팀 (오지은)
 * @since 2012.04.18
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface ApVendorAtchService {

	/**
	 * 거래처 첨부을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 ApVendorAtchVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertApVendorAtch(ApVendorAtchVO vo) throws Exception;

	/**
	 * 거래처 첨부을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 ApVendorAtchVO
	 * @return void형
	 * @exception Exception
	 */
	void updateApVendorAtch(ApVendorAtchVO vo) throws Exception;

	/**
	 * 거래처 첨부을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 ApVendorAtchVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteApVendorAtch(ApVendorAtchVO vo) throws Exception;

	/**
	 * 거래처 첨부을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 ApVendorAtchVO
	 * @return 조회한 거래처 첨부
	 * @exception Exception
	 */
	ApVendorAtchVO selectApVendorAtch(ApVendorAtchVO vo) throws Exception;

	/**
	 * 거래처 첨부 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 거래처 첨부 목록
	 * @exception Exception
	 */
	List<?> selectApVendorAtchList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 거래처 첨부 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 거래처 첨부 총 갯수
	 * @exception
	 */
	int selectApVendorAtchListTotCnt(CmmDefaultVO searchVO);

}
