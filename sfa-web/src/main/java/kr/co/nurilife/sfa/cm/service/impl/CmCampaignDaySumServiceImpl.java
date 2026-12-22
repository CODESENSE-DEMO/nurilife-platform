package kr.co.nurilife.sfa.cm.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.cm.service.CmCampaignDaySumService;
import kr.co.nurilife.sfa.cm.service.CmCampaignDaySumVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : CmCampaignDaySumServiceImpl.java
 * @Description : 캠페인 일집계 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.18     권혁진         최초생성
 *
 * @author 누리생명 영업지원시스템 개발팀 (권혁진)
 * @since 2015.07.18
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("cmCampaignDaySumService")
public class CmCampaignDaySumServiceImpl extends EgovAbstractServiceImpl implements CmCampaignDaySumService {

	private static final Logger LOGGER = LoggerFactory.getLogger(CmCampaignDaySumServiceImpl.class);

	/** CmCampaignDaySumMapper */
	@Resource(name = "cmCampaignDaySumMapper")
	private CmCampaignDaySumMapper cmCampaignDaySumMapper;

	/**
	 * 캠페인 일집계을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CmCampaignDaySumVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registCmCampaignDaySum(CmCampaignDaySumVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		cmCampaignDaySumMapper.registCmCampaignDaySum(vo);
		return vo.getSumDt();
	}

	/**
	 * 캠페인 일집계을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CmCampaignDaySumVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyCmCampaignDaySum(CmCampaignDaySumVO vo) throws Exception {
		cmCampaignDaySumMapper.modifyCmCampaignDaySum(vo);
	}

	/**
	 * 캠페인 일집계을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CmCampaignDaySumVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeCmCampaignDaySum(CmCampaignDaySumVO vo) throws Exception {
		cmCampaignDaySumMapper.removeCmCampaignDaySum(vo);
	}

	/**
	 * 캠페인 일집계을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CmCampaignDaySumVO
	 * @return 조회한 캠페인 일집계
	 * @exception Exception
	 */
	@Override
	public CmCampaignDaySumVO retrieveCmCampaignDaySum(CmCampaignDaySumVO vo) throws Exception {
		CmCampaignDaySumVO resultVO = cmCampaignDaySumMapper.retrieveCmCampaignDaySum(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 캠페인 일집계 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 캠페인 일집계 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveCmCampaignDaySumList(CmmDefaultVO searchVO) throws Exception {
		return cmCampaignDaySumMapper.retrieveCmCampaignDaySumList(searchVO);
	}

	/**
	 * 캠페인 일집계 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 캠페인 일집계 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveCmCampaignDaySumListCnt(CmmDefaultVO searchVO) {
		return cmCampaignDaySumMapper.retrieveCmCampaignDaySumListCnt(searchVO);
	}

}
