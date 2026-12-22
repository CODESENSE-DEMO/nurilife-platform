package kr.co.nurilife.ccs.ws.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.ws.service.WsWorkPlanService;
import kr.co.nurilife.ccs.ws.service.WsWorkPlanVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import kr.co.nurilife.common.flow.BizRuleException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

import kr.co.nurilife.ccs.ws.service.WsWorkPlanFlow;
import kr.co.nurilife.ccs.ws.service.WsWorkPlanValidator;

/**
 * @Class Name : WsWorkPlanServiceImpl.java
 * @Description : 근무계획 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.13     강민호         최초생성
 * @ 2015.07.22     임재현         CSR-2015-0410 조회조건 추가
 * @ 2017.10.19     오지은         CSR-2017-0820 차세대 전환 대응
 * @ 2020.10.03     최동욱         CSR-2020-0448 화면 항목 변경
 *
 * @author 누리생명 콜센터시스템 개발팀 (강민호)
 * @since 2013.09.13
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("wsWorkPlanService")
public class WsWorkPlanServiceImpl extends EgovAbstractServiceImpl implements WsWorkPlanService {

	private static final Logger LOGGER = LoggerFactory.getLogger(WsWorkPlanServiceImpl.class);

	/** WsWorkPlanDAO */
	@Resource(name = "wsWorkPlanDAO")
	private WsWorkPlanDAO wsWorkPlanDAO;

	@Resource(name = "wsWorkPlanProcMapper")
	private WsWorkPlanProcMapper wsWorkPlanProcMapper;

	/**
	 * 근무계획을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 WsWorkPlanVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertWsWorkPlan(WsWorkPlanVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());
		// 상태는 화면에서 받지 않고 항상 최초 상태로 시작한다
		vo.setStatCd(WsWorkPlanFlow.INIT);
		vo.setProcUserId(vo.getRegId());
		WsWorkPlanValidator.check(vo);
		wsWorkPlanDAO.insertWsWorkPlan(vo);
		return vo.getWorkPlanNo();
	}

	/**
	 * 근무계획을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 WsWorkPlanVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateWsWorkPlan(WsWorkPlanVO vo) throws Exception {
		WsWorkPlanVO saved = lock(vo);
		if (!WsWorkPlanFlow.isEditable(saved.getStatCd())) {
			throw new BizRuleException(WsWorkPlanFlow.RULE.stateName(saved.getStatCd()) + " 상태에서는 수정할 수 없습니다.");
		}
		WsWorkPlanValidator.check(vo);
		wsWorkPlanDAO.updateWsWorkPlan(vo);
	}

	/**
	 * 근무계획을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 WsWorkPlanVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteWsWorkPlan(WsWorkPlanVO vo) throws Exception {
		WsWorkPlanVO saved = lock(vo);
		if (!WsWorkPlanFlow.INIT.equals(saved.getStatCd())) {
			throw new BizRuleException("처리가 시작된 건은 삭제할 수 없습니다. 상태: " + WsWorkPlanFlow.RULE.stateName(saved.getStatCd()));
		}
		wsWorkPlanDAO.deleteWsWorkPlan(vo);
	}

	/**
	 * 근무계획을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 WsWorkPlanVO
	 * @return 조회한 근무계획
	 * @exception Exception
	 */
	@Override
	public WsWorkPlanVO selectWsWorkPlan(WsWorkPlanVO vo) throws Exception {
		WsWorkPlanVO resultVO = wsWorkPlanDAO.selectWsWorkPlan(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 근무계획 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 근무계획 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectWsWorkPlanList(CmmDefaultVO searchVO) throws Exception {
		return wsWorkPlanDAO.selectWsWorkPlanList(searchVO);
	}

	/**
	 * 근무계획 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 근무계획 총 갯수
	 * @exception
	 */
	@Override
	public int selectWsWorkPlanListTotCnt(CmmDefaultVO searchVO) {
		return wsWorkPlanDAO.selectWsWorkPlanListTotCnt(searchVO);
	}

	/** 수정/삭제하는 동안 다른 사용자가 상태를 바꾸지 못하게 행을 잠근다. */
	private WsWorkPlanVO lock(WsWorkPlanVO vo) throws Exception {
		WsWorkPlanVO saved = wsWorkPlanProcMapper.selectForUpdate(vo.getWorkPlanNo());
		if (saved == null) {
			throw processException("info.nodata.msg");
		}
		return saved;
	}

}
