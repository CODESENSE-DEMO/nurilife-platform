package kr.co.nurilife.sfa.pf.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.pf.service.PfTargetService;
import kr.co.nurilife.sfa.pf.service.PfTargetVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import kr.co.nurilife.common.flow.BizRuleException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

import kr.co.nurilife.sfa.pf.service.PfTargetFlow;
import kr.co.nurilife.sfa.pf.service.PfTargetValidator;

/**
 * @Class Name : PfTargetServiceImpl.java
 * @Description : 영업목표 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.18     조은비         최초생성
 * @ 2016.12.04     임재현         CSR-2016-0227 개인정보 마스킹 적용
 * @ 2019.05.24     박지영         CSR-2019-0718 예외처리 보완
 * @ 2021.04.09     조은비         CSR-2021-0674 검색조건 기본값 변경
 * @ 2022.08.21     신미경         CSR-2022-0304 신규 상품 대응
 *
 * @author 누리생명 영업지원시스템 개발팀 (조은비)
 * @since 2015.07.18
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("pfTargetService")
public class PfTargetServiceImpl extends EgovAbstractServiceImpl implements PfTargetService {

	private static final Logger LOGGER = LoggerFactory.getLogger(PfTargetServiceImpl.class);

	/** PfTargetMapper */
	@Resource(name = "pfTargetMapper")
	private PfTargetMapper pfTargetMapper;

	@Resource(name = "pfTargetProcMapper")
	private PfTargetProcMapper pfTargetProcMapper;

	/**
	 * 영업목표을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 PfTargetVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registPfTarget(PfTargetVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());
		// 상태는 화면에서 받지 않고 항상 최초 상태로 시작한다
		vo.setStatCd(PfTargetFlow.INIT);
		vo.setProcUserId(vo.getRegId());
		PfTargetValidator.check(vo);
		pfTargetMapper.registPfTarget(vo);
		return vo.getTargetNo();
	}

	/**
	 * 영업목표을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 PfTargetVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyPfTarget(PfTargetVO vo) throws Exception {
		PfTargetVO saved = lock(vo);
		if (!PfTargetFlow.isEditable(saved.getStatCd())) {
			throw new BizRuleException(PfTargetFlow.RULE.stateName(saved.getStatCd()) + " 상태에서는 수정할 수 없습니다.");
		}
		PfTargetValidator.check(vo);
		pfTargetMapper.modifyPfTarget(vo);
	}

	/**
	 * 영업목표을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 PfTargetVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removePfTarget(PfTargetVO vo) throws Exception {
		PfTargetVO saved = lock(vo);
		if (!PfTargetFlow.INIT.equals(saved.getStatCd())) {
			throw new BizRuleException("처리가 시작된 건은 삭제할 수 없습니다. 상태: " + PfTargetFlow.RULE.stateName(saved.getStatCd()));
		}
		pfTargetMapper.removePfTarget(vo);
	}

	/**
	 * 영업목표을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PfTargetVO
	 * @return 조회한 영업목표
	 * @exception Exception
	 */
	@Override
	public PfTargetVO retrievePfTarget(PfTargetVO vo) throws Exception {
		PfTargetVO resultVO = pfTargetMapper.retrievePfTarget(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 영업목표 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 영업목표 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrievePfTargetList(CmmDefaultVO searchVO) throws Exception {
		return pfTargetMapper.retrievePfTargetList(searchVO);
	}

	/**
	 * 영업목표 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 영업목표 총 갯수
	 * @exception
	 */
	@Override
	public int retrievePfTargetListCnt(CmmDefaultVO searchVO) {
		return pfTargetMapper.retrievePfTargetListCnt(searchVO);
	}

	/** 수정/삭제하는 동안 다른 사용자가 상태를 바꾸지 못하게 행을 잠근다. */
	private PfTargetVO lock(PfTargetVO vo) throws Exception {
		PfTargetVO saved = pfTargetProcMapper.selectForUpdate(vo.getTargetNo());
		if (saved == null) {
			throw processException("info.nodata.msg");
		}
		return saved;
	}

}
