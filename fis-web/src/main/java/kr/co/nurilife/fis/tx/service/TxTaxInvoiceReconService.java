package kr.co.nurilife.fis.tx.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : TxTaxInvoiceReconService.java
 * @Description : 세금계산서 대사 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.09     오지은         최초생성
 * @ 2013.04.11     권혁진         CSR-2013-0768 페이징 오류 수정
 * @ 2015.07.22     임재현         CSR-2015-0250 신규 상품 대응
 * @ 2017.12.20     임재현         CSR-2017-0807 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 회계·결산시스템 개발팀 (오지은)
 * @since 2012.04.09
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface TxTaxInvoiceReconService {

	/**
	 * 세금계산서 대사을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 TxTaxInvoiceReconVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertTxTaxInvoiceRecon(TxTaxInvoiceReconVO vo) throws Exception;

	/**
	 * 세금계산서 대사을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 TxTaxInvoiceReconVO
	 * @return void형
	 * @exception Exception
	 */
	void updateTxTaxInvoiceRecon(TxTaxInvoiceReconVO vo) throws Exception;

	/**
	 * 세금계산서 대사을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 TxTaxInvoiceReconVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteTxTaxInvoiceRecon(TxTaxInvoiceReconVO vo) throws Exception;

	/**
	 * 세금계산서 대사을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 TxTaxInvoiceReconVO
	 * @return 조회한 세금계산서 대사
	 * @exception Exception
	 */
	TxTaxInvoiceReconVO selectTxTaxInvoiceRecon(TxTaxInvoiceReconVO vo) throws Exception;

	/**
	 * 세금계산서 대사 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 세금계산서 대사 목록
	 * @exception Exception
	 */
	List<?> selectTxTaxInvoiceReconList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 세금계산서 대사 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 세금계산서 대사 총 갯수
	 * @exception
	 */
	int selectTxTaxInvoiceReconListTotCnt(CmmDefaultVO searchVO);

}
