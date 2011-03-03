package kr.co.nurilife.nbs.pd.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.nbs.pd.service.PdSaleChannelService;
import kr.co.nurilife.nbs.pd.service.PdSaleChannelVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : PdSaleChannelServiceImpl.java
 * @Description : 판매채널 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.09     황보람         최초생성
 * @ 2017.01.06     신미경         CSR-2017-0835 상품 개정 반영
 *
 * @author 누리생명 신계약시스템 구축 TF (황보람)
 * @since 2011.03.09
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("pdSaleChannelService")
public class PdSaleChannelServiceImpl extends EgovAbstractServiceImpl implements PdSaleChannelService {

	private static final Logger LOGGER = LoggerFactory.getLogger(PdSaleChannelServiceImpl.class);

	/** PdSaleChannelDAO */
	@Resource(name = "pdSaleChannelDAO")
	private PdSaleChannelDAO pdSaleChannelDAO;

	/**
	 * 판매채널을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 PdSaleChannelVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertPdSaleChannel(PdSaleChannelVO vo) throws Exception {
		LOGGER.debug(vo.toString());

		pdSaleChannelDAO.insertPdSaleChannel(vo);
		return vo.getProdCd();
	}

	/**
	 * 판매채널을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 PdSaleChannelVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updatePdSaleChannel(PdSaleChannelVO vo) throws Exception {
		pdSaleChannelDAO.updatePdSaleChannel(vo);
	}

	/**
	 * 판매채널을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 PdSaleChannelVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deletePdSaleChannel(PdSaleChannelVO vo) throws Exception {
		pdSaleChannelDAO.deletePdSaleChannel(vo);
	}

	/**
	 * 판매채널을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PdSaleChannelVO
	 * @return 조회한 판매채널
	 * @exception Exception
	 */
	@Override
	public PdSaleChannelVO selectPdSaleChannel(PdSaleChannelVO vo) throws Exception {
		PdSaleChannelVO resultVO = pdSaleChannelDAO.selectPdSaleChannel(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 판매채널 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 판매채널 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectPdSaleChannelList(CmmDefaultVO searchVO) throws Exception {
		return pdSaleChannelDAO.selectPdSaleChannelList(searchVO);
	}

	/**
	 * 판매채널 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 판매채널 총 갯수
	 * @exception
	 */
	@Override
	public int selectPdSaleChannelListTotCnt(CmmDefaultVO searchVO) {
		return pdSaleChannelDAO.selectPdSaleChannelListTotCnt(searchVO);
	}

}
