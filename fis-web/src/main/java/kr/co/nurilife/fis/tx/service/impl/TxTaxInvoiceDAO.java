package kr.co.nurilife.fis.tx.service.impl;

import java.util.List;

import kr.co.nurilife.fis.tx.service.TxTaxInvoiceVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : TxTaxInvoiceDAO.java
 * @Description : 세금계산서에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.04     장혜린         최초생성
 * @ 2015.01.15     윤태식         CSR-2015-0098 컬럼 추가에 따른 수정
 * @ 2018.10.23     권혁진         CSR-2018-0677 성능 개선(인덱스 힌트 추가)
 * @ 2020.04.22     강민호         CSR-2020-0665 컬럼 추가에 따른 수정
 * @ 2024.11.23     장혜린         CSR-2024-0869 검색조건 기본값 변경
 *
 * @author 누리생명 회계·결산시스템 개발팀 (장혜린)
 * @since 2012.04.04
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("txTaxInvoiceDAO")
public class TxTaxInvoiceDAO extends EgovAbstractMapper {

	/**
	 * 세금계산서을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 TxTaxInvoiceVO
	 * @exception Exception
	 */
	public void insertTxTaxInvoice(TxTaxInvoiceVO vo) throws Exception {
		insert("txTaxInvoiceDAO.insertTxTaxInvoice", vo);
	}

	/**
	 * 세금계산서을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 TxTaxInvoiceVO
	 * @exception Exception
	 */
	public void updateTxTaxInvoice(TxTaxInvoiceVO vo) throws Exception {
		update("txTaxInvoiceDAO.updateTxTaxInvoice", vo);
	}

	/**
	 * 세금계산서을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 TxTaxInvoiceVO
	 * @exception Exception
	 */
	public void deleteTxTaxInvoice(TxTaxInvoiceVO vo) throws Exception {
		delete("txTaxInvoiceDAO.deleteTxTaxInvoice", vo);
	}

	/**
	 * 세금계산서을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 TxTaxInvoiceVO
	 * @return 조회한 세금계산서
	 * @exception Exception
	 */
	public TxTaxInvoiceVO selectTxTaxInvoice(TxTaxInvoiceVO vo) throws Exception {
		return (TxTaxInvoiceVO) selectOne("txTaxInvoiceDAO.selectTxTaxInvoice", vo);
	}

	/**
	 * 세금계산서 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 세금계산서 목록
	 * @exception Exception
	 */
	public List<?> selectTxTaxInvoiceList(CmmDefaultVO searchVO) throws Exception {
		return selectList("txTaxInvoiceDAO.selectTxTaxInvoiceList", searchVO);
	}

	/**
	 * 세금계산서 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 세금계산서 총 갯수
	 * @exception
	 */
	public int selectTxTaxInvoiceListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("txTaxInvoiceDAO.selectTxTaxInvoiceListTotCnt", searchVO);
	}

}
