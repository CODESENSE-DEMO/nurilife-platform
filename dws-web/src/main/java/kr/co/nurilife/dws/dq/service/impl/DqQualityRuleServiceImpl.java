package kr.co.nurilife.dws.dq.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.dws.dq.service.DqQualityRuleService;
import kr.co.nurilife.dws.dq.service.DqQualityRuleVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import kr.co.nurilife.common.flow.BizRuleException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

import kr.co.nurilife.dws.dq.service.DqQualityRuleFlow;
import kr.co.nurilife.dws.dq.service.DqQualityRuleValidator;

/**
 * @Class Name : DqQualityRuleServiceImpl.java
 * @Description : 품질규칙 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.19     최동욱         최초생성
 * @ 2019.03.20     권혁진         CSR-2019-0092 화면 항목 변경
 * @ 2020.12.17     서준호         CSR-2020-0664 성능 개선(인덱스 힌트 추가)
 * @ 2023.09.05     한승우         CSR-2023-0882 예외처리 보완
 *
 * @author 누리생명 정보계시스템 개발팀 (최동욱)
 * @since 2017.01.19
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("dqQualityRuleService")
public class DqQualityRuleServiceImpl extends EgovAbstractServiceImpl implements DqQualityRuleService {

	private static final Logger LOGGER = LoggerFactory.getLogger(DqQualityRuleServiceImpl.class);

	/** DqQualityRuleMapper */
	@Resource(name = "dqQualityRuleMapper")
	private DqQualityRuleMapper dqQualityRuleMapper;

	@Resource(name = "dqQualityRuleProcMapper")
	private DqQualityRuleProcMapper dqQualityRuleProcMapper;

	/**
	 * 품질규칙을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 DqQualityRuleVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registDqQualityRule(DqQualityRuleVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());
		// 상태는 화면에서 받지 않고 항상 최초 상태로 시작한다
		vo.setStatCd(DqQualityRuleFlow.INIT);
		vo.setProcUserId(vo.getRegId());
		DqQualityRuleValidator.check(vo);
		dqQualityRuleMapper.registDqQualityRule(vo);
		return vo.getDqRuleNo();
	}

	/**
	 * 품질규칙을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 DqQualityRuleVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyDqQualityRule(DqQualityRuleVO vo) throws Exception {
		DqQualityRuleVO saved = lock(vo);
		if (!DqQualityRuleFlow.isEditable(saved.getStatCd())) {
			throw new BizRuleException(DqQualityRuleFlow.RULE.stateName(saved.getStatCd()) + " 상태에서는 수정할 수 없습니다.");
		}
		DqQualityRuleValidator.check(vo);
		dqQualityRuleMapper.modifyDqQualityRule(vo);
	}

	/**
	 * 품질규칙을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 DqQualityRuleVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeDqQualityRule(DqQualityRuleVO vo) throws Exception {
		DqQualityRuleVO saved = lock(vo);
		if (!DqQualityRuleFlow.INIT.equals(saved.getStatCd())) {
			throw new BizRuleException("처리가 시작된 건은 삭제할 수 없습니다. 상태: " + DqQualityRuleFlow.RULE.stateName(saved.getStatCd()));
		}
		dqQualityRuleMapper.removeDqQualityRule(vo);
	}

	/**
	 * 품질규칙을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 DqQualityRuleVO
	 * @return 조회한 품질규칙
	 * @exception Exception
	 */
	@Override
	public DqQualityRuleVO retrieveDqQualityRule(DqQualityRuleVO vo) throws Exception {
		DqQualityRuleVO resultVO = dqQualityRuleMapper.retrieveDqQualityRule(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 품질규칙 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 품질규칙 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveDqQualityRuleList(CmmDefaultVO searchVO) throws Exception {
		return dqQualityRuleMapper.retrieveDqQualityRuleList(searchVO);
	}

	/**
	 * 품질규칙 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 품질규칙 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveDqQualityRuleListCnt(CmmDefaultVO searchVO) {
		return dqQualityRuleMapper.retrieveDqQualityRuleListCnt(searchVO);
	}

	/** 수정/삭제하는 동안 다른 사용자가 상태를 바꾸지 못하게 행을 잠근다. */
	private DqQualityRuleVO lock(DqQualityRuleVO vo) throws Exception {
		DqQualityRuleVO saved = dqQualityRuleProcMapper.selectForUpdate(vo.getDqRuleNo());
		if (saved == null) {
			throw processException("info.nodata.msg");
		}
		return saved;
	}

}
