package kr.co.nurilife.ccs.ct.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.ct.service.CtScriptService;
import kr.co.nurilife.ccs.ct.service.CtScriptVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import kr.co.nurilife.common.flow.BizRuleException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

import kr.co.nurilife.ccs.ct.service.CtScriptFlow;
import kr.co.nurilife.ccs.ct.service.CtScriptValidator;

/**
 * @Class Name : CtScriptServiceImpl.java
 * @Description : 상담스크립트 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.21     오지은         최초생성
 * @ 2016.10.18     김성훈         CSR-2016-0169 검색조건 기본값 변경
 * @ 2021.07.15     박지영         CSR-2021-0838 상품 개정 반영
 * @ 2022.01.08     오지은         CSR-2022-0515 화면 항목 변경
 *
 * @author 누리생명 콜센터시스템 개발팀 (오지은)
 * @since 2013.09.21
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("ctScriptService")
public class CtScriptServiceImpl extends EgovAbstractServiceImpl implements CtScriptService {

	private static final Logger LOGGER = LoggerFactory.getLogger(CtScriptServiceImpl.class);

	/** CtScriptDAO */
	@Resource(name = "ctScriptDAO")
	private CtScriptDAO ctScriptDAO;

	@Resource(name = "ctScriptProcMapper")
	private CtScriptProcMapper ctScriptProcMapper;

	/**
	 * 상담스크립트을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CtScriptVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertCtScript(CtScriptVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());
		// 상태는 화면에서 받지 않고 항상 최초 상태로 시작한다
		vo.setStatCd(CtScriptFlow.INIT);
		vo.setProcUserId(vo.getRegId());
		CtScriptValidator.check(vo);
		ctScriptDAO.insertCtScript(vo);
		return vo.getScriptNo();
	}

	/**
	 * 상담스크립트을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CtScriptVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateCtScript(CtScriptVO vo) throws Exception {
		CtScriptVO saved = lock(vo);
		if (!CtScriptFlow.isEditable(saved.getStatCd())) {
			throw new BizRuleException(CtScriptFlow.RULE.stateName(saved.getStatCd()) + " 상태에서는 수정할 수 없습니다.");
		}
		CtScriptValidator.check(vo);
		ctScriptDAO.updateCtScript(vo);
	}

	/**
	 * 상담스크립트을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CtScriptVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteCtScript(CtScriptVO vo) throws Exception {
		CtScriptVO saved = lock(vo);
		if (!CtScriptFlow.INIT.equals(saved.getStatCd())) {
			throw new BizRuleException("처리가 시작된 건은 삭제할 수 없습니다. 상태: " + CtScriptFlow.RULE.stateName(saved.getStatCd()));
		}
		ctScriptDAO.deleteCtScript(vo);
	}

	/**
	 * 상담스크립트을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CtScriptVO
	 * @return 조회한 상담스크립트
	 * @exception Exception
	 */
	@Override
	public CtScriptVO selectCtScript(CtScriptVO vo) throws Exception {
		CtScriptVO resultVO = ctScriptDAO.selectCtScript(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 상담스크립트 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 상담스크립트 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectCtScriptList(CmmDefaultVO searchVO) throws Exception {
		return ctScriptDAO.selectCtScriptList(searchVO);
	}

	/**
	 * 상담스크립트 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 상담스크립트 총 갯수
	 * @exception
	 */
	@Override
	public int selectCtScriptListTotCnt(CmmDefaultVO searchVO) {
		return ctScriptDAO.selectCtScriptListTotCnt(searchVO);
	}

	/** 수정/삭제하는 동안 다른 사용자가 상태를 바꾸지 못하게 행을 잠근다. */
	private CtScriptVO lock(CtScriptVO vo) throws Exception {
		CtScriptVO saved = ctScriptProcMapper.selectForUpdate(vo.getScriptNo());
		if (saved == null) {
			throw processException("info.nodata.msg");
		}
		return saved;
	}

}
