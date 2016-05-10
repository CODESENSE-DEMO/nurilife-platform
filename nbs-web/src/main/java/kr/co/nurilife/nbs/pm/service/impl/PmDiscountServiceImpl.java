package kr.co.nurilife.nbs.pm.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.nbs.pm.service.PmDiscountService;
import kr.co.nurilife.nbs.pm.service.PmDiscountVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : PmDiscountServiceImpl.java
 * @Description : 할인 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.06     임재현         최초생성
 *
 * @author 누리생명 신계약시스템 구축 TF (임재현)
 * @since 2016.05.06
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("pmDiscountService")
public class PmDiscountServiceImpl extends EgovAbstractServiceImpl implements PmDiscountService {

	private static final Logger LOGGER = LoggerFactory.getLogger(PmDiscountServiceImpl.class);

	/** PmDiscountMapper */
	@Resource(name = "pmDiscountMapper")
	private PmDiscountMapper pmDiscountMapper;

	/**
	 * 할인을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 PmDiscountVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registPmDiscount(PmDiscountVO vo) throws Exception {
		LOGGER.debug(vo.toString());

		pmDiscountMapper.registPmDiscount(vo);
		return vo.getProdCd();
	}

	/**
	 * 할인을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 PmDiscountVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyPmDiscount(PmDiscountVO vo) throws Exception {
		pmDiscountMapper.modifyPmDiscount(vo);
	}

	/**
	 * 할인을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 PmDiscountVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removePmDiscount(PmDiscountVO vo) throws Exception {
		pmDiscountMapper.removePmDiscount(vo);
	}

	/**
	 * 할인을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PmDiscountVO
	 * @return 조회한 할인
	 * @exception Exception
	 */
	@Override
	public PmDiscountVO retrievePmDiscount(PmDiscountVO vo) throws Exception {
		PmDiscountVO resultVO = pmDiscountMapper.retrievePmDiscount(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 할인 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 할인 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrievePmDiscountList(CmmDefaultVO searchVO) throws Exception {
		return pmDiscountMapper.retrievePmDiscountList(searchVO);
	}

	/**
	 * 할인 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 할인 총 갯수
	 * @exception
	 */
	@Override
	public int retrievePmDiscountListCnt(CmmDefaultVO searchVO) {
		return pmDiscountMapper.retrievePmDiscountListCnt(searchVO);
	}

}
