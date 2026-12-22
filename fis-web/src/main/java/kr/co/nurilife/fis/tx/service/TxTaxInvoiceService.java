package kr.co.nurilife.fis.tx.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : TxTaxInvoiceService.java
 * @Description : 세금계산서 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.09     강민호         최초생성
 * @ 2014.06.02     조은비         CSR-2014-0662 페이징 오류 수정
 * @ 2019.04.13     최동욱         CSR-2019-0073 정렬순서 변경
 * @ 2024.05.24     최동욱         CSR-2024-0168 상품 개정 반영
 *
 * @author 누리생명 회계·결산시스템 개발팀 (강민호)
 * @since 2012.04.09
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface TxTaxInvoiceService {

	/**
	 * 세금계산서을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 TxTaxInvoiceVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertTxTaxInvoice(TxTaxInvoiceVO vo) throws Exception;

	/**
	 * 세금계산서을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 TxTaxInvoiceVO
	 * @return void형
	 * @exception Exception
	 */
	void updateTxTaxInvoice(TxTaxInvoiceVO vo) throws Exception;

	/**
	 * 세금계산서을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 TxTaxInvoiceVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteTxTaxInvoice(TxTaxInvoiceVO vo) throws Exception;

	/**
	 * 세금계산서을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 TxTaxInvoiceVO
	 * @return 조회한 세금계산서
	 * @exception Exception
	 */
	TxTaxInvoiceVO selectTxTaxInvoice(TxTaxInvoiceVO vo) throws Exception;

	/**
	 * 세금계산서 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 세금계산서 목록
	 * @exception Exception
	 */
	List<?> selectTxTaxInvoiceList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 세금계산서 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 세금계산서 총 갯수
	 * @exception
	 */
	int selectTxTaxInvoiceListTotCnt(CmmDefaultVO searchVO);

}
