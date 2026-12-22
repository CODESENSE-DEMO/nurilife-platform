package kr.co.nurilife.ccs.cb.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.cb.service.CbInCallService;
import kr.co.nurilife.ccs.cb.service.CbInCallVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import kr.co.nurilife.common.flow.BizRuleException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

import kr.co.nurilife.ccs.cb.service.CbInCallFlow;
import kr.co.nurilife.ccs.cb.service.CbInCallValidator;

/**
 * @Class Name : CbInCallServiceImpl.java
 * @Description : 인바운드콜 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.11     강민호         최초생성
 * @ 2020.10.19     서준호         CSR-2020-0761 권한 체크 추가
 * @ 2023.12.03     한승우         CSR-2023-0822 조회조건 추가
 *
 * @author 누리생명 콜센터시스템 개발팀 (강민호)
 * @since 2013.09.11
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("cbInCallService")
public class CbInCallServiceImpl extends EgovAbstractServiceImpl implements CbInCallService {

	private static final Logger LOGGER = LoggerFactory.getLogger(CbInCallServiceImpl.class);

	/** CbInCallDAO */
	@Resource(name = "cbInCallDAO")
	private CbInCallDAO cbInCallDAO;

	@Resource(name = "cbInCallProcMapper")
	private CbInCallProcMapper cbInCallProcMapper;

	/**
	 * 인바운드콜을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CbInCallVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertCbInCall(CbInCallVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());
		// 상태는 화면에서 받지 않고 항상 최초 상태로 시작한다
		vo.setStatCd(CbInCallFlow.INIT);
		vo.setProcUserId(vo.getRegId());
		CbInCallValidator.check(vo);
		cbInCallDAO.insertCbInCall(vo);
		return vo.getCallNo();
	}

	/**
	 * 인바운드콜을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CbInCallVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateCbInCall(CbInCallVO vo) throws Exception {
		CbInCallVO saved = lock(vo);
		if (!CbInCallFlow.isEditable(saved.getStatCd())) {
			throw new BizRuleException(CbInCallFlow.RULE.stateName(saved.getStatCd()) + " 상태에서는 수정할 수 없습니다.");
		}
		CbInCallValidator.check(vo);
		cbInCallDAO.updateCbInCall(vo);
	}

	/**
	 * 인바운드콜을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CbInCallVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteCbInCall(CbInCallVO vo) throws Exception {
		CbInCallVO saved = lock(vo);
		if (!CbInCallFlow.INIT.equals(saved.getStatCd())) {
			throw new BizRuleException("처리가 시작된 건은 삭제할 수 없습니다. 상태: " + CbInCallFlow.RULE.stateName(saved.getStatCd()));
		}
		cbInCallDAO.deleteCbInCall(vo);
	}

	/**
	 * 인바운드콜을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CbInCallVO
	 * @return 조회한 인바운드콜
	 * @exception Exception
	 */
	@Override
	public CbInCallVO selectCbInCall(CbInCallVO vo) throws Exception {
		CbInCallVO resultVO = cbInCallDAO.selectCbInCall(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 인바운드콜 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 인바운드콜 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectCbInCallList(CmmDefaultVO searchVO) throws Exception {
		return cbInCallDAO.selectCbInCallList(searchVO);
	}

	/**
	 * 인바운드콜 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 인바운드콜 총 갯수
	 * @exception
	 */
	@Override
	public int selectCbInCallListTotCnt(CmmDefaultVO searchVO) {
		return cbInCallDAO.selectCbInCallListTotCnt(searchVO);
	}

	/** 수정/삭제하는 동안 다른 사용자가 상태를 바꾸지 못하게 행을 잠근다. */
	private CbInCallVO lock(CbInCallVO vo) throws Exception {
		CbInCallVO saved = cbInCallProcMapper.selectForUpdate(vo.getCallNo());
		if (saved == null) {
			throw processException("info.nodata.msg");
		}
		return saved;
	}

}
