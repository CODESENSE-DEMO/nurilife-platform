package kr.co.nurilife.fis.gl.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.fis.gl.service.GlAccountService;
import kr.co.nurilife.fis.gl.service.GlAccountVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import kr.co.nurilife.common.flow.BizRuleException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

import kr.co.nurilife.fis.gl.service.GlAccountFlow;
import kr.co.nurilife.fis.gl.service.GlAccountValidator;

/**
 * @Class Name : GlAccountServiceImpl.java
 * @Description : 계정과목 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.04     조은비         최초생성
 * @ 2016.02.04     황보람         CSR-2016-0544 컬럼 추가에 따른 수정
 * @ 2016.03.11     박지영         CSR-2016-0499 컬럼 추가에 따른 수정
 * @ 2021.09.02     서준호         CSR-2021-0096 예외처리 보완
 * @ 2024.08.02     서준호         CSR-2024-0746 개인정보 마스킹 적용
 *
 * @author 누리생명 회계·결산시스템 개발팀 (조은비)
 * @since 2012.04.04
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("glAccountService")
public class GlAccountServiceImpl extends EgovAbstractServiceImpl implements GlAccountService {

	private static final Logger LOGGER = LoggerFactory.getLogger(GlAccountServiceImpl.class);

	/** GlAccountDAO */
	@Resource(name = "glAccountDAO")
	private GlAccountDAO glAccountDAO;

	@Resource(name = "glAccountProcMapper")
	private GlAccountProcMapper glAccountProcMapper;

	/**
	 * 계정과목을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 GlAccountVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertGlAccount(GlAccountVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());
		// 상태는 화면에서 받지 않고 항상 최초 상태로 시작한다
		vo.setStatCd(GlAccountFlow.INIT);
		vo.setProcUserId(vo.getRegId());
		GlAccountValidator.check(vo);
		glAccountDAO.insertGlAccount(vo);
		return vo.getAcctCd();
	}

	/**
	 * 계정과목을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 GlAccountVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateGlAccount(GlAccountVO vo) throws Exception {
		GlAccountVO saved = lock(vo);
		if (!GlAccountFlow.isEditable(saved.getStatCd())) {
			throw new BizRuleException(GlAccountFlow.RULE.stateName(saved.getStatCd()) + " 상태에서는 수정할 수 없습니다.");
		}
		GlAccountValidator.check(vo);
		glAccountDAO.updateGlAccount(vo);
	}

	/**
	 * 계정과목을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 GlAccountVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteGlAccount(GlAccountVO vo) throws Exception {
		GlAccountVO saved = lock(vo);
		if (!GlAccountFlow.INIT.equals(saved.getStatCd())) {
			throw new BizRuleException("처리가 시작된 건은 삭제할 수 없습니다. 상태: " + GlAccountFlow.RULE.stateName(saved.getStatCd()));
		}
		glAccountDAO.deleteGlAccount(vo);
	}

	/**
	 * 계정과목을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 GlAccountVO
	 * @return 조회한 계정과목
	 * @exception Exception
	 */
	@Override
	public GlAccountVO selectGlAccount(GlAccountVO vo) throws Exception {
		GlAccountVO resultVO = glAccountDAO.selectGlAccount(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 계정과목 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 계정과목 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectGlAccountList(CmmDefaultVO searchVO) throws Exception {
		return glAccountDAO.selectGlAccountList(searchVO);
	}

	/**
	 * 계정과목 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 계정과목 총 갯수
	 * @exception
	 */
	@Override
	public int selectGlAccountListTotCnt(CmmDefaultVO searchVO) {
		return glAccountDAO.selectGlAccountListTotCnt(searchVO);
	}

	/** 수정/삭제하는 동안 다른 사용자가 상태를 바꾸지 못하게 행을 잠근다. */
	private GlAccountVO lock(GlAccountVO vo) throws Exception {
		GlAccountVO saved = glAccountProcMapper.selectForUpdate(vo.getAcctCd());
		if (saved == null) {
			throw processException("info.nodata.msg");
		}
		return saved;
	}

}
