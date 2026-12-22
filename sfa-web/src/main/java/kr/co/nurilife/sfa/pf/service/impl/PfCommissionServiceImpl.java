package kr.co.nurilife.sfa.pf.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.pf.service.PfCommissionService;
import kr.co.nurilife.sfa.pf.service.PfCommissionVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import kr.co.nurilife.common.flow.BizRuleException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

import kr.co.nurilife.sfa.pf.service.PfCommissionFlow;
import kr.co.nurilife.sfa.pf.service.PfCommissionValidator;

/**
 * @Class Name : PfCommissionServiceImpl.java
 * @Description : 모집수수료 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.15     이정민         최초생성
 * @ 2017.11.01     오지은         CSR-2017-0774 화면 항목 변경
 * @ 2021.07.19     박지영         CSR-2021-0174 개인정보 마스킹 적용
 * @ 2024.03.04     신미경         CSR-2024-0461 개인정보 마스킹 적용
 *
 * @author 누리생명 영업지원시스템 개발팀 (이정민)
 * @since 2015.07.15
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("pfCommissionService")
public class PfCommissionServiceImpl extends EgovAbstractServiceImpl implements PfCommissionService {

	private static final Logger LOGGER = LoggerFactory.getLogger(PfCommissionServiceImpl.class);

	/** PfCommissionMapper */
	@Resource(name = "pfCommissionMapper")
	private PfCommissionMapper pfCommissionMapper;

	@Resource(name = "pfCommissionProcMapper")
	private PfCommissionProcMapper pfCommissionProcMapper;

	/**
	 * 모집수수료을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 PfCommissionVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registPfCommission(PfCommissionVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());
		// 상태는 화면에서 받지 않고 항상 최초 상태로 시작한다
		vo.setStatCd(PfCommissionFlow.INIT);
		vo.setProcUserId(vo.getRegId());
		PfCommissionValidator.check(vo);
		pfCommissionMapper.registPfCommission(vo);
		return vo.getCommNo();
	}

	/**
	 * 모집수수료을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 PfCommissionVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyPfCommission(PfCommissionVO vo) throws Exception {
		PfCommissionVO saved = lock(vo);
		if (!PfCommissionFlow.isEditable(saved.getStatCd())) {
			throw new BizRuleException(PfCommissionFlow.RULE.stateName(saved.getStatCd()) + " 상태에서는 수정할 수 없습니다.");
		}
		PfCommissionValidator.check(vo);
		pfCommissionMapper.modifyPfCommission(vo);
	}

	/**
	 * 모집수수료을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 PfCommissionVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removePfCommission(PfCommissionVO vo) throws Exception {
		PfCommissionVO saved = lock(vo);
		if (!PfCommissionFlow.INIT.equals(saved.getStatCd())) {
			throw new BizRuleException("처리가 시작된 건은 삭제할 수 없습니다. 상태: " + PfCommissionFlow.RULE.stateName(saved.getStatCd()));
		}
		pfCommissionMapper.removePfCommission(vo);
	}

	/**
	 * 모집수수료을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PfCommissionVO
	 * @return 조회한 모집수수료
	 * @exception Exception
	 */
	@Override
	public PfCommissionVO retrievePfCommission(PfCommissionVO vo) throws Exception {
		PfCommissionVO resultVO = pfCommissionMapper.retrievePfCommission(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 모집수수료 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 모집수수료 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrievePfCommissionList(CmmDefaultVO searchVO) throws Exception {
		return pfCommissionMapper.retrievePfCommissionList(searchVO);
	}

	/**
	 * 모집수수료 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 모집수수료 총 갯수
	 * @exception
	 */
	@Override
	public int retrievePfCommissionListCnt(CmmDefaultVO searchVO) {
		return pfCommissionMapper.retrievePfCommissionListCnt(searchVO);
	}

	/** 수정/삭제하는 동안 다른 사용자가 상태를 바꾸지 못하게 행을 잠근다. */
	private PfCommissionVO lock(PfCommissionVO vo) throws Exception {
		PfCommissionVO saved = pfCommissionProcMapper.selectForUpdate(vo.getCommNo());
		if (saved == null) {
			throw processException("info.nodata.msg");
		}
		return saved;
	}

}
