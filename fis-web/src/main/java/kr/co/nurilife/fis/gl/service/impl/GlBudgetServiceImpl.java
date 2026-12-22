package kr.co.nurilife.fis.gl.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.fis.gl.service.GlBudgetService;
import kr.co.nurilife.fis.gl.service.GlBudgetVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import kr.co.nurilife.common.flow.BizRuleException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

import kr.co.nurilife.fis.gl.service.GlBudgetFlow;
import kr.co.nurilife.fis.gl.service.GlBudgetValidator;

/**
 * @Class Name : GlBudgetServiceImpl.java
 * @Description : 예산 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.28     김성훈         최초생성
 * @ 2015.05.11     신미경         CSR-2015-0266 금감원 지적사항 반영
 * @ 2020.06.25     황보람         CSR-2020-0030 상품 개정 반영
 *
 * @author 누리생명 회계·결산시스템 개발팀 (김성훈)
 * @since 2012.04.28
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("glBudgetService")
public class GlBudgetServiceImpl extends EgovAbstractServiceImpl implements GlBudgetService {

	private static final Logger LOGGER = LoggerFactory.getLogger(GlBudgetServiceImpl.class);

	/** GlBudgetDAO */
	@Resource(name = "glBudgetDAO")
	private GlBudgetDAO glBudgetDAO;

	@Resource(name = "glBudgetProcMapper")
	private GlBudgetProcMapper glBudgetProcMapper;

	/**
	 * 예산을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 GlBudgetVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertGlBudget(GlBudgetVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());
		// 상태는 화면에서 받지 않고 항상 최초 상태로 시작한다
		vo.setStatCd(GlBudgetFlow.INIT);
		vo.setProcUserId(vo.getRegId());
		GlBudgetValidator.check(vo);
		glBudgetDAO.insertGlBudget(vo);
		return vo.getBudgetNo();
	}

	/**
	 * 예산을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 GlBudgetVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateGlBudget(GlBudgetVO vo) throws Exception {
		GlBudgetVO saved = lock(vo);
		if (!GlBudgetFlow.isEditable(saved.getStatCd())) {
			throw new BizRuleException(GlBudgetFlow.RULE.stateName(saved.getStatCd()) + " 상태에서는 수정할 수 없습니다.");
		}
		GlBudgetValidator.check(vo);
		glBudgetDAO.updateGlBudget(vo);
	}

	/**
	 * 예산을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 GlBudgetVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteGlBudget(GlBudgetVO vo) throws Exception {
		GlBudgetVO saved = lock(vo);
		if (!GlBudgetFlow.INIT.equals(saved.getStatCd())) {
			throw new BizRuleException("처리가 시작된 건은 삭제할 수 없습니다. 상태: " + GlBudgetFlow.RULE.stateName(saved.getStatCd()));
		}
		glBudgetDAO.deleteGlBudget(vo);
	}

	/**
	 * 예산을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 GlBudgetVO
	 * @return 조회한 예산
	 * @exception Exception
	 */
	@Override
	public GlBudgetVO selectGlBudget(GlBudgetVO vo) throws Exception {
		GlBudgetVO resultVO = glBudgetDAO.selectGlBudget(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 예산 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 예산 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectGlBudgetList(CmmDefaultVO searchVO) throws Exception {
		return glBudgetDAO.selectGlBudgetList(searchVO);
	}

	/**
	 * 예산 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 예산 총 갯수
	 * @exception
	 */
	@Override
	public int selectGlBudgetListTotCnt(CmmDefaultVO searchVO) {
		return glBudgetDAO.selectGlBudgetListTotCnt(searchVO);
	}

	/** 수정/삭제하는 동안 다른 사용자가 상태를 바꾸지 못하게 행을 잠근다. */
	private GlBudgetVO lock(GlBudgetVO vo) throws Exception {
		GlBudgetVO saved = glBudgetProcMapper.selectForUpdate(vo.getBudgetNo());
		if (saved == null) {
			throw processException("info.nodata.msg");
		}
		return saved;
	}

}
