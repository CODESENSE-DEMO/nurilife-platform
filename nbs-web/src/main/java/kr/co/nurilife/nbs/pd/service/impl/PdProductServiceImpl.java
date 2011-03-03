package kr.co.nurilife.nbs.pd.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.nbs.pd.service.PdProductService;
import kr.co.nurilife.nbs.pd.service.PdProductVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : PdProductServiceImpl.java
 * @Description : 상품 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.08     이정민         최초생성
 * @ 2012.04.06     신미경         CSR-2012-0190 개인정보 마스킹 적용
 *
 * @author 누리생명 신계약시스템 구축 TF (이정민)
 * @since 2011.03.08
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("pdProductService")
public class PdProductServiceImpl extends EgovAbstractServiceImpl implements PdProductService {

	private static final Logger LOGGER = LoggerFactory.getLogger(PdProductServiceImpl.class);

	/** PdProductDAO */
	@Resource(name = "pdProductDAO")
	private PdProductDAO pdProductDAO;

	/**
	 * 상품을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 PdProductVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertPdProduct(PdProductVO vo) throws Exception {
		LOGGER.debug(vo.toString());

		pdProductDAO.insertPdProduct(vo);
		return vo.getProdCd();
	}

	/**
	 * 상품을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 PdProductVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updatePdProduct(PdProductVO vo) throws Exception {
		pdProductDAO.updatePdProduct(vo);
	}

	/**
	 * 상품을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 PdProductVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deletePdProduct(PdProductVO vo) throws Exception {
		pdProductDAO.deletePdProduct(vo);
	}

	/**
	 * 상품을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PdProductVO
	 * @return 조회한 상품
	 * @exception Exception
	 */
	@Override
	public PdProductVO selectPdProduct(PdProductVO vo) throws Exception {
		PdProductVO resultVO = pdProductDAO.selectPdProduct(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 상품 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 상품 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectPdProductList(CmmDefaultVO searchVO) throws Exception {
		return pdProductDAO.selectPdProductList(searchVO);
	}

	/**
	 * 상품 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 상품 총 갯수
	 * @exception
	 */
	@Override
	public int selectPdProductListTotCnt(CmmDefaultVO searchVO) {
		return pdProductDAO.selectPdProductListTotCnt(searchVO);
	}

}
