package kr.co.nurilife.ccs.ct.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.ct.service.CtJobRequestService;
import kr.co.nurilife.ccs.ct.service.CtJobRequestVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import kr.co.nurilife.common.flow.BizRuleException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

import kr.co.nurilife.ccs.ct.service.CtJobRequestFlow;
import kr.co.nurilife.ccs.ct.service.CtJobRequestValidator;

/**
 * @Class Name : CtJobRequestServiceImpl.java
 * @Description : 업무의뢰 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.02     한승우         최초생성
 *
 * @author 누리생명 콜센터시스템 개발팀 (한승우)
 * @since 2013.09.02
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("ctJobRequestService")
public class CtJobRequestServiceImpl extends EgovAbstractServiceImpl implements CtJobRequestService {

	private static final Logger LOGGER = LoggerFactory.getLogger(CtJobRequestServiceImpl.class);

	/** CtJobRequestDAO */
	@Resource(name = "ctJobRequestDAO")
	private CtJobRequestDAO ctJobRequestDAO;

	@Resource(name = "ctJobRequestProcMapper")
	private CtJobRequestProcMapper ctJobRequestProcMapper;

	/**
	 * 업무의뢰을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CtJobRequestVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertCtJobRequest(CtJobRequestVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());
		// 상태는 화면에서 받지 않고 항상 최초 상태로 시작한다
		vo.setStatCd(CtJobRequestFlow.INIT);
		vo.setProcUserId(vo.getRegId());
		CtJobRequestValidator.check(vo);
		ctJobRequestDAO.insertCtJobRequest(vo);
		return vo.getJobReqNo();
	}

	/**
	 * 업무의뢰을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CtJobRequestVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateCtJobRequest(CtJobRequestVO vo) throws Exception {
		CtJobRequestVO saved = lock(vo);
		if (!CtJobRequestFlow.isEditable(saved.getStatCd())) {
			throw new BizRuleException(CtJobRequestFlow.RULE.stateName(saved.getStatCd()) + " 상태에서는 수정할 수 없습니다.");
		}
		CtJobRequestValidator.check(vo);
		ctJobRequestDAO.updateCtJobRequest(vo);
	}

	/**
	 * 업무의뢰을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CtJobRequestVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteCtJobRequest(CtJobRequestVO vo) throws Exception {
		CtJobRequestVO saved = lock(vo);
		if (!CtJobRequestFlow.INIT.equals(saved.getStatCd())) {
			throw new BizRuleException("처리가 시작된 건은 삭제할 수 없습니다. 상태: " + CtJobRequestFlow.RULE.stateName(saved.getStatCd()));
		}
		ctJobRequestDAO.deleteCtJobRequest(vo);
	}

	/**
	 * 업무의뢰을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CtJobRequestVO
	 * @return 조회한 업무의뢰
	 * @exception Exception
	 */
	@Override
	public CtJobRequestVO selectCtJobRequest(CtJobRequestVO vo) throws Exception {
		CtJobRequestVO resultVO = ctJobRequestDAO.selectCtJobRequest(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 업무의뢰 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 업무의뢰 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectCtJobRequestList(CmmDefaultVO searchVO) throws Exception {
		return ctJobRequestDAO.selectCtJobRequestList(searchVO);
	}

	/**
	 * 업무의뢰 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 업무의뢰 총 갯수
	 * @exception
	 */
	@Override
	public int selectCtJobRequestListTotCnt(CmmDefaultVO searchVO) {
		return ctJobRequestDAO.selectCtJobRequestListTotCnt(searchVO);
	}

	/** 수정/삭제하는 동안 다른 사용자가 상태를 바꾸지 못하게 행을 잠근다. */
	private CtJobRequestVO lock(CtJobRequestVO vo) throws Exception {
		CtJobRequestVO saved = ctJobRequestProcMapper.selectForUpdate(vo.getJobReqNo());
		if (saved == null) {
			throw processException("info.nodata.msg");
		}
		return saved;
	}

}
