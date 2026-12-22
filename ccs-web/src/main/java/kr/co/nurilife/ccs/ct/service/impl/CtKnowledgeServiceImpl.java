package kr.co.nurilife.ccs.ct.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.ct.service.CtKnowledgeService;
import kr.co.nurilife.ccs.ct.service.CtKnowledgeVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import kr.co.nurilife.common.flow.BizRuleException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

import kr.co.nurilife.ccs.ct.service.CtKnowledgeFlow;
import kr.co.nurilife.ccs.ct.service.CtKnowledgeValidator;

/**
 * @Class Name : CtKnowledgeServiceImpl.java
 * @Description : 지식정보 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.11     한승우         최초생성
 * @ 2023.04.12     강민호         CSR-2023-0256 검색조건 기본값 변경
 *
 * @author 누리생명 콜센터시스템 개발팀 (한승우)
 * @since 2013.09.11
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("ctKnowledgeService")
public class CtKnowledgeServiceImpl extends EgovAbstractServiceImpl implements CtKnowledgeService {

	private static final Logger LOGGER = LoggerFactory.getLogger(CtKnowledgeServiceImpl.class);

	/** CtKnowledgeDAO */
	@Resource(name = "ctKnowledgeDAO")
	private CtKnowledgeDAO ctKnowledgeDAO;

	@Resource(name = "ctKnowledgeProcMapper")
	private CtKnowledgeProcMapper ctKnowledgeProcMapper;

	/**
	 * 지식정보을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CtKnowledgeVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertCtKnowledge(CtKnowledgeVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());
		// 상태는 화면에서 받지 않고 항상 최초 상태로 시작한다
		vo.setStatCd(CtKnowledgeFlow.INIT);
		vo.setProcUserId(vo.getRegId());
		CtKnowledgeValidator.check(vo);
		ctKnowledgeDAO.insertCtKnowledge(vo);
		return vo.getKnowNo();
	}

	/**
	 * 지식정보을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CtKnowledgeVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateCtKnowledge(CtKnowledgeVO vo) throws Exception {
		CtKnowledgeVO saved = lock(vo);
		if (!CtKnowledgeFlow.isEditable(saved.getStatCd())) {
			throw new BizRuleException(CtKnowledgeFlow.RULE.stateName(saved.getStatCd()) + " 상태에서는 수정할 수 없습니다.");
		}
		CtKnowledgeValidator.check(vo);
		ctKnowledgeDAO.updateCtKnowledge(vo);
	}

	/**
	 * 지식정보을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CtKnowledgeVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteCtKnowledge(CtKnowledgeVO vo) throws Exception {
		CtKnowledgeVO saved = lock(vo);
		if (!CtKnowledgeFlow.INIT.equals(saved.getStatCd())) {
			throw new BizRuleException("처리가 시작된 건은 삭제할 수 없습니다. 상태: " + CtKnowledgeFlow.RULE.stateName(saved.getStatCd()));
		}
		ctKnowledgeDAO.deleteCtKnowledge(vo);
	}

	/**
	 * 지식정보을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CtKnowledgeVO
	 * @return 조회한 지식정보
	 * @exception Exception
	 */
	@Override
	public CtKnowledgeVO selectCtKnowledge(CtKnowledgeVO vo) throws Exception {
		CtKnowledgeVO resultVO = ctKnowledgeDAO.selectCtKnowledge(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 지식정보 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 지식정보 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectCtKnowledgeList(CmmDefaultVO searchVO) throws Exception {
		return ctKnowledgeDAO.selectCtKnowledgeList(searchVO);
	}

	/**
	 * 지식정보 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 지식정보 총 갯수
	 * @exception
	 */
	@Override
	public int selectCtKnowledgeListTotCnt(CmmDefaultVO searchVO) {
		return ctKnowledgeDAO.selectCtKnowledgeListTotCnt(searchVO);
	}

	/** 수정/삭제하는 동안 다른 사용자가 상태를 바꾸지 못하게 행을 잠근다. */
	private CtKnowledgeVO lock(CtKnowledgeVO vo) throws Exception {
		CtKnowledgeVO saved = ctKnowledgeProcMapper.selectForUpdate(vo.getKnowNo());
		if (saved == null) {
			throw processException("info.nodata.msg");
		}
		return saved;
	}

}
