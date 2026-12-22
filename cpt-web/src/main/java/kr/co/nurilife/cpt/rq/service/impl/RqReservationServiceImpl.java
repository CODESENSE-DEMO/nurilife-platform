package kr.co.nurilife.cpt.rq.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.rq.service.RqReservationService;
import kr.co.nurilife.cpt.rq.service.RqReservationVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import kr.co.nurilife.common.flow.BizRuleException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

import kr.co.nurilife.cpt.rq.service.RqReservationFlow;
import kr.co.nurilife.cpt.rq.service.RqReservationValidator;

/**
 * @Class Name : RqReservationServiceImpl.java
 * @Description : 상담예약 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.08     최동욱         최초생성
 * @ 2021.05.03     박지영         CSR-2021-0892 성능 개선(인덱스 힌트 추가)
 * @ 2022.12.13     윤태식         CSR-2022-0115 조회조건 추가
 * @ 2023.07.18     이정민         CSR-2023-0527 조회조건 추가
 * @ 2024.09.09     박지영         CSR-2024-0802 신규 상품 대응
 *
 * @author 누리생명 고객포털 개발팀 (최동욱)
 * @since 2018.03.08
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("rqReservationService")
public class RqReservationServiceImpl extends EgovAbstractServiceImpl implements RqReservationService {

	private static final Logger LOGGER = LoggerFactory.getLogger(RqReservationServiceImpl.class);

	/** RqReservationMapper */
	@Resource(name = "rqReservationMapper")
	private RqReservationMapper rqReservationMapper;

	@Resource(name = "rqReservationProcMapper")
	private RqReservationProcMapper rqReservationProcMapper;

	/**
	 * 상담예약을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 RqReservationVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registRqReservation(RqReservationVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());
		// 상태는 화면에서 받지 않고 항상 최초 상태로 시작한다
		vo.setStatCd(RqReservationFlow.INIT);
		vo.setProcUserId(vo.getRegId());
		RqReservationValidator.check(vo);
		rqReservationMapper.registRqReservation(vo);
		return vo.getReserveNo();
	}

	/**
	 * 상담예약을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 RqReservationVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyRqReservation(RqReservationVO vo) throws Exception {
		RqReservationVO saved = lock(vo);
		if (!RqReservationFlow.isEditable(saved.getStatCd())) {
			throw new BizRuleException(RqReservationFlow.RULE.stateName(saved.getStatCd()) + " 상태에서는 수정할 수 없습니다.");
		}
		RqReservationValidator.check(vo);
		rqReservationMapper.modifyRqReservation(vo);
	}

	/**
	 * 상담예약을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 RqReservationVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeRqReservation(RqReservationVO vo) throws Exception {
		RqReservationVO saved = lock(vo);
		if (!RqReservationFlow.INIT.equals(saved.getStatCd())) {
			throw new BizRuleException("처리가 시작된 건은 삭제할 수 없습니다. 상태: " + RqReservationFlow.RULE.stateName(saved.getStatCd()));
		}
		rqReservationMapper.removeRqReservation(vo);
	}

	/**
	 * 상담예약을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RqReservationVO
	 * @return 조회한 상담예약
	 * @exception Exception
	 */
	@Override
	public RqReservationVO retrieveRqReservation(RqReservationVO vo) throws Exception {
		RqReservationVO resultVO = rqReservationMapper.retrieveRqReservation(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 상담예약 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 상담예약 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveRqReservationList(CmmDefaultVO searchVO) throws Exception {
		return rqReservationMapper.retrieveRqReservationList(searchVO);
	}

	/**
	 * 상담예약 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 상담예약 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveRqReservationListCnt(CmmDefaultVO searchVO) {
		return rqReservationMapper.retrieveRqReservationListCnt(searchVO);
	}

	/** 수정/삭제하는 동안 다른 사용자가 상태를 바꾸지 못하게 행을 잠근다. */
	private RqReservationVO lock(RqReservationVO vo) throws Exception {
		RqReservationVO saved = rqReservationProcMapper.selectForUpdate(vo.getReserveNo());
		if (saved == null) {
			throw processException("info.nodata.msg");
		}
		return saved;
	}

}
