package kr.co.nurilife.fis.tx.service.impl;

import java.util.List;

import kr.co.nurilife.fis.tx.service.TxTaxInvoiceHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : TxTaxInvoiceHistDAO.java
 * @Description : 세금계산서 변경이력에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.09     박지영         최초생성
 * @ 2019.01.12     조은비         CSR-2019-0737 컬럼 추가에 따른 수정
 * @ 2023.10.14     강민호         CSR-2023-0870 개인정보 마스킹 적용
 * @ 2024.05.13     임재현         CSR-2024-0352 운영 오류 수정
 *
 * @author 누리생명 회계·결산시스템 개발팀 (박지영)
 * @since 2012.04.09
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("txTaxInvoiceHistDAO")
public class TxTaxInvoiceHistDAO extends EgovAbstractMapper {

	/**
	 * 세금계산서 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 TxTaxInvoiceHistVO
	 * @exception Exception
	 */
	public void insertTxTaxInvoiceHist(TxTaxInvoiceHistVO vo) throws Exception {
		insert("txTaxInvoiceHistDAO.insertTxTaxInvoiceHist", vo);
	}

	/**
	 * 세금계산서 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 TxTaxInvoiceHistVO
	 * @exception Exception
	 */
	public void updateTxTaxInvoiceHist(TxTaxInvoiceHistVO vo) throws Exception {
		update("txTaxInvoiceHistDAO.updateTxTaxInvoiceHist", vo);
	}

	/**
	 * 세금계산서 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 TxTaxInvoiceHistVO
	 * @exception Exception
	 */
	public void deleteTxTaxInvoiceHist(TxTaxInvoiceHistVO vo) throws Exception {
		delete("txTaxInvoiceHistDAO.deleteTxTaxInvoiceHist", vo);
	}

	/**
	 * 세금계산서 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 TxTaxInvoiceHistVO
	 * @return 조회한 세금계산서 변경이력
	 * @exception Exception
	 */
	public TxTaxInvoiceHistVO selectTxTaxInvoiceHist(TxTaxInvoiceHistVO vo) throws Exception {
		return (TxTaxInvoiceHistVO) selectOne("txTaxInvoiceHistDAO.selectTxTaxInvoiceHist", vo);
	}

	/**
	 * 세금계산서 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 세금계산서 변경이력 목록
	 * @exception Exception
	 */
	public List<?> selectTxTaxInvoiceHistList(CmmDefaultVO searchVO) throws Exception {
		return selectList("txTaxInvoiceHistDAO.selectTxTaxInvoiceHistList", searchVO);
	}

	/**
	 * 세금계산서 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 세금계산서 변경이력 총 갯수
	 * @exception
	 */
	public int selectTxTaxInvoiceHistListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("txTaxInvoiceHistDAO.selectTxTaxInvoiceHistListTotCnt", searchVO);
	}

}
