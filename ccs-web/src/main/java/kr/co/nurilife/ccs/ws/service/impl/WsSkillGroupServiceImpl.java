package kr.co.nurilife.ccs.ws.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.ws.service.WsSkillGroupService;
import kr.co.nurilife.ccs.ws.service.WsSkillGroupVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import kr.co.nurilife.common.flow.BizRuleException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

import kr.co.nurilife.ccs.ws.service.WsSkillGroupFlow;
import kr.co.nurilife.ccs.ws.service.WsSkillGroupValidator;

/**
 * @Class Name : WsSkillGroupServiceImpl.java
 * @Description : 스킬그룹 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.24     임재현         최초생성
 * @ 2015.06.18     정수진         CSR-2015-0558 페이징 오류 수정
 * @ 2015.11.17     신미경         CSR-2015-0143 정렬순서 변경
 * @ 2018.03.28     신미경         CSR-2018-0646 권한 체크 추가
 * @ 2020.10.13     서준호         CSR-2020-0232 상품 개정 반영
 *
 * @author 누리생명 콜센터시스템 개발팀 (임재현)
 * @since 2013.09.24
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("wsSkillGroupService")
public class WsSkillGroupServiceImpl extends EgovAbstractServiceImpl implements WsSkillGroupService {

	private static final Logger LOGGER = LoggerFactory.getLogger(WsSkillGroupServiceImpl.class);

	/** WsSkillGroupDAO */
	@Resource(name = "wsSkillGroupDAO")
	private WsSkillGroupDAO wsSkillGroupDAO;

	@Resource(name = "wsSkillGroupProcMapper")
	private WsSkillGroupProcMapper wsSkillGroupProcMapper;

	/**
	 * 스킬그룹을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 WsSkillGroupVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertWsSkillGroup(WsSkillGroupVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());
		// 상태는 화면에서 받지 않고 항상 최초 상태로 시작한다
		vo.setStatCd(WsSkillGroupFlow.INIT);
		vo.setProcUserId(vo.getRegId());
		WsSkillGroupValidator.check(vo);
		wsSkillGroupDAO.insertWsSkillGroup(vo);
		return vo.getSkillNo();
	}

	/**
	 * 스킬그룹을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 WsSkillGroupVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateWsSkillGroup(WsSkillGroupVO vo) throws Exception {
		WsSkillGroupVO saved = lock(vo);
		if (!WsSkillGroupFlow.isEditable(saved.getStatCd())) {
			throw new BizRuleException(WsSkillGroupFlow.RULE.stateName(saved.getStatCd()) + " 상태에서는 수정할 수 없습니다.");
		}
		WsSkillGroupValidator.check(vo);
		wsSkillGroupDAO.updateWsSkillGroup(vo);
	}

	/**
	 * 스킬그룹을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 WsSkillGroupVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteWsSkillGroup(WsSkillGroupVO vo) throws Exception {
		WsSkillGroupVO saved = lock(vo);
		if (!WsSkillGroupFlow.INIT.equals(saved.getStatCd())) {
			throw new BizRuleException("처리가 시작된 건은 삭제할 수 없습니다. 상태: " + WsSkillGroupFlow.RULE.stateName(saved.getStatCd()));
		}
		wsSkillGroupDAO.deleteWsSkillGroup(vo);
	}

	/**
	 * 스킬그룹을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 WsSkillGroupVO
	 * @return 조회한 스킬그룹
	 * @exception Exception
	 */
	@Override
	public WsSkillGroupVO selectWsSkillGroup(WsSkillGroupVO vo) throws Exception {
		WsSkillGroupVO resultVO = wsSkillGroupDAO.selectWsSkillGroup(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 스킬그룹 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 스킬그룹 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectWsSkillGroupList(CmmDefaultVO searchVO) throws Exception {
		return wsSkillGroupDAO.selectWsSkillGroupList(searchVO);
	}

	/**
	 * 스킬그룹 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 스킬그룹 총 갯수
	 * @exception
	 */
	@Override
	public int selectWsSkillGroupListTotCnt(CmmDefaultVO searchVO) {
		return wsSkillGroupDAO.selectWsSkillGroupListTotCnt(searchVO);
	}

	/** 수정/삭제하는 동안 다른 사용자가 상태를 바꾸지 못하게 행을 잠근다. */
	private WsSkillGroupVO lock(WsSkillGroupVO vo) throws Exception {
		WsSkillGroupVO saved = wsSkillGroupProcMapper.selectForUpdate(vo.getSkillNo());
		if (saved == null) {
			throw processException("info.nodata.msg");
		}
		return saved;
	}

}
