package kr.co.nurilife.sfa.cm.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.cm.service.CmCampaignTrgtService;
import kr.co.nurilife.sfa.cm.service.CmCampaignTrgtVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : CmCampaignTrgtServiceImpl.java
 * @Description : 캠페인 처리대상 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.10     권혁진         최초생성
 * @ 2017.07.05     조은비         CSR-2017-0203 권한 체크 추가
 *
 * @author 누리생명 영업지원시스템 개발팀 (권혁진)
 * @since 2015.07.10
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("cmCampaignTrgtService")
public class CmCampaignTrgtServiceImpl extends EgovAbstractServiceImpl implements CmCampaignTrgtService {

	private static final Logger LOGGER = LoggerFactory.getLogger(CmCampaignTrgtServiceImpl.class);

	/** CmCampaignTrgtMapper */
	@Resource(name = "cmCampaignTrgtMapper")
	private CmCampaignTrgtMapper cmCampaignTrgtMapper;

	/**
	 * 캠페인 처리대상을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CmCampaignTrgtVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registCmCampaignTrgt(CmCampaignTrgtVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		cmCampaignTrgtMapper.registCmCampaignTrgt(vo);
		return vo.getExtrDt();
	}

	/**
	 * 캠페인 처리대상을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CmCampaignTrgtVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyCmCampaignTrgt(CmCampaignTrgtVO vo) throws Exception {
		cmCampaignTrgtMapper.modifyCmCampaignTrgt(vo);
	}

	/**
	 * 캠페인 처리대상을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CmCampaignTrgtVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeCmCampaignTrgt(CmCampaignTrgtVO vo) throws Exception {
		cmCampaignTrgtMapper.removeCmCampaignTrgt(vo);
	}

	/**
	 * 캠페인 처리대상을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CmCampaignTrgtVO
	 * @return 조회한 캠페인 처리대상
	 * @exception Exception
	 */
	@Override
	public CmCampaignTrgtVO retrieveCmCampaignTrgt(CmCampaignTrgtVO vo) throws Exception {
		CmCampaignTrgtVO resultVO = cmCampaignTrgtMapper.retrieveCmCampaignTrgt(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 캠페인 처리대상 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 캠페인 처리대상 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveCmCampaignTrgtList(CmmDefaultVO searchVO) throws Exception {
		return cmCampaignTrgtMapper.retrieveCmCampaignTrgtList(searchVO);
	}

	/**
	 * 캠페인 처리대상 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 캠페인 처리대상 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveCmCampaignTrgtListCnt(CmmDefaultVO searchVO) {
		return cmCampaignTrgtMapper.retrieveCmCampaignTrgtListCnt(searchVO);
	}

}
