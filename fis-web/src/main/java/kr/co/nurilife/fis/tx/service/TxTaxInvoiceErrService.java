package kr.co.nurilife.fis.tx.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : TxTaxInvoiceErrService.java
 * @Description : 세금계산서 오류 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.09     윤태식         최초생성
 * @ 2017.09.10     권혁진         CSR-2017-0265 운영 오류 수정
 * @ 2023.01.18     장혜린         CSR-2023-0529 컬럼 추가에 따른 수정
 *
 * @author 누리생명 회계·결산시스템 개발팀 (윤태식)
 * @since 2012.04.09
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface TxTaxInvoiceErrService {

	/**
	 * 세금계산서 오류을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 TxTaxInvoiceErrVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertTxTaxInvoiceErr(TxTaxInvoiceErrVO vo) throws Exception;

	/**
	 * 세금계산서 오류을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 TxTaxInvoiceErrVO
	 * @return void형
	 * @exception Exception
	 */
	void updateTxTaxInvoiceErr(TxTaxInvoiceErrVO vo) throws Exception;

	/**
	 * 세금계산서 오류을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 TxTaxInvoiceErrVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteTxTaxInvoiceErr(TxTaxInvoiceErrVO vo) throws Exception;

	/**
	 * 세금계산서 오류을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 TxTaxInvoiceErrVO
	 * @return 조회한 세금계산서 오류
	 * @exception Exception
	 */
	TxTaxInvoiceErrVO selectTxTaxInvoiceErr(TxTaxInvoiceErrVO vo) throws Exception;

	/**
	 * 세금계산서 오류 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 세금계산서 오류 목록
	 * @exception Exception
	 */
	List<?> selectTxTaxInvoiceErrList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 세금계산서 오류 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 세금계산서 오류 총 갯수
	 * @exception
	 */
	int selectTxTaxInvoiceErrListTotCnt(CmmDefaultVO searchVO);

}
