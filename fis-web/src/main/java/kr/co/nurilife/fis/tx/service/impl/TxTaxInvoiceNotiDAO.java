package kr.co.nurilife.fis.tx.service.impl;

import java.util.List;

import kr.co.nurilife.fis.tx.service.TxTaxInvoiceNotiVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : TxTaxInvoiceNotiDAO.java
 * @Description : 세금계산서 통지에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.23     김성훈         최초생성
 * @ 2018.08.02     장혜린         CSR-2018-0044 신규 상품 대응
 * @ 2018.11.04     한승우         CSR-2018-0665 금감원 지적사항 반영
 * @ 2022.02.12     신미경         CSR-2022-0136 불필요 로그 정리
 *
 * @author 누리생명 회계·결산시스템 개발팀 (김성훈)
 * @since 2012.04.23
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("txTaxInvoiceNotiDAO")
public class TxTaxInvoiceNotiDAO extends EgovAbstractMapper {

	/**
	 * 세금계산서 통지을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 TxTaxInvoiceNotiVO
	 * @exception Exception
	 */
	public void insertTxTaxInvoiceNoti(TxTaxInvoiceNotiVO vo) throws Exception {
		insert("txTaxInvoiceNotiDAO.insertTxTaxInvoiceNoti", vo);
	}

	/**
	 * 세금계산서 통지을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 TxTaxInvoiceNotiVO
	 * @exception Exception
	 */
	public void updateTxTaxInvoiceNoti(TxTaxInvoiceNotiVO vo) throws Exception {
		update("txTaxInvoiceNotiDAO.updateTxTaxInvoiceNoti", vo);
	}

	/**
	 * 세금계산서 통지을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 TxTaxInvoiceNotiVO
	 * @exception Exception
	 */
	public void deleteTxTaxInvoiceNoti(TxTaxInvoiceNotiVO vo) throws Exception {
		delete("txTaxInvoiceNotiDAO.deleteTxTaxInvoiceNoti", vo);
	}

	/**
	 * 세금계산서 통지을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 TxTaxInvoiceNotiVO
	 * @return 조회한 세금계산서 통지
	 * @exception Exception
	 */
	public TxTaxInvoiceNotiVO selectTxTaxInvoiceNoti(TxTaxInvoiceNotiVO vo) throws Exception {
		return (TxTaxInvoiceNotiVO) selectOne("txTaxInvoiceNotiDAO.selectTxTaxInvoiceNoti", vo);
	}

	/**
	 * 세금계산서 통지 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 세금계산서 통지 목록
	 * @exception Exception
	 */
	public List<?> selectTxTaxInvoiceNotiList(CmmDefaultVO searchVO) throws Exception {
		return selectList("txTaxInvoiceNotiDAO.selectTxTaxInvoiceNotiList", searchVO);
	}

	/**
	 * 세금계산서 통지 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 세금계산서 통지 총 갯수
	 * @exception
	 */
	public int selectTxTaxInvoiceNotiListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("txTaxInvoiceNotiDAO.selectTxTaxInvoiceNotiListTotCnt", searchVO);
	}

}
