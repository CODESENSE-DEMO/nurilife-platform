package kr.co.nurilife.fis.tx.service.impl;

import java.util.List;

import kr.co.nurilife.fis.tx.service.TxTaxInvoiceReconVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : TxTaxInvoiceReconDAO.java
 * @Description : 세금계산서 대사에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.03     황보람         최초생성
 * @ 2016.11.09     황보람         CSR-2016-0840 불필요 로그 정리
 * @ 2016.12.09     한승우         CSR-2016-0404 불필요 로그 정리
 * @ 2017.08.10     박지영         CSR-2017-0239 조회조건 추가
 *
 * @author 누리생명 회계·결산시스템 개발팀 (황보람)
 * @since 2012.04.03
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("txTaxInvoiceReconDAO")
public class TxTaxInvoiceReconDAO extends EgovAbstractMapper {

	/**
	 * 세금계산서 대사을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 TxTaxInvoiceReconVO
	 * @exception Exception
	 */
	public void insertTxTaxInvoiceRecon(TxTaxInvoiceReconVO vo) throws Exception {
		insert("txTaxInvoiceReconDAO.insertTxTaxInvoiceRecon", vo);
	}

	/**
	 * 세금계산서 대사을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 TxTaxInvoiceReconVO
	 * @exception Exception
	 */
	public void updateTxTaxInvoiceRecon(TxTaxInvoiceReconVO vo) throws Exception {
		update("txTaxInvoiceReconDAO.updateTxTaxInvoiceRecon", vo);
	}

	/**
	 * 세금계산서 대사을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 TxTaxInvoiceReconVO
	 * @exception Exception
	 */
	public void deleteTxTaxInvoiceRecon(TxTaxInvoiceReconVO vo) throws Exception {
		delete("txTaxInvoiceReconDAO.deleteTxTaxInvoiceRecon", vo);
	}

	/**
	 * 세금계산서 대사을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 TxTaxInvoiceReconVO
	 * @return 조회한 세금계산서 대사
	 * @exception Exception
	 */
	public TxTaxInvoiceReconVO selectTxTaxInvoiceRecon(TxTaxInvoiceReconVO vo) throws Exception {
		return (TxTaxInvoiceReconVO) selectOne("txTaxInvoiceReconDAO.selectTxTaxInvoiceRecon", vo);
	}

	/**
	 * 세금계산서 대사 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 세금계산서 대사 목록
	 * @exception Exception
	 */
	public List<?> selectTxTaxInvoiceReconList(CmmDefaultVO searchVO) throws Exception {
		return selectList("txTaxInvoiceReconDAO.selectTxTaxInvoiceReconList", searchVO);
	}

	/**
	 * 세금계산서 대사 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 세금계산서 대사 총 갯수
	 * @exception
	 */
	public int selectTxTaxInvoiceReconListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("txTaxInvoiceReconDAO.selectTxTaxInvoiceReconListTotCnt", searchVO);
	}

}
