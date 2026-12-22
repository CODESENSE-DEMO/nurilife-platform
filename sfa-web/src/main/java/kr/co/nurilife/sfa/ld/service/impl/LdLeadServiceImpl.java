package kr.co.nurilife.sfa.ld.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.ld.service.LdLeadService;
import kr.co.nurilife.sfa.ld.service.LdLeadVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import kr.co.nurilife.common.flow.BizRuleException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

import kr.co.nurilife.sfa.ld.service.LdLeadFlow;
import kr.co.nurilife.sfa.ld.service.LdLeadValidator;

/**
 * @Class Name : LdLeadServiceImpl.java
 * @Description : 가망고객 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.05     정수진         최초생성
 *
 * @author 누리생명 영업지원시스템 개발팀 (정수진)
 * @since 2015.07.05
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("ldLeadService")
public class LdLeadServiceImpl extends EgovAbstractServiceImpl implements LdLeadService {

	private static final Logger LOGGER = LoggerFactory.getLogger(LdLeadServiceImpl.class);

	/** LdLeadMapper */
	@Resource(name = "ldLeadMapper")
	private LdLeadMapper ldLeadMapper;

	@Resource(name = "ldLeadProcMapper")
	private LdLeadProcMapper ldLeadProcMapper;

	/**
	 * 가망고객을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 LdLeadVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registLdLead(LdLeadVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());
		// 상태는 화면에서 받지 않고 항상 최초 상태로 시작한다
		vo.setStatCd(LdLeadFlow.INIT);
		vo.setProcUserId(vo.getRegId());
		LdLeadValidator.check(vo);
		ldLeadMapper.registLdLead(vo);
		return vo.getLeadNo();
	}

	/**
	 * 가망고객을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 LdLeadVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyLdLead(LdLeadVO vo) throws Exception {
		LdLeadVO saved = lock(vo);
		if (!LdLeadFlow.isEditable(saved.getStatCd())) {
			throw new BizRuleException(LdLeadFlow.RULE.stateName(saved.getStatCd()) + " 상태에서는 수정할 수 없습니다.");
		}
		LdLeadValidator.check(vo);
		ldLeadMapper.modifyLdLead(vo);
	}

	/**
	 * 가망고객을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 LdLeadVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeLdLead(LdLeadVO vo) throws Exception {
		LdLeadVO saved = lock(vo);
		if (!LdLeadFlow.INIT.equals(saved.getStatCd())) {
			throw new BizRuleException("처리가 시작된 건은 삭제할 수 없습니다. 상태: " + LdLeadFlow.RULE.stateName(saved.getStatCd()));
		}
		ldLeadMapper.removeLdLead(vo);
	}

	/**
	 * 가망고객을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 LdLeadVO
	 * @return 조회한 가망고객
	 * @exception Exception
	 */
	@Override
	public LdLeadVO retrieveLdLead(LdLeadVO vo) throws Exception {
		LdLeadVO resultVO = ldLeadMapper.retrieveLdLead(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 가망고객 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 가망고객 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveLdLeadList(CmmDefaultVO searchVO) throws Exception {
		return ldLeadMapper.retrieveLdLeadList(searchVO);
	}

	/**
	 * 가망고객 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 가망고객 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveLdLeadListCnt(CmmDefaultVO searchVO) {
		return ldLeadMapper.retrieveLdLeadListCnt(searchVO);
	}

	/** 수정/삭제하는 동안 다른 사용자가 상태를 바꾸지 못하게 행을 잠근다. */
	private LdLeadVO lock(LdLeadVO vo) throws Exception {
		LdLeadVO saved = ldLeadProcMapper.selectForUpdate(vo.getLeadNo());
		if (saved == null) {
			throw processException("info.nodata.msg");
		}
		return saved;
	}

}
