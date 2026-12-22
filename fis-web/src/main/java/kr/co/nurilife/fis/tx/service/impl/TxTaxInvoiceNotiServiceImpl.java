package kr.co.nurilife.fis.tx.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.fis.tx.service.TxTaxInvoiceNotiService;
import kr.co.nurilife.fis.tx.service.TxTaxInvoiceNotiVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : TxTaxInvoiceNotiServiceImpl.java
 * @Description : 세금계산서 통지 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.16     윤태식         최초생성
 *
 * @author 누리생명 회계·결산시스템 개발팀 (윤태식)
 * @since 2012.04.16
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("txTaxInvoiceNotiService")
public class TxTaxInvoiceNotiServiceImpl extends EgovAbstractServiceImpl implements TxTaxInvoiceNotiService {

	private static final Logger LOGGER = LoggerFactory.getLogger(TxTaxInvoiceNotiServiceImpl.class);

	/** TxTaxInvoiceNotiDAO */
	@Resource(name = "txTaxInvoiceNotiDAO")
	private TxTaxInvoiceNotiDAO txTaxInvoiceNotiDAO;

	/**
	 * 세금계산서 통지을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 TxTaxInvoiceNotiVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertTxTaxInvoiceNoti(TxTaxInvoiceNotiVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		txTaxInvoiceNotiDAO.insertTxTaxInvoiceNoti(vo);
		return vo.getInvoiceNo();
	}

	/**
	 * 세금계산서 통지을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 TxTaxInvoiceNotiVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateTxTaxInvoiceNoti(TxTaxInvoiceNotiVO vo) throws Exception {
		txTaxInvoiceNotiDAO.updateTxTaxInvoiceNoti(vo);
	}

	/**
	 * 세금계산서 통지을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 TxTaxInvoiceNotiVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteTxTaxInvoiceNoti(TxTaxInvoiceNotiVO vo) throws Exception {
		txTaxInvoiceNotiDAO.deleteTxTaxInvoiceNoti(vo);
	}

	/**
	 * 세금계산서 통지을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 TxTaxInvoiceNotiVO
	 * @return 조회한 세금계산서 통지
	 * @exception Exception
	 */
	@Override
	public TxTaxInvoiceNotiVO selectTxTaxInvoiceNoti(TxTaxInvoiceNotiVO vo) throws Exception {
		TxTaxInvoiceNotiVO resultVO = txTaxInvoiceNotiDAO.selectTxTaxInvoiceNoti(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 세금계산서 통지 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 세금계산서 통지 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectTxTaxInvoiceNotiList(CmmDefaultVO searchVO) throws Exception {
		return txTaxInvoiceNotiDAO.selectTxTaxInvoiceNotiList(searchVO);
	}

	/**
	 * 세금계산서 통지 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 세금계산서 통지 총 갯수
	 * @exception
	 */
	@Override
	public int selectTxTaxInvoiceNotiListTotCnt(CmmDefaultVO searchVO) {
		return txTaxInvoiceNotiDAO.selectTxTaxInvoiceNotiListTotCnt(searchVO);
	}

}
