package kr.co.nurilife.fis.tx.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.fis.tx.service.TxTaxInvoiceErrService;
import kr.co.nurilife.fis.tx.service.TxTaxInvoiceErrVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : TxTaxInvoiceErrServiceImpl.java
 * @Description : 세금계산서 오류 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.18     정수진         최초생성
 *
 * @author 누리생명 회계·결산시스템 개발팀 (정수진)
 * @since 2012.04.18
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("txTaxInvoiceErrService")
public class TxTaxInvoiceErrServiceImpl extends EgovAbstractServiceImpl implements TxTaxInvoiceErrService {

	private static final Logger LOGGER = LoggerFactory.getLogger(TxTaxInvoiceErrServiceImpl.class);

	/** TxTaxInvoiceErrDAO */
	@Resource(name = "txTaxInvoiceErrDAO")
	private TxTaxInvoiceErrDAO txTaxInvoiceErrDAO;

	/**
	 * 세금계산서 오류을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 TxTaxInvoiceErrVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertTxTaxInvoiceErr(TxTaxInvoiceErrVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		txTaxInvoiceErrDAO.insertTxTaxInvoiceErr(vo);
		return vo.getInvoiceNo();
	}

	/**
	 * 세금계산서 오류을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 TxTaxInvoiceErrVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateTxTaxInvoiceErr(TxTaxInvoiceErrVO vo) throws Exception {
		txTaxInvoiceErrDAO.updateTxTaxInvoiceErr(vo);
	}

	/**
	 * 세금계산서 오류을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 TxTaxInvoiceErrVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteTxTaxInvoiceErr(TxTaxInvoiceErrVO vo) throws Exception {
		txTaxInvoiceErrDAO.deleteTxTaxInvoiceErr(vo);
	}

	/**
	 * 세금계산서 오류을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 TxTaxInvoiceErrVO
	 * @return 조회한 세금계산서 오류
	 * @exception Exception
	 */
	@Override
	public TxTaxInvoiceErrVO selectTxTaxInvoiceErr(TxTaxInvoiceErrVO vo) throws Exception {
		TxTaxInvoiceErrVO resultVO = txTaxInvoiceErrDAO.selectTxTaxInvoiceErr(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 세금계산서 오류 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 세금계산서 오류 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectTxTaxInvoiceErrList(CmmDefaultVO searchVO) throws Exception {
		return txTaxInvoiceErrDAO.selectTxTaxInvoiceErrList(searchVO);
	}

	/**
	 * 세금계산서 오류 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 세금계산서 오류 총 갯수
	 * @exception
	 */
	@Override
	public int selectTxTaxInvoiceErrListTotCnt(CmmDefaultVO searchVO) {
		return txTaxInvoiceErrDAO.selectTxTaxInvoiceErrListTotCnt(searchVO);
	}

}
