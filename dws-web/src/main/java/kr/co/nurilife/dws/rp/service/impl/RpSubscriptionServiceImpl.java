package kr.co.nurilife.dws.rp.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.dws.rp.service.RpSubscriptionService;
import kr.co.nurilife.dws.rp.service.RpSubscriptionVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import kr.co.nurilife.common.flow.BizRuleException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

import kr.co.nurilife.dws.rp.service.RpSubscriptionFlow;
import kr.co.nurilife.dws.rp.service.RpSubscriptionValidator;

/**
 * @Class Name : RpSubscriptionServiceImpl.java
 * @Description : 보고서구독 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.14     최동욱         최초생성
 * @ 2018.10.25     이정민         CSR-2018-0815 성능 개선(인덱스 힌트 추가)
 * @ 2019.05.07     한승우         CSR-2019-0171 페이징 오류 수정
 * @ 2020.08.13     정수진         CSR-2020-0703 권한 체크 추가
 *
 * @author 누리생명 정보계시스템 개발팀 (최동욱)
 * @since 2017.01.14
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("rpSubscriptionService")
public class RpSubscriptionServiceImpl extends EgovAbstractServiceImpl implements RpSubscriptionService {

	private static final Logger LOGGER = LoggerFactory.getLogger(RpSubscriptionServiceImpl.class);

	/** RpSubscriptionMapper */
	@Resource(name = "rpSubscriptionMapper")
	private RpSubscriptionMapper rpSubscriptionMapper;

	@Resource(name = "rpSubscriptionProcMapper")
	private RpSubscriptionProcMapper rpSubscriptionProcMapper;

	/**
	 * 보고서구독을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 RpSubscriptionVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registRpSubscription(RpSubscriptionVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());
		// 상태는 화면에서 받지 않고 항상 최초 상태로 시작한다
		vo.setStatCd(RpSubscriptionFlow.INIT);
		vo.setProcUserId(vo.getRegId());
		RpSubscriptionValidator.check(vo);
		rpSubscriptionMapper.registRpSubscription(vo);
		return vo.getSubscNo();
	}

	/**
	 * 보고서구독을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 RpSubscriptionVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyRpSubscription(RpSubscriptionVO vo) throws Exception {
		RpSubscriptionVO saved = lock(vo);
		if (!RpSubscriptionFlow.isEditable(saved.getStatCd())) {
			throw new BizRuleException(RpSubscriptionFlow.RULE.stateName(saved.getStatCd()) + " 상태에서는 수정할 수 없습니다.");
		}
		RpSubscriptionValidator.check(vo);
		rpSubscriptionMapper.modifyRpSubscription(vo);
	}

	/**
	 * 보고서구독을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 RpSubscriptionVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeRpSubscription(RpSubscriptionVO vo) throws Exception {
		RpSubscriptionVO saved = lock(vo);
		if (!RpSubscriptionFlow.INIT.equals(saved.getStatCd())) {
			throw new BizRuleException("처리가 시작된 건은 삭제할 수 없습니다. 상태: " + RpSubscriptionFlow.RULE.stateName(saved.getStatCd()));
		}
		rpSubscriptionMapper.removeRpSubscription(vo);
	}

	/**
	 * 보고서구독을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RpSubscriptionVO
	 * @return 조회한 보고서구독
	 * @exception Exception
	 */
	@Override
	public RpSubscriptionVO retrieveRpSubscription(RpSubscriptionVO vo) throws Exception {
		RpSubscriptionVO resultVO = rpSubscriptionMapper.retrieveRpSubscription(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 보고서구독 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 보고서구독 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveRpSubscriptionList(CmmDefaultVO searchVO) throws Exception {
		return rpSubscriptionMapper.retrieveRpSubscriptionList(searchVO);
	}

	/**
	 * 보고서구독 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 보고서구독 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveRpSubscriptionListCnt(CmmDefaultVO searchVO) {
		return rpSubscriptionMapper.retrieveRpSubscriptionListCnt(searchVO);
	}

	/** 수정/삭제하는 동안 다른 사용자가 상태를 바꾸지 못하게 행을 잠근다. */
	private RpSubscriptionVO lock(RpSubscriptionVO vo) throws Exception {
		RpSubscriptionVO saved = rpSubscriptionProcMapper.selectForUpdate(vo.getSubscNo());
		if (saved == null) {
			throw processException("info.nodata.msg");
		}
		return saved;
	}

}
