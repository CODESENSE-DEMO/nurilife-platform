package kr.co.nurilife.sfa.cm.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.cm.service.CmCampaignHistService;
import kr.co.nurilife.sfa.cm.service.CmCampaignHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : CmCampaignHistServiceImpl.java
 * @Description : 캠페인 변경이력 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.02     조은비         최초생성
 * @ 2021.07.26     정수진         CSR-2021-0294 금감원 지적사항 반영
 * @ 2023.07.04     정수진         CSR-2023-0110 불필요 로그 정리
 *
 * @author 누리생명 영업지원시스템 개발팀 (조은비)
 * @since 2015.07.02
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("cmCampaignHistService")
public class CmCampaignHistServiceImpl extends EgovAbstractServiceImpl implements CmCampaignHistService {

	private static final Logger LOGGER = LoggerFactory.getLogger(CmCampaignHistServiceImpl.class);

	/** CmCampaignHistMapper */
	@Resource(name = "cmCampaignHistMapper")
	private CmCampaignHistMapper cmCampaignHistMapper;

	/**
	 * 캠페인 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CmCampaignHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registCmCampaignHist(CmCampaignHistVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		cmCampaignHistMapper.registCmCampaignHist(vo);
		return vo.getCampNo();
	}

	/**
	 * 캠페인 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CmCampaignHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyCmCampaignHist(CmCampaignHistVO vo) throws Exception {
		cmCampaignHistMapper.modifyCmCampaignHist(vo);
	}

	/**
	 * 캠페인 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CmCampaignHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeCmCampaignHist(CmCampaignHistVO vo) throws Exception {
		cmCampaignHistMapper.removeCmCampaignHist(vo);
	}

	/**
	 * 캠페인 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CmCampaignHistVO
	 * @return 조회한 캠페인 변경이력
	 * @exception Exception
	 */
	@Override
	public CmCampaignHistVO retrieveCmCampaignHist(CmCampaignHistVO vo) throws Exception {
		CmCampaignHistVO resultVO = cmCampaignHistMapper.retrieveCmCampaignHist(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 캠페인 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 캠페인 변경이력 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveCmCampaignHistList(CmmDefaultVO searchVO) throws Exception {
		return cmCampaignHistMapper.retrieveCmCampaignHistList(searchVO);
	}

	/**
	 * 캠페인 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 캠페인 변경이력 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveCmCampaignHistListCnt(CmmDefaultVO searchVO) {
		return cmCampaignHistMapper.retrieveCmCampaignHistListCnt(searchVO);
	}

}
