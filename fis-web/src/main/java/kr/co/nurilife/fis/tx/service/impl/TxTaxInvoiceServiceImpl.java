package kr.co.nurilife.fis.tx.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.fis.tx.service.TxTaxInvoiceService;
import kr.co.nurilife.fis.tx.service.TxTaxInvoiceVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import kr.co.nurilife.common.flow.BizRuleException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

import kr.co.nurilife.fis.tx.service.TxTaxInvoiceFlow;
import kr.co.nurilife.fis.tx.service.TxTaxInvoiceValidator;

/**
 * @Class Name : TxTaxInvoiceServiceImpl.java
 * @Description : 세금계산서 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.15     조은비         최초생성
 * @ 2021.10.09     윤태식         CSR-2021-0241 개인정보 마스킹 적용
 *
 * @author 누리생명 회계·결산시스템 개발팀 (조은비)
 * @since 2012.04.15
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("txTaxInvoiceService")
public class TxTaxInvoiceServiceImpl extends EgovAbstractServiceImpl implements TxTaxInvoiceService {

	private static final Logger LOGGER = LoggerFactory.getLogger(TxTaxInvoiceServiceImpl.class);

	/** TxTaxInvoiceDAO */
	@Resource(name = "txTaxInvoiceDAO")
	private TxTaxInvoiceDAO txTaxInvoiceDAO;

	@Resource(name = "txTaxInvoiceProcMapper")
	private TxTaxInvoiceProcMapper txTaxInvoiceProcMapper;

	/**
	 * 세금계산서을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 TxTaxInvoiceVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertTxTaxInvoice(TxTaxInvoiceVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());
		// 상태는 화면에서 받지 않고 항상 최초 상태로 시작한다
		vo.setStatCd(TxTaxInvoiceFlow.INIT);
		vo.setProcUserId(vo.getRegId());
		TxTaxInvoiceValidator.check(vo);
		txTaxInvoiceDAO.insertTxTaxInvoice(vo);
		return vo.getInvoiceNo();
	}

	/**
	 * 세금계산서을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 TxTaxInvoiceVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateTxTaxInvoice(TxTaxInvoiceVO vo) throws Exception {
		TxTaxInvoiceVO saved = lock(vo);
		if (!TxTaxInvoiceFlow.isEditable(saved.getStatCd())) {
			throw new BizRuleException(TxTaxInvoiceFlow.RULE.stateName(saved.getStatCd()) + " 상태에서는 수정할 수 없습니다.");
		}
		TxTaxInvoiceValidator.check(vo);
		txTaxInvoiceDAO.updateTxTaxInvoice(vo);
	}

	/**
	 * 세금계산서을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 TxTaxInvoiceVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteTxTaxInvoice(TxTaxInvoiceVO vo) throws Exception {
		TxTaxInvoiceVO saved = lock(vo);
		if (!TxTaxInvoiceFlow.INIT.equals(saved.getStatCd())) {
			throw new BizRuleException("처리가 시작된 건은 삭제할 수 없습니다. 상태: " + TxTaxInvoiceFlow.RULE.stateName(saved.getStatCd()));
		}
		txTaxInvoiceDAO.deleteTxTaxInvoice(vo);
	}

	/**
	 * 세금계산서을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 TxTaxInvoiceVO
	 * @return 조회한 세금계산서
	 * @exception Exception
	 */
	@Override
	public TxTaxInvoiceVO selectTxTaxInvoice(TxTaxInvoiceVO vo) throws Exception {
		TxTaxInvoiceVO resultVO = txTaxInvoiceDAO.selectTxTaxInvoice(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 세금계산서 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 세금계산서 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectTxTaxInvoiceList(CmmDefaultVO searchVO) throws Exception {
		return txTaxInvoiceDAO.selectTxTaxInvoiceList(searchVO);
	}

	/**
	 * 세금계산서 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 세금계산서 총 갯수
	 * @exception
	 */
	@Override
	public int selectTxTaxInvoiceListTotCnt(CmmDefaultVO searchVO) {
		return txTaxInvoiceDAO.selectTxTaxInvoiceListTotCnt(searchVO);
	}

	/** 수정/삭제하는 동안 다른 사용자가 상태를 바꾸지 못하게 행을 잠근다. */
	private TxTaxInvoiceVO lock(TxTaxInvoiceVO vo) throws Exception {
		TxTaxInvoiceVO saved = txTaxInvoiceProcMapper.selectForUpdate(vo.getInvoiceNo());
		if (saved == null) {
			throw processException("info.nodata.msg");
		}
		return saved;
	}

}
