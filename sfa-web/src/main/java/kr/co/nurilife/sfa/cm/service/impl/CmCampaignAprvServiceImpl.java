package kr.co.nurilife.sfa.cm.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.cm.service.CmCampaignAprvService;
import kr.co.nurilife.sfa.cm.service.CmCampaignAprvVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : CmCampaignAprvServiceImpl.java
 * @Description : 캠페인 결재 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.06     서준호         최초생성
 * @ 2019.06.26     장혜린         CSR-2019-0733 금감원 지적사항 반영
 *
 * @author 누리생명 영업지원시스템 개발팀 (서준호)
 * @since 2015.07.06
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("cmCampaignAprvService")
public class CmCampaignAprvServiceImpl extends EgovAbstractServiceImpl implements CmCampaignAprvService {

	private static final Logger LOGGER = LoggerFactory.getLogger(CmCampaignAprvServiceImpl.class);

	/** CmCampaignAprvMapper */
	@Resource(name = "cmCampaignAprvMapper")
	private CmCampaignAprvMapper cmCampaignAprvMapper;

	/**
	 * 캠페인 결재을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CmCampaignAprvVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registCmCampaignAprv(CmCampaignAprvVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		cmCampaignAprvMapper.registCmCampaignAprv(vo);
		return vo.getCampNo();
	}

	/**
	 * 캠페인 결재을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CmCampaignAprvVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyCmCampaignAprv(CmCampaignAprvVO vo) throws Exception {
		cmCampaignAprvMapper.modifyCmCampaignAprv(vo);
	}

	/**
	 * 캠페인 결재을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CmCampaignAprvVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeCmCampaignAprv(CmCampaignAprvVO vo) throws Exception {
		cmCampaignAprvMapper.removeCmCampaignAprv(vo);
	}

	/**
	 * 캠페인 결재을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CmCampaignAprvVO
	 * @return 조회한 캠페인 결재
	 * @exception Exception
	 */
	@Override
	public CmCampaignAprvVO retrieveCmCampaignAprv(CmCampaignAprvVO vo) throws Exception {
		CmCampaignAprvVO resultVO = cmCampaignAprvMapper.retrieveCmCampaignAprv(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 캠페인 결재 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 캠페인 결재 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveCmCampaignAprvList(CmmDefaultVO searchVO) throws Exception {
		return cmCampaignAprvMapper.retrieveCmCampaignAprvList(searchVO);
	}

	/**
	 * 캠페인 결재 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 캠페인 결재 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveCmCampaignAprvListCnt(CmmDefaultVO searchVO) {
		return cmCampaignAprvMapper.retrieveCmCampaignAprvListCnt(searchVO);
	}

}
