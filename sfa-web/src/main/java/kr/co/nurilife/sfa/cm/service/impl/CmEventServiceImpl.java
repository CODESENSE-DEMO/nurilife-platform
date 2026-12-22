package kr.co.nurilife.sfa.cm.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.cm.service.CmEventService;
import kr.co.nurilife.sfa.cm.service.CmEventVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import kr.co.nurilife.common.flow.BizRuleException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

import kr.co.nurilife.sfa.cm.service.CmEventFlow;
import kr.co.nurilife.sfa.cm.service.CmEventValidator;

/**
 * @Class Name : CmEventServiceImpl.java
 * @Description : 고객이벤트 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.11     한승우         최초생성
 * @ 2016.03.26     황보람         CSR-2016-0692 예외처리 보완
 * @ 2016.04.28     강민호         CSR-2016-0825 신규 상품 대응
 * @ 2020.12.20     이정민         CSR-2020-0435 화면 항목 변경
 *
 * @author 누리생명 영업지원시스템 개발팀 (한승우)
 * @since 2015.07.11
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("cmEventService")
public class CmEventServiceImpl extends EgovAbstractServiceImpl implements CmEventService {

	private static final Logger LOGGER = LoggerFactory.getLogger(CmEventServiceImpl.class);

	/** CmEventMapper */
	@Resource(name = "cmEventMapper")
	private CmEventMapper cmEventMapper;

	@Resource(name = "cmEventProcMapper")
	private CmEventProcMapper cmEventProcMapper;

	/**
	 * 고객이벤트을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CmEventVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registCmEvent(CmEventVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());
		// 상태는 화면에서 받지 않고 항상 최초 상태로 시작한다
		vo.setStatCd(CmEventFlow.INIT);
		vo.setProcUserId(vo.getRegId());
		CmEventValidator.check(vo);
		cmEventMapper.registCmEvent(vo);
		return vo.getEventNo();
	}

	/**
	 * 고객이벤트을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CmEventVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyCmEvent(CmEventVO vo) throws Exception {
		CmEventVO saved = lock(vo);
		if (!CmEventFlow.isEditable(saved.getStatCd())) {
			throw new BizRuleException(CmEventFlow.RULE.stateName(saved.getStatCd()) + " 상태에서는 수정할 수 없습니다.");
		}
		CmEventValidator.check(vo);
		cmEventMapper.modifyCmEvent(vo);
	}

	/**
	 * 고객이벤트을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CmEventVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeCmEvent(CmEventVO vo) throws Exception {
		CmEventVO saved = lock(vo);
		if (!CmEventFlow.INIT.equals(saved.getStatCd())) {
			throw new BizRuleException("처리가 시작된 건은 삭제할 수 없습니다. 상태: " + CmEventFlow.RULE.stateName(saved.getStatCd()));
		}
		cmEventMapper.removeCmEvent(vo);
	}

	/**
	 * 고객이벤트을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CmEventVO
	 * @return 조회한 고객이벤트
	 * @exception Exception
	 */
	@Override
	public CmEventVO retrieveCmEvent(CmEventVO vo) throws Exception {
		CmEventVO resultVO = cmEventMapper.retrieveCmEvent(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 고객이벤트 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 고객이벤트 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveCmEventList(CmmDefaultVO searchVO) throws Exception {
		return cmEventMapper.retrieveCmEventList(searchVO);
	}

	/**
	 * 고객이벤트 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 고객이벤트 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveCmEventListCnt(CmmDefaultVO searchVO) {
		return cmEventMapper.retrieveCmEventListCnt(searchVO);
	}

	/** 수정/삭제하는 동안 다른 사용자가 상태를 바꾸지 못하게 행을 잠근다. */
	private CmEventVO lock(CmEventVO vo) throws Exception {
		CmEventVO saved = cmEventProcMapper.selectForUpdate(vo.getEventNo());
		if (saved == null) {
			throw processException("info.nodata.msg");
		}
		return saved;
	}

}
