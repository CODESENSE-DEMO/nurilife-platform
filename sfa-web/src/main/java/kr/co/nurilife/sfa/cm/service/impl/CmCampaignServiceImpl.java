package kr.co.nurilife.sfa.cm.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.cm.service.CmCampaignService;
import kr.co.nurilife.sfa.cm.service.CmCampaignVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import kr.co.nurilife.common.flow.BizRuleException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

import kr.co.nurilife.sfa.cm.service.CmCampaignFlow;
import kr.co.nurilife.sfa.cm.service.CmCampaignValidator;

/**
 * @Class Name : CmCampaignServiceImpl.java
 * @Description : 캠페인 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.14     한승우         최초생성
 * @ 2020.05.12     황보람         CSR-2020-0506 조회조건 추가
 * @ 2023.02.08     김성훈         CSR-2023-0094 검색조건 기본값 변경
 * @ 2024.02.19     박지영         CSR-2024-0314 차세대 전환 대응
 *
 * @author 누리생명 영업지원시스템 개발팀 (한승우)
 * @since 2015.07.14
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("cmCampaignService")
public class CmCampaignServiceImpl extends EgovAbstractServiceImpl implements CmCampaignService {

	private static final Logger LOGGER = LoggerFactory.getLogger(CmCampaignServiceImpl.class);

	/** CmCampaignMapper */
	@Resource(name = "cmCampaignMapper")
	private CmCampaignMapper cmCampaignMapper;

	@Resource(name = "cmCampaignProcMapper")
	private CmCampaignProcMapper cmCampaignProcMapper;

	/**
	 * 캠페인을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CmCampaignVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registCmCampaign(CmCampaignVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());
		// 상태는 화면에서 받지 않고 항상 최초 상태로 시작한다
		vo.setStatCd(CmCampaignFlow.INIT);
		vo.setProcUserId(vo.getRegId());
		CmCampaignValidator.check(vo);
		cmCampaignMapper.registCmCampaign(vo);
		return vo.getCampNo();
	}

	/**
	 * 캠페인을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CmCampaignVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyCmCampaign(CmCampaignVO vo) throws Exception {
		CmCampaignVO saved = lock(vo);
		if (!CmCampaignFlow.isEditable(saved.getStatCd())) {
			throw new BizRuleException(CmCampaignFlow.RULE.stateName(saved.getStatCd()) + " 상태에서는 수정할 수 없습니다.");
		}
		CmCampaignValidator.check(vo);
		cmCampaignMapper.modifyCmCampaign(vo);
	}

	/**
	 * 캠페인을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CmCampaignVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeCmCampaign(CmCampaignVO vo) throws Exception {
		CmCampaignVO saved = lock(vo);
		if (!CmCampaignFlow.INIT.equals(saved.getStatCd())) {
			throw new BizRuleException("처리가 시작된 건은 삭제할 수 없습니다. 상태: " + CmCampaignFlow.RULE.stateName(saved.getStatCd()));
		}
		cmCampaignMapper.removeCmCampaign(vo);
	}

	/**
	 * 캠페인을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CmCampaignVO
	 * @return 조회한 캠페인
	 * @exception Exception
	 */
	@Override
	public CmCampaignVO retrieveCmCampaign(CmCampaignVO vo) throws Exception {
		CmCampaignVO resultVO = cmCampaignMapper.retrieveCmCampaign(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 캠페인 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 캠페인 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveCmCampaignList(CmmDefaultVO searchVO) throws Exception {
		return cmCampaignMapper.retrieveCmCampaignList(searchVO);
	}

	/**
	 * 캠페인 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 캠페인 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveCmCampaignListCnt(CmmDefaultVO searchVO) {
		return cmCampaignMapper.retrieveCmCampaignListCnt(searchVO);
	}

	/** 수정/삭제하는 동안 다른 사용자가 상태를 바꾸지 못하게 행을 잠근다. */
	private CmCampaignVO lock(CmCampaignVO vo) throws Exception {
		CmCampaignVO saved = cmCampaignProcMapper.selectForUpdate(vo.getCampNo());
		if (saved == null) {
			throw processException("info.nodata.msg");
		}
		return saved;
	}

}
