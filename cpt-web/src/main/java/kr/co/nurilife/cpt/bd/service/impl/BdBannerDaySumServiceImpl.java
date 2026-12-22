package kr.co.nurilife.cpt.bd.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.bd.service.BdBannerDaySumService;
import kr.co.nurilife.cpt.bd.service.BdBannerDaySumVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : BdBannerDaySumServiceImpl.java
 * @Description : 배너 일집계 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.09     이정민         최초생성
 * @ 2022.02.25     장혜린         CSR-2022-0416 화면 항목 변경
 * @ 2024.02.07     황보람         CSR-2024-0277 신규 상품 대응
 *
 * @author 누리생명 고객포털 개발팀 (이정민)
 * @since 2018.03.09
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("bdBannerDaySumService")
public class BdBannerDaySumServiceImpl extends EgovAbstractServiceImpl implements BdBannerDaySumService {

	private static final Logger LOGGER = LoggerFactory.getLogger(BdBannerDaySumServiceImpl.class);

	/** BdBannerDaySumMapper */
	@Resource(name = "bdBannerDaySumMapper")
	private BdBannerDaySumMapper bdBannerDaySumMapper;

	/**
	 * 배너 일집계을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 BdBannerDaySumVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registBdBannerDaySum(BdBannerDaySumVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		bdBannerDaySumMapper.registBdBannerDaySum(vo);
		return vo.getSumDt();
	}

	/**
	 * 배너 일집계을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 BdBannerDaySumVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyBdBannerDaySum(BdBannerDaySumVO vo) throws Exception {
		bdBannerDaySumMapper.modifyBdBannerDaySum(vo);
	}

	/**
	 * 배너 일집계을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 BdBannerDaySumVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeBdBannerDaySum(BdBannerDaySumVO vo) throws Exception {
		bdBannerDaySumMapper.removeBdBannerDaySum(vo);
	}

	/**
	 * 배너 일집계을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 BdBannerDaySumVO
	 * @return 조회한 배너 일집계
	 * @exception Exception
	 */
	@Override
	public BdBannerDaySumVO retrieveBdBannerDaySum(BdBannerDaySumVO vo) throws Exception {
		BdBannerDaySumVO resultVO = bdBannerDaySumMapper.retrieveBdBannerDaySum(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 배너 일집계 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 배너 일집계 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveBdBannerDaySumList(CmmDefaultVO searchVO) throws Exception {
		return bdBannerDaySumMapper.retrieveBdBannerDaySumList(searchVO);
	}

	/**
	 * 배너 일집계 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 배너 일집계 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveBdBannerDaySumListCnt(CmmDefaultVO searchVO) {
		return bdBannerDaySumMapper.retrieveBdBannerDaySumListCnt(searchVO);
	}

}
