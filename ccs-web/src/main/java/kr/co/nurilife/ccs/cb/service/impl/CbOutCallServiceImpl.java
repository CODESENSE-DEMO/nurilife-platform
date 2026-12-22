package kr.co.nurilife.ccs.cb.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.cb.service.CbOutCallService;
import kr.co.nurilife.ccs.cb.service.CbOutCallVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import kr.co.nurilife.common.flow.BizRuleException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

import kr.co.nurilife.ccs.cb.service.CbOutCallFlow;
import kr.co.nurilife.ccs.cb.service.CbOutCallValidator;

/**
 * @Class Name : CbOutCallServiceImpl.java
 * @Description : 아웃바운드콜 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.26     이정민         최초생성
 * @ 2020.12.14     이정민         CSR-2020-0750 금감원 지적사항 반영
 *
 * @author 누리생명 콜센터시스템 개발팀 (이정민)
 * @since 2013.09.26
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("cbOutCallService")
public class CbOutCallServiceImpl extends EgovAbstractServiceImpl implements CbOutCallService {

	private static final Logger LOGGER = LoggerFactory.getLogger(CbOutCallServiceImpl.class);

	/** CbOutCallDAO */
	@Resource(name = "cbOutCallDAO")
	private CbOutCallDAO cbOutCallDAO;

	@Resource(name = "cbOutCallProcMapper")
	private CbOutCallProcMapper cbOutCallProcMapper;

	/**
	 * 아웃바운드콜을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CbOutCallVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertCbOutCall(CbOutCallVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());
		// 상태는 화면에서 받지 않고 항상 최초 상태로 시작한다
		vo.setStatCd(CbOutCallFlow.INIT);
		vo.setProcUserId(vo.getRegId());
		CbOutCallValidator.check(vo);
		cbOutCallDAO.insertCbOutCall(vo);
		return vo.getOutCallNo();
	}

	/**
	 * 아웃바운드콜을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CbOutCallVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateCbOutCall(CbOutCallVO vo) throws Exception {
		CbOutCallVO saved = lock(vo);
		if (!CbOutCallFlow.isEditable(saved.getStatCd())) {
			throw new BizRuleException(CbOutCallFlow.RULE.stateName(saved.getStatCd()) + " 상태에서는 수정할 수 없습니다.");
		}
		CbOutCallValidator.check(vo);
		cbOutCallDAO.updateCbOutCall(vo);
	}

	/**
	 * 아웃바운드콜을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CbOutCallVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteCbOutCall(CbOutCallVO vo) throws Exception {
		CbOutCallVO saved = lock(vo);
		if (!CbOutCallFlow.INIT.equals(saved.getStatCd())) {
			throw new BizRuleException("처리가 시작된 건은 삭제할 수 없습니다. 상태: " + CbOutCallFlow.RULE.stateName(saved.getStatCd()));
		}
		cbOutCallDAO.deleteCbOutCall(vo);
	}

	/**
	 * 아웃바운드콜을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CbOutCallVO
	 * @return 조회한 아웃바운드콜
	 * @exception Exception
	 */
	@Override
	public CbOutCallVO selectCbOutCall(CbOutCallVO vo) throws Exception {
		CbOutCallVO resultVO = cbOutCallDAO.selectCbOutCall(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 아웃바운드콜 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 아웃바운드콜 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectCbOutCallList(CmmDefaultVO searchVO) throws Exception {
		return cbOutCallDAO.selectCbOutCallList(searchVO);
	}

	/**
	 * 아웃바운드콜 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 아웃바운드콜 총 갯수
	 * @exception
	 */
	@Override
	public int selectCbOutCallListTotCnt(CmmDefaultVO searchVO) {
		return cbOutCallDAO.selectCbOutCallListTotCnt(searchVO);
	}

	/** 수정/삭제하는 동안 다른 사용자가 상태를 바꾸지 못하게 행을 잠근다. */
	private CbOutCallVO lock(CbOutCallVO vo) throws Exception {
		CbOutCallVO saved = cbOutCallProcMapper.selectForUpdate(vo.getOutCallNo());
		if (saved == null) {
			throw processException("info.nodata.msg");
		}
		return saved;
	}

}
