package kr.co.nurilife.sfa.pf.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.pf.service.PfAwardService;
import kr.co.nurilife.sfa.pf.service.PfAwardVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import kr.co.nurilife.common.flow.BizRuleException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

import kr.co.nurilife.sfa.pf.service.PfAwardFlow;
import kr.co.nurilife.sfa.pf.service.PfAwardValidator;

/**
 * @Class Name : PfAwardServiceImpl.java
 * @Description : 시상 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.26     서준호         최초생성
 *
 * @author 누리생명 영업지원시스템 개발팀 (서준호)
 * @since 2015.07.26
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("pfAwardService")
public class PfAwardServiceImpl extends EgovAbstractServiceImpl implements PfAwardService {

	private static final Logger LOGGER = LoggerFactory.getLogger(PfAwardServiceImpl.class);

	/** PfAwardMapper */
	@Resource(name = "pfAwardMapper")
	private PfAwardMapper pfAwardMapper;

	@Resource(name = "pfAwardProcMapper")
	private PfAwardProcMapper pfAwardProcMapper;

	/**
	 * 시상을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 PfAwardVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registPfAward(PfAwardVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());
		// 상태는 화면에서 받지 않고 항상 최초 상태로 시작한다
		vo.setStatCd(PfAwardFlow.INIT);
		vo.setProcUserId(vo.getRegId());
		PfAwardValidator.check(vo);
		pfAwardMapper.registPfAward(vo);
		return vo.getAwardNo();
	}

	/**
	 * 시상을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 PfAwardVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyPfAward(PfAwardVO vo) throws Exception {
		PfAwardVO saved = lock(vo);
		if (!PfAwardFlow.isEditable(saved.getStatCd())) {
			throw new BizRuleException(PfAwardFlow.RULE.stateName(saved.getStatCd()) + " 상태에서는 수정할 수 없습니다.");
		}
		PfAwardValidator.check(vo);
		pfAwardMapper.modifyPfAward(vo);
	}

	/**
	 * 시상을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 PfAwardVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removePfAward(PfAwardVO vo) throws Exception {
		PfAwardVO saved = lock(vo);
		if (!PfAwardFlow.INIT.equals(saved.getStatCd())) {
			throw new BizRuleException("처리가 시작된 건은 삭제할 수 없습니다. 상태: " + PfAwardFlow.RULE.stateName(saved.getStatCd()));
		}
		pfAwardMapper.removePfAward(vo);
	}

	/**
	 * 시상을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PfAwardVO
	 * @return 조회한 시상
	 * @exception Exception
	 */
	@Override
	public PfAwardVO retrievePfAward(PfAwardVO vo) throws Exception {
		PfAwardVO resultVO = pfAwardMapper.retrievePfAward(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 시상 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 시상 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrievePfAwardList(CmmDefaultVO searchVO) throws Exception {
		return pfAwardMapper.retrievePfAwardList(searchVO);
	}

	/**
	 * 시상 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 시상 총 갯수
	 * @exception
	 */
	@Override
	public int retrievePfAwardListCnt(CmmDefaultVO searchVO) {
		return pfAwardMapper.retrievePfAwardListCnt(searchVO);
	}

	/** 수정/삭제하는 동안 다른 사용자가 상태를 바꾸지 못하게 행을 잠근다. */
	private PfAwardVO lock(PfAwardVO vo) throws Exception {
		PfAwardVO saved = pfAwardProcMapper.selectForUpdate(vo.getAwardNo());
		if (saved == null) {
			throw processException("info.nodata.msg");
		}
		return saved;
	}

}
