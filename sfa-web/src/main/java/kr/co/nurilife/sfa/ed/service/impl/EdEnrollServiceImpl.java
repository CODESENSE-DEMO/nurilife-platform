package kr.co.nurilife.sfa.ed.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.ed.service.EdEnrollService;
import kr.co.nurilife.sfa.ed.service.EdEnrollVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import kr.co.nurilife.common.flow.BizRuleException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

import kr.co.nurilife.sfa.ed.service.EdEnrollFlow;
import kr.co.nurilife.sfa.ed.service.EdEnrollValidator;

/**
 * @Class Name : EdEnrollServiceImpl.java
 * @Description : 수강신청 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.25     김성훈         최초생성
 * @ 2019.07.03     강민호         CSR-2019-0753 상품 개정 반영
 * @ 2020.09.04     이정민         CSR-2020-0766 개인정보 마스킹 적용
 *
 * @author 누리생명 영업지원시스템 개발팀 (김성훈)
 * @since 2015.07.25
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("edEnrollService")
public class EdEnrollServiceImpl extends EgovAbstractServiceImpl implements EdEnrollService {

	private static final Logger LOGGER = LoggerFactory.getLogger(EdEnrollServiceImpl.class);

	/** EdEnrollMapper */
	@Resource(name = "edEnrollMapper")
	private EdEnrollMapper edEnrollMapper;

	@Resource(name = "edEnrollProcMapper")
	private EdEnrollProcMapper edEnrollProcMapper;

	/**
	 * 수강신청을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 EdEnrollVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registEdEnroll(EdEnrollVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());
		// 상태는 화면에서 받지 않고 항상 최초 상태로 시작한다
		vo.setStatCd(EdEnrollFlow.INIT);
		vo.setProcUserId(vo.getRegId());
		EdEnrollValidator.check(vo);
		edEnrollMapper.registEdEnroll(vo);
		return vo.getEnrollNo();
	}

	/**
	 * 수강신청을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 EdEnrollVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyEdEnroll(EdEnrollVO vo) throws Exception {
		EdEnrollVO saved = lock(vo);
		if (!EdEnrollFlow.isEditable(saved.getStatCd())) {
			throw new BizRuleException(EdEnrollFlow.RULE.stateName(saved.getStatCd()) + " 상태에서는 수정할 수 없습니다.");
		}
		EdEnrollValidator.check(vo);
		edEnrollMapper.modifyEdEnroll(vo);
	}

	/**
	 * 수강신청을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 EdEnrollVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeEdEnroll(EdEnrollVO vo) throws Exception {
		EdEnrollVO saved = lock(vo);
		if (!EdEnrollFlow.INIT.equals(saved.getStatCd())) {
			throw new BizRuleException("처리가 시작된 건은 삭제할 수 없습니다. 상태: " + EdEnrollFlow.RULE.stateName(saved.getStatCd()));
		}
		edEnrollMapper.removeEdEnroll(vo);
	}

	/**
	 * 수강신청을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 EdEnrollVO
	 * @return 조회한 수강신청
	 * @exception Exception
	 */
	@Override
	public EdEnrollVO retrieveEdEnroll(EdEnrollVO vo) throws Exception {
		EdEnrollVO resultVO = edEnrollMapper.retrieveEdEnroll(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 수강신청 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 수강신청 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveEdEnrollList(CmmDefaultVO searchVO) throws Exception {
		return edEnrollMapper.retrieveEdEnrollList(searchVO);
	}

	/**
	 * 수강신청 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 수강신청 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveEdEnrollListCnt(CmmDefaultVO searchVO) {
		return edEnrollMapper.retrieveEdEnrollListCnt(searchVO);
	}

	/** 수정/삭제하는 동안 다른 사용자가 상태를 바꾸지 못하게 행을 잠근다. */
	private EdEnrollVO lock(EdEnrollVO vo) throws Exception {
		EdEnrollVO saved = edEnrollProcMapper.selectForUpdate(vo.getEnrollNo());
		if (saved == null) {
			throw processException("info.nodata.msg");
		}
		return saved;
	}

}
