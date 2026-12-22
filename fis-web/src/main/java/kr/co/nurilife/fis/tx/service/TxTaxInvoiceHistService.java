package kr.co.nurilife.fis.tx.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : TxTaxInvoiceHistService.java
 * @Description : 세금계산서 변경이력 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.22     신미경         최초생성
 * @ 2013.05.24     신미경         CSR-2013-0567 조회조건 추가
 * @ 2023.10.06     한승우         CSR-2023-0131 차세대 전환 대응
 *
 * @author 누리생명 회계·결산시스템 개발팀 (신미경)
 * @since 2012.04.22
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface TxTaxInvoiceHistService {

	/**
	 * 세금계산서 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 TxTaxInvoiceHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertTxTaxInvoiceHist(TxTaxInvoiceHistVO vo) throws Exception;

	/**
	 * 세금계산서 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 TxTaxInvoiceHistVO
	 * @return void형
	 * @exception Exception
	 */
	void updateTxTaxInvoiceHist(TxTaxInvoiceHistVO vo) throws Exception;

	/**
	 * 세금계산서 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 TxTaxInvoiceHistVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteTxTaxInvoiceHist(TxTaxInvoiceHistVO vo) throws Exception;

	/**
	 * 세금계산서 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 TxTaxInvoiceHistVO
	 * @return 조회한 세금계산서 변경이력
	 * @exception Exception
	 */
	TxTaxInvoiceHistVO selectTxTaxInvoiceHist(TxTaxInvoiceHistVO vo) throws Exception;

	/**
	 * 세금계산서 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 세금계산서 변경이력 목록
	 * @exception Exception
	 */
	List<?> selectTxTaxInvoiceHistList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 세금계산서 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 세금계산서 변경이력 총 갯수
	 * @exception
	 */
	int selectTxTaxInvoiceHistListTotCnt(CmmDefaultVO searchVO);

}
