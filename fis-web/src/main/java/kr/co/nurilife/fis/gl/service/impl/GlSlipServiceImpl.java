package kr.co.nurilife.fis.gl.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.fis.gl.service.GlSlipService;
import kr.co.nurilife.fis.gl.service.GlSlipVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import kr.co.nurilife.common.flow.BizRuleException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

import kr.co.nurilife.fis.gl.service.GlSlipFlow;
import kr.co.nurilife.fis.gl.service.GlSlipValidator;

/**
 * @Class Name : GlSlipServiceImpl.java
 * @Description : 회계전표 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.14     한승우         최초생성
 * @ 2017.11.28     임재현         CSR-2017-0424 상품 개정 반영
 *
 * @author 누리생명 회계·결산시스템 개발팀 (한승우)
 * @since 2012.04.14
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("glSlipService")
public class GlSlipServiceImpl extends EgovAbstractServiceImpl implements GlSlipService {

	private static final Logger LOGGER = LoggerFactory.getLogger(GlSlipServiceImpl.class);

	/** GlSlipDAO */
	@Resource(name = "glSlipDAO")
	private GlSlipDAO glSlipDAO;

	@Resource(name = "glSlipProcMapper")
	private GlSlipProcMapper glSlipProcMapper;

	/**
	 * 회계전표을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 GlSlipVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertGlSlip(GlSlipVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());
		// 상태는 화면에서 받지 않고 항상 최초 상태로 시작한다
		vo.setStatCd(GlSlipFlow.INIT);
		vo.setProcUserId(vo.getRegId());
		GlSlipValidator.check(vo);
		glSlipDAO.insertGlSlip(vo);
		return vo.getSlipNo();
	}

	/**
	 * 회계전표을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 GlSlipVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateGlSlip(GlSlipVO vo) throws Exception {
		GlSlipVO saved = lock(vo);
		if (!GlSlipFlow.isEditable(saved.getStatCd())) {
			throw new BizRuleException(GlSlipFlow.RULE.stateName(saved.getStatCd()) + " 상태에서는 수정할 수 없습니다.");
		}
		GlSlipValidator.check(vo);
		glSlipDAO.updateGlSlip(vo);
	}

	/**
	 * 회계전표을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 GlSlipVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteGlSlip(GlSlipVO vo) throws Exception {
		GlSlipVO saved = lock(vo);
		if (!GlSlipFlow.INIT.equals(saved.getStatCd())) {
			throw new BizRuleException("처리가 시작된 건은 삭제할 수 없습니다. 상태: " + GlSlipFlow.RULE.stateName(saved.getStatCd()));
		}
		glSlipDAO.deleteGlSlip(vo);
	}

	/**
	 * 회계전표을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 GlSlipVO
	 * @return 조회한 회계전표
	 * @exception Exception
	 */
	@Override
	public GlSlipVO selectGlSlip(GlSlipVO vo) throws Exception {
		GlSlipVO resultVO = glSlipDAO.selectGlSlip(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 회계전표 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 회계전표 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectGlSlipList(CmmDefaultVO searchVO) throws Exception {
		return glSlipDAO.selectGlSlipList(searchVO);
	}

	/**
	 * 회계전표 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 회계전표 총 갯수
	 * @exception
	 */
	@Override
	public int selectGlSlipListTotCnt(CmmDefaultVO searchVO) {
		return glSlipDAO.selectGlSlipListTotCnt(searchVO);
	}

	/** 수정/삭제하는 동안 다른 사용자가 상태를 바꾸지 못하게 행을 잠근다. */
	private GlSlipVO lock(GlSlipVO vo) throws Exception {
		GlSlipVO saved = glSlipProcMapper.selectForUpdate(vo.getSlipNo());
		if (saved == null) {
			throw processException("info.nodata.msg");
		}
		return saved;
	}

}
