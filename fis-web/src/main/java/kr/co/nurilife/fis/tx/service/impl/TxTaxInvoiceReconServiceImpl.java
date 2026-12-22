package kr.co.nurilife.fis.tx.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.fis.tx.service.TxTaxInvoiceReconService;
import kr.co.nurilife.fis.tx.service.TxTaxInvoiceReconVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : TxTaxInvoiceReconServiceImpl.java
 * @Description : 세금계산서 대사 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.06     이정민         최초생성
 * @ 2019.03.16     조은비         CSR-2019-0597 금감원 지적사항 반영
 *
 * @author 누리생명 회계·결산시스템 개발팀 (이정민)
 * @since 2012.04.06
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("txTaxInvoiceReconService")
public class TxTaxInvoiceReconServiceImpl extends EgovAbstractServiceImpl implements TxTaxInvoiceReconService {

	private static final Logger LOGGER = LoggerFactory.getLogger(TxTaxInvoiceReconServiceImpl.class);

	/** TxTaxInvoiceReconDAO */
	@Resource(name = "txTaxInvoiceReconDAO")
	private TxTaxInvoiceReconDAO txTaxInvoiceReconDAO;

	/**
	 * 세금계산서 대사을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 TxTaxInvoiceReconVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertTxTaxInvoiceRecon(TxTaxInvoiceReconVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		txTaxInvoiceReconDAO.insertTxTaxInvoiceRecon(vo);
		return vo.getReconDt();
	}

	/**
	 * 세금계산서 대사을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 TxTaxInvoiceReconVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateTxTaxInvoiceRecon(TxTaxInvoiceReconVO vo) throws Exception {
		txTaxInvoiceReconDAO.updateTxTaxInvoiceRecon(vo);
	}

	/**
	 * 세금계산서 대사을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 TxTaxInvoiceReconVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteTxTaxInvoiceRecon(TxTaxInvoiceReconVO vo) throws Exception {
		txTaxInvoiceReconDAO.deleteTxTaxInvoiceRecon(vo);
	}

	/**
	 * 세금계산서 대사을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 TxTaxInvoiceReconVO
	 * @return 조회한 세금계산서 대사
	 * @exception Exception
	 */
	@Override
	public TxTaxInvoiceReconVO selectTxTaxInvoiceRecon(TxTaxInvoiceReconVO vo) throws Exception {
		TxTaxInvoiceReconVO resultVO = txTaxInvoiceReconDAO.selectTxTaxInvoiceRecon(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 세금계산서 대사 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 세금계산서 대사 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectTxTaxInvoiceReconList(CmmDefaultVO searchVO) throws Exception {
		return txTaxInvoiceReconDAO.selectTxTaxInvoiceReconList(searchVO);
	}

	/**
	 * 세금계산서 대사 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 세금계산서 대사 총 갯수
	 * @exception
	 */
	@Override
	public int selectTxTaxInvoiceReconListTotCnt(CmmDefaultVO searchVO) {
		return txTaxInvoiceReconDAO.selectTxTaxInvoiceReconListTotCnt(searchVO);
	}

}
