package kr.co.nurilife.fis.tx.service.impl;

import java.util.List;

import kr.co.nurilife.fis.tx.service.TxTaxInvoiceErrVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : TxTaxInvoiceErrDAO.java
 * @Description : 세금계산서 오류에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.02     김성훈         최초생성
 *
 * @author 누리생명 회계·결산시스템 개발팀 (김성훈)
 * @since 2012.04.02
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("txTaxInvoiceErrDAO")
public class TxTaxInvoiceErrDAO extends EgovAbstractMapper {

	/**
	 * 세금계산서 오류을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 TxTaxInvoiceErrVO
	 * @exception Exception
	 */
	public void insertTxTaxInvoiceErr(TxTaxInvoiceErrVO vo) throws Exception {
		insert("txTaxInvoiceErrDAO.insertTxTaxInvoiceErr", vo);
	}

	/**
	 * 세금계산서 오류을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 TxTaxInvoiceErrVO
	 * @exception Exception
	 */
	public void updateTxTaxInvoiceErr(TxTaxInvoiceErrVO vo) throws Exception {
		update("txTaxInvoiceErrDAO.updateTxTaxInvoiceErr", vo);
	}

	/**
	 * 세금계산서 오류을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 TxTaxInvoiceErrVO
	 * @exception Exception
	 */
	public void deleteTxTaxInvoiceErr(TxTaxInvoiceErrVO vo) throws Exception {
		delete("txTaxInvoiceErrDAO.deleteTxTaxInvoiceErr", vo);
	}

	/**
	 * 세금계산서 오류을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 TxTaxInvoiceErrVO
	 * @return 조회한 세금계산서 오류
	 * @exception Exception
	 */
	public TxTaxInvoiceErrVO selectTxTaxInvoiceErr(TxTaxInvoiceErrVO vo) throws Exception {
		return (TxTaxInvoiceErrVO) selectOne("txTaxInvoiceErrDAO.selectTxTaxInvoiceErr", vo);
	}

	/**
	 * 세금계산서 오류 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 세금계산서 오류 목록
	 * @exception Exception
	 */
	public List<?> selectTxTaxInvoiceErrList(CmmDefaultVO searchVO) throws Exception {
		return selectList("txTaxInvoiceErrDAO.selectTxTaxInvoiceErrList", searchVO);
	}

	/**
	 * 세금계산서 오류 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 세금계산서 오류 총 갯수
	 * @exception
	 */
	public int selectTxTaxInvoiceErrListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("txTaxInvoiceErrDAO.selectTxTaxInvoiceErrListTotCnt", searchVO);
	}

}
