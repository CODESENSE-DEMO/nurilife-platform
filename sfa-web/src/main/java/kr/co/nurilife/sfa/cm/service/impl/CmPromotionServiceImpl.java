package kr.co.nurilife.sfa.cm.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.cm.service.CmPromotionService;
import kr.co.nurilife.sfa.cm.service.CmPromotionVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import kr.co.nurilife.common.flow.BizRuleException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

import kr.co.nurilife.sfa.cm.service.CmPromotionFlow;
import kr.co.nurilife.sfa.cm.service.CmPromotionValidator;

/**
 * @Class Name : CmPromotionServiceImpl.java
 * @Description : 시책 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.18     서준호         최초생성
 * @ 2018.02.08     장혜린         CSR-2018-0639 차세대 전환 대응
 *
 * @author 누리생명 영업지원시스템 개발팀 (서준호)
 * @since 2015.07.18
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("cmPromotionService")
public class CmPromotionServiceImpl extends EgovAbstractServiceImpl implements CmPromotionService {

	private static final Logger LOGGER = LoggerFactory.getLogger(CmPromotionServiceImpl.class);

	/** CmPromotionMapper */
	@Resource(name = "cmPromotionMapper")
	private CmPromotionMapper cmPromotionMapper;

	@Resource(name = "cmPromotionProcMapper")
	private CmPromotionProcMapper cmPromotionProcMapper;

	/**
	 * 시책을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CmPromotionVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registCmPromotion(CmPromotionVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());
		// 상태는 화면에서 받지 않고 항상 최초 상태로 시작한다
		vo.setStatCd(CmPromotionFlow.INIT);
		vo.setProcUserId(vo.getRegId());
		CmPromotionValidator.check(vo);
		cmPromotionMapper.registCmPromotion(vo);
		return vo.getPromoNo();
	}

	/**
	 * 시책을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CmPromotionVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyCmPromotion(CmPromotionVO vo) throws Exception {
		CmPromotionVO saved = lock(vo);
		if (!CmPromotionFlow.isEditable(saved.getStatCd())) {
			throw new BizRuleException(CmPromotionFlow.RULE.stateName(saved.getStatCd()) + " 상태에서는 수정할 수 없습니다.");
		}
		CmPromotionValidator.check(vo);
		cmPromotionMapper.modifyCmPromotion(vo);
	}

	/**
	 * 시책을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CmPromotionVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeCmPromotion(CmPromotionVO vo) throws Exception {
		CmPromotionVO saved = lock(vo);
		if (!CmPromotionFlow.INIT.equals(saved.getStatCd())) {
			throw new BizRuleException("처리가 시작된 건은 삭제할 수 없습니다. 상태: " + CmPromotionFlow.RULE.stateName(saved.getStatCd()));
		}
		cmPromotionMapper.removeCmPromotion(vo);
	}

	/**
	 * 시책을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CmPromotionVO
	 * @return 조회한 시책
	 * @exception Exception
	 */
	@Override
	public CmPromotionVO retrieveCmPromotion(CmPromotionVO vo) throws Exception {
		CmPromotionVO resultVO = cmPromotionMapper.retrieveCmPromotion(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 시책 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 시책 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveCmPromotionList(CmmDefaultVO searchVO) throws Exception {
		return cmPromotionMapper.retrieveCmPromotionList(searchVO);
	}

	/**
	 * 시책 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 시책 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveCmPromotionListCnt(CmmDefaultVO searchVO) {
		return cmPromotionMapper.retrieveCmPromotionListCnt(searchVO);
	}

	/** 수정/삭제하는 동안 다른 사용자가 상태를 바꾸지 못하게 행을 잠근다. */
	private CmPromotionVO lock(CmPromotionVO vo) throws Exception {
		CmPromotionVO saved = cmPromotionProcMapper.selectForUpdate(vo.getPromoNo());
		if (saved == null) {
			throw processException("info.nodata.msg");
		}
		return saved;
	}

}
