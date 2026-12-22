package kr.co.nurilife.fis.tx.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.fis.tx.service.TxTaxInvoiceHistService;
import kr.co.nurilife.fis.tx.service.TxTaxInvoiceHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : TxTaxInvoiceHistServiceImpl.java
 * @Description : 세금계산서 변경이력 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.09     윤태식         최초생성
 * @ 2014.02.05     정수진         CSR-2014-0550 페이징 오류 수정
 * @ 2016.04.12     한승우         CSR-2016-0149 정렬순서 변경
 *
 * @author 누리생명 회계·결산시스템 개발팀 (윤태식)
 * @since 2012.04.09
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("txTaxInvoiceHistService")
public class TxTaxInvoiceHistServiceImpl extends EgovAbstractServiceImpl implements TxTaxInvoiceHistService {

	private static final Logger LOGGER = LoggerFactory.getLogger(TxTaxInvoiceHistServiceImpl.class);

	/** TxTaxInvoiceHistDAO */
	@Resource(name = "txTaxInvoiceHistDAO")
	private TxTaxInvoiceHistDAO txTaxInvoiceHistDAO;

	/**
	 * 세금계산서 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 TxTaxInvoiceHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertTxTaxInvoiceHist(TxTaxInvoiceHistVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		txTaxInvoiceHistDAO.insertTxTaxInvoiceHist(vo);
		return vo.getInvoiceNo();
	}

	/**
	 * 세금계산서 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 TxTaxInvoiceHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateTxTaxInvoiceHist(TxTaxInvoiceHistVO vo) throws Exception {
		txTaxInvoiceHistDAO.updateTxTaxInvoiceHist(vo);
	}

	/**
	 * 세금계산서 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 TxTaxInvoiceHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteTxTaxInvoiceHist(TxTaxInvoiceHistVO vo) throws Exception {
		txTaxInvoiceHistDAO.deleteTxTaxInvoiceHist(vo);
	}

	/**
	 * 세금계산서 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 TxTaxInvoiceHistVO
	 * @return 조회한 세금계산서 변경이력
	 * @exception Exception
	 */
	@Override
	public TxTaxInvoiceHistVO selectTxTaxInvoiceHist(TxTaxInvoiceHistVO vo) throws Exception {
		TxTaxInvoiceHistVO resultVO = txTaxInvoiceHistDAO.selectTxTaxInvoiceHist(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 세금계산서 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 세금계산서 변경이력 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectTxTaxInvoiceHistList(CmmDefaultVO searchVO) throws Exception {
		return txTaxInvoiceHistDAO.selectTxTaxInvoiceHistList(searchVO);
	}

	/**
	 * 세금계산서 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 세금계산서 변경이력 총 갯수
	 * @exception
	 */
	@Override
	public int selectTxTaxInvoiceHistListTotCnt(CmmDefaultVO searchVO) {
		return txTaxInvoiceHistDAO.selectTxTaxInvoiceHistListTotCnt(searchVO);
	}

}
