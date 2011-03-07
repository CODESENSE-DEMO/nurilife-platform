package kr.co.nurilife.nbs.cs.service;

import java.util.List;

import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

/**
 * @Class Name : CsCustomerService.java
 * @Description : 고객 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.14     한승우         최초생성
 * @ 2019.04.16     서준호         CSR-2019-0283 차세대 전환 대응
 * @ 2021.07.07     이정민         CSR-2021-0617 상품 개정 반영
 * @ 2024.02.28     이정민         CSR-2024-0664 화면 항목 변경
 *
 * @author 누리생명 신계약시스템 구축 TF (한승우)
 * @since 2011.03.14
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface CsCustomerService {

	/**
	 * 고객을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CsCustomerVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertCsCustomer(CsCustomerVO vo) throws Exception;

	/**
	 * 고객을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CsCustomerVO
	 * @return void형
	 * @exception Exception
	 */
	void updateCsCustomer(CsCustomerVO vo) throws Exception;

	/**
	 * 고객을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CsCustomerVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteCsCustomer(CsCustomerVO vo) throws Exception;

	/**
	 * 고객을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CsCustomerVO
	 * @return 조회한 고객
	 * @exception Exception
	 */
	CsCustomerVO selectCsCustomer(CsCustomerVO vo) throws Exception;

	/**
	 * 고객 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 고객 목록
	 * @exception Exception
	 */
	List<?> selectCsCustomerList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 고객 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 고객 총 갯수
	 * @exception
	 */
	int selectCsCustomerListTotCnt(CmmDefaultVO searchVO);

}
