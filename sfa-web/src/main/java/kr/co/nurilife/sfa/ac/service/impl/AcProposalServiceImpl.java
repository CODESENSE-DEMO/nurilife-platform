package kr.co.nurilife.sfa.ac.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.ac.service.AcProposalService;
import kr.co.nurilife.sfa.ac.service.AcProposalVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import kr.co.nurilife.common.flow.BizRuleException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

import kr.co.nurilife.sfa.ac.service.AcProposalFlow;
import kr.co.nurilife.sfa.ac.service.AcProposalValidator;

/**
 * @Class Name : AcProposalServiceImpl.java
 * @Description : 가입설계 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.18     최동욱         최초생성
 * @ 2018.12.13     신미경         CSR-2018-0640 조회조건 추가
 * @ 2019.02.03     강민호         CSR-2019-0311 개인정보 마스킹 적용
 *
 * @author 누리생명 영업지원시스템 개발팀 (최동욱)
 * @since 2015.07.18
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("acProposalService")
public class AcProposalServiceImpl extends EgovAbstractServiceImpl implements AcProposalService {

	private static final Logger LOGGER = LoggerFactory.getLogger(AcProposalServiceImpl.class);

	/** AcProposalMapper */
	@Resource(name = "acProposalMapper")
	private AcProposalMapper acProposalMapper;

	@Resource(name = "acProposalProcMapper")
	private AcProposalProcMapper acProposalProcMapper;

	/**
	 * 가입설계을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 AcProposalVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registAcProposal(AcProposalVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());
		// 상태는 화면에서 받지 않고 항상 최초 상태로 시작한다
		vo.setStatCd(AcProposalFlow.INIT);
		vo.setProcUserId(vo.getRegId());
		AcProposalValidator.check(vo);
		acProposalMapper.registAcProposal(vo);
		return vo.getProposalNo();
	}

	/**
	 * 가입설계을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 AcProposalVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyAcProposal(AcProposalVO vo) throws Exception {
		AcProposalVO saved = lock(vo);
		if (!AcProposalFlow.isEditable(saved.getStatCd())) {
			throw new BizRuleException(AcProposalFlow.RULE.stateName(saved.getStatCd()) + " 상태에서는 수정할 수 없습니다.");
		}
		AcProposalValidator.check(vo);
		acProposalMapper.modifyAcProposal(vo);
	}

	/**
	 * 가입설계을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 AcProposalVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeAcProposal(AcProposalVO vo) throws Exception {
		AcProposalVO saved = lock(vo);
		if (!AcProposalFlow.INIT.equals(saved.getStatCd())) {
			throw new BizRuleException("처리가 시작된 건은 삭제할 수 없습니다. 상태: " + AcProposalFlow.RULE.stateName(saved.getStatCd()));
		}
		acProposalMapper.removeAcProposal(vo);
	}

	/**
	 * 가입설계을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 AcProposalVO
	 * @return 조회한 가입설계
	 * @exception Exception
	 */
	@Override
	public AcProposalVO retrieveAcProposal(AcProposalVO vo) throws Exception {
		AcProposalVO resultVO = acProposalMapper.retrieveAcProposal(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 가입설계 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 가입설계 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveAcProposalList(CmmDefaultVO searchVO) throws Exception {
		return acProposalMapper.retrieveAcProposalList(searchVO);
	}

	/**
	 * 가입설계 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 가입설계 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveAcProposalListCnt(CmmDefaultVO searchVO) {
		return acProposalMapper.retrieveAcProposalListCnt(searchVO);
	}

	/** 수정/삭제하는 동안 다른 사용자가 상태를 바꾸지 못하게 행을 잠근다. */
	private AcProposalVO lock(AcProposalVO vo) throws Exception {
		AcProposalVO saved = acProposalProcMapper.selectForUpdate(vo.getProposalNo());
		if (saved == null) {
			throw processException("info.nodata.msg");
		}
		return saved;
	}

}
