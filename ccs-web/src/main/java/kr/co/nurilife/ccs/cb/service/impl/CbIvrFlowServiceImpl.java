package kr.co.nurilife.ccs.cb.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.cb.service.CbIvrFlowService;
import kr.co.nurilife.ccs.cb.service.CbIvrFlowVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import kr.co.nurilife.common.flow.BizRuleException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

import kr.co.nurilife.ccs.cb.service.CbIvrFlowFlow;
import kr.co.nurilife.ccs.cb.service.CbIvrFlowValidator;

/**
 * @Class Name : CbIvrFlowServiceImpl.java
 * @Description : ARS시나리오 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.09     오지은         최초생성
 *
 * @author 누리생명 콜센터시스템 개발팀 (오지은)
 * @since 2013.09.09
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("cbIvrFlowService")
public class CbIvrFlowServiceImpl extends EgovAbstractServiceImpl implements CbIvrFlowService {

	private static final Logger LOGGER = LoggerFactory.getLogger(CbIvrFlowServiceImpl.class);

	/** CbIvrFlowDAO */
	@Resource(name = "cbIvrFlowDAO")
	private CbIvrFlowDAO cbIvrFlowDAO;

	@Resource(name = "cbIvrFlowProcMapper")
	private CbIvrFlowProcMapper cbIvrFlowProcMapper;

	/**
	 * ARS시나리오을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CbIvrFlowVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertCbIvrFlow(CbIvrFlowVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());
		// 상태는 화면에서 받지 않고 항상 최초 상태로 시작한다
		vo.setStatCd(CbIvrFlowFlow.INIT);
		vo.setProcUserId(vo.getRegId());
		CbIvrFlowValidator.check(vo);
		cbIvrFlowDAO.insertCbIvrFlow(vo);
		return vo.getIvrFlowNo();
	}

	/**
	 * ARS시나리오을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CbIvrFlowVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateCbIvrFlow(CbIvrFlowVO vo) throws Exception {
		CbIvrFlowVO saved = lock(vo);
		if (!CbIvrFlowFlow.isEditable(saved.getStatCd())) {
			throw new BizRuleException(CbIvrFlowFlow.RULE.stateName(saved.getStatCd()) + " 상태에서는 수정할 수 없습니다.");
		}
		CbIvrFlowValidator.check(vo);
		cbIvrFlowDAO.updateCbIvrFlow(vo);
	}

	/**
	 * ARS시나리오을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CbIvrFlowVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteCbIvrFlow(CbIvrFlowVO vo) throws Exception {
		CbIvrFlowVO saved = lock(vo);
		if (!CbIvrFlowFlow.INIT.equals(saved.getStatCd())) {
			throw new BizRuleException("처리가 시작된 건은 삭제할 수 없습니다. 상태: " + CbIvrFlowFlow.RULE.stateName(saved.getStatCd()));
		}
		cbIvrFlowDAO.deleteCbIvrFlow(vo);
	}

	/**
	 * ARS시나리오을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CbIvrFlowVO
	 * @return 조회한 ARS시나리오
	 * @exception Exception
	 */
	@Override
	public CbIvrFlowVO selectCbIvrFlow(CbIvrFlowVO vo) throws Exception {
		CbIvrFlowVO resultVO = cbIvrFlowDAO.selectCbIvrFlow(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * ARS시나리오 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return ARS시나리오 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectCbIvrFlowList(CmmDefaultVO searchVO) throws Exception {
		return cbIvrFlowDAO.selectCbIvrFlowList(searchVO);
	}

	/**
	 * ARS시나리오 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return ARS시나리오 총 갯수
	 * @exception
	 */
	@Override
	public int selectCbIvrFlowListTotCnt(CmmDefaultVO searchVO) {
		return cbIvrFlowDAO.selectCbIvrFlowListTotCnt(searchVO);
	}

	/** 수정/삭제하는 동안 다른 사용자가 상태를 바꾸지 못하게 행을 잠근다. */
	private CbIvrFlowVO lock(CbIvrFlowVO vo) throws Exception {
		CbIvrFlowVO saved = cbIvrFlowProcMapper.selectForUpdate(vo.getIvrFlowNo());
		if (saved == null) {
			throw processException("info.nodata.msg");
		}
		return saved;
	}

}
