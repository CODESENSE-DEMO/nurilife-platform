package kr.co.nurilife.fis.tx.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : TxTaxInvoiceNotiService.java
 * @Description : 세금계산서 통지 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.22     정수진         최초생성
 *
 * @author 누리생명 회계·결산시스템 개발팀 (정수진)
 * @since 2012.04.22
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface TxTaxInvoiceNotiService {

	/**
	 * 세금계산서 통지을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 TxTaxInvoiceNotiVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertTxTaxInvoiceNoti(TxTaxInvoiceNotiVO vo) throws Exception;

	/**
	 * 세금계산서 통지을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 TxTaxInvoiceNotiVO
	 * @return void형
	 * @exception Exception
	 */
	void updateTxTaxInvoiceNoti(TxTaxInvoiceNotiVO vo) throws Exception;

	/**
	 * 세금계산서 통지을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 TxTaxInvoiceNotiVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteTxTaxInvoiceNoti(TxTaxInvoiceNotiVO vo) throws Exception;

	/**
	 * 세금계산서 통지을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 TxTaxInvoiceNotiVO
	 * @return 조회한 세금계산서 통지
	 * @exception Exception
	 */
	TxTaxInvoiceNotiVO selectTxTaxInvoiceNoti(TxTaxInvoiceNotiVO vo) throws Exception;

	/**
	 * 세금계산서 통지 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 세금계산서 통지 목록
	 * @exception Exception
	 */
	List<?> selectTxTaxInvoiceNotiList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 세금계산서 통지 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 세금계산서 통지 총 갯수
	 * @exception
	 */
	int selectTxTaxInvoiceNotiListTotCnt(CmmDefaultVO searchVO);

}
