package kr.co.nurilife.sfa.ac.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.sfa.ac.service.AcVisitService;
import kr.co.nurilife.sfa.ac.service.AcVisitVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import kr.co.nurilife.common.flow.BizRuleException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

import kr.co.nurilife.sfa.ac.service.AcVisitFlow;
import kr.co.nurilife.sfa.ac.service.AcVisitValidator;

/**
 * @Class Name : AcVisitServiceImpl.java
 * @Description : 방문활동 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.22     윤태식         최초생성
 * @ 2018.08.17     정수진         CSR-2018-0391 검색조건 기본값 변경
 * @ 2024.05.18     조은비         CSR-2024-0345 예외처리 보완
 *
 * @author 누리생명 영업지원시스템 개발팀 (윤태식)
 * @since 2015.07.22
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("acVisitService")
public class AcVisitServiceImpl extends EgovAbstractServiceImpl implements AcVisitService {

	private static final Logger LOGGER = LoggerFactory.getLogger(AcVisitServiceImpl.class);

	/** AcVisitMapper */
	@Resource(name = "acVisitMapper")
	private AcVisitMapper acVisitMapper;

	@Resource(name = "acVisitProcMapper")
	private AcVisitProcMapper acVisitProcMapper;

	/**
	 * 방문활동을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 AcVisitVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registAcVisit(AcVisitVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());
		// 상태는 화면에서 받지 않고 항상 최초 상태로 시작한다
		vo.setStatCd(AcVisitFlow.INIT);
		vo.setProcUserId(vo.getRegId());
		AcVisitValidator.check(vo);
		acVisitMapper.registAcVisit(vo);
		return vo.getVisitNo();
	}

	/**
	 * 방문활동을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 AcVisitVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyAcVisit(AcVisitVO vo) throws Exception {
		AcVisitVO saved = lock(vo);
		if (!AcVisitFlow.isEditable(saved.getStatCd())) {
			throw new BizRuleException(AcVisitFlow.RULE.stateName(saved.getStatCd()) + " 상태에서는 수정할 수 없습니다.");
		}
		AcVisitValidator.check(vo);
		acVisitMapper.modifyAcVisit(vo);
	}

	/**
	 * 방문활동을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 AcVisitVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeAcVisit(AcVisitVO vo) throws Exception {
		AcVisitVO saved = lock(vo);
		if (!AcVisitFlow.INIT.equals(saved.getStatCd())) {
			throw new BizRuleException("처리가 시작된 건은 삭제할 수 없습니다. 상태: " + AcVisitFlow.RULE.stateName(saved.getStatCd()));
		}
		acVisitMapper.removeAcVisit(vo);
	}

	/**
	 * 방문활동을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 AcVisitVO
	 * @return 조회한 방문활동
	 * @exception Exception
	 */
	@Override
	public AcVisitVO retrieveAcVisit(AcVisitVO vo) throws Exception {
		AcVisitVO resultVO = acVisitMapper.retrieveAcVisit(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 방문활동 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 방문활동 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveAcVisitList(CmmDefaultVO searchVO) throws Exception {
		return acVisitMapper.retrieveAcVisitList(searchVO);
	}

	/**
	 * 방문활동 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 방문활동 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveAcVisitListCnt(CmmDefaultVO searchVO) {
		return acVisitMapper.retrieveAcVisitListCnt(searchVO);
	}

	/** 수정/삭제하는 동안 다른 사용자가 상태를 바꾸지 못하게 행을 잠근다. */
	private AcVisitVO lock(AcVisitVO vo) throws Exception {
		AcVisitVO saved = acVisitProcMapper.selectForUpdate(vo.getVisitNo());
		if (saved == null) {
			throw processException("info.nodata.msg");
		}
		return saved;
	}

}
