package kr.co.nurilife.dws.kp.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.dws.kp.service.KpPersistencyService;
import kr.co.nurilife.dws.kp.service.KpPersistencyVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import kr.co.nurilife.common.flow.BizRuleException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

import kr.co.nurilife.dws.kp.service.KpPersistencyFlow;
import kr.co.nurilife.dws.kp.service.KpPersistencyValidator;

/**
 * @Class Name : KpPersistencyServiceImpl.java
 * @Description : 유지율지표 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.04     박지영         최초생성
 *
 * @author 누리생명 정보계시스템 개발팀 (박지영)
 * @since 2017.01.04
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("kpPersistencyService")
public class KpPersistencyServiceImpl extends EgovAbstractServiceImpl implements KpPersistencyService {

	private static final Logger LOGGER = LoggerFactory.getLogger(KpPersistencyServiceImpl.class);

	/** KpPersistencyMapper */
	@Resource(name = "kpPersistencyMapper")
	private KpPersistencyMapper kpPersistencyMapper;

	@Resource(name = "kpPersistencyProcMapper")
	private KpPersistencyProcMapper kpPersistencyProcMapper;

	/**
	 * 유지율지표을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 KpPersistencyVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registKpPersistency(KpPersistencyVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());
		// 상태는 화면에서 받지 않고 항상 최초 상태로 시작한다
		vo.setStatCd(KpPersistencyFlow.INIT);
		vo.setProcUserId(vo.getRegId());
		KpPersistencyValidator.check(vo);
		kpPersistencyMapper.registKpPersistency(vo);
		return vo.getPersistNo();
	}

	/**
	 * 유지율지표을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 KpPersistencyVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyKpPersistency(KpPersistencyVO vo) throws Exception {
		KpPersistencyVO saved = lock(vo);
		if (!KpPersistencyFlow.isEditable(saved.getStatCd())) {
			throw new BizRuleException(KpPersistencyFlow.RULE.stateName(saved.getStatCd()) + " 상태에서는 수정할 수 없습니다.");
		}
		KpPersistencyValidator.check(vo);
		kpPersistencyMapper.modifyKpPersistency(vo);
	}

	/**
	 * 유지율지표을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 KpPersistencyVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeKpPersistency(KpPersistencyVO vo) throws Exception {
		KpPersistencyVO saved = lock(vo);
		if (!KpPersistencyFlow.INIT.equals(saved.getStatCd())) {
			throw new BizRuleException("처리가 시작된 건은 삭제할 수 없습니다. 상태: " + KpPersistencyFlow.RULE.stateName(saved.getStatCd()));
		}
		kpPersistencyMapper.removeKpPersistency(vo);
	}

	/**
	 * 유지율지표을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 KpPersistencyVO
	 * @return 조회한 유지율지표
	 * @exception Exception
	 */
	@Override
	public KpPersistencyVO retrieveKpPersistency(KpPersistencyVO vo) throws Exception {
		KpPersistencyVO resultVO = kpPersistencyMapper.retrieveKpPersistency(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 유지율지표 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 유지율지표 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveKpPersistencyList(CmmDefaultVO searchVO) throws Exception {
		return kpPersistencyMapper.retrieveKpPersistencyList(searchVO);
	}

	/**
	 * 유지율지표 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 유지율지표 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveKpPersistencyListCnt(CmmDefaultVO searchVO) {
		return kpPersistencyMapper.retrieveKpPersistencyListCnt(searchVO);
	}

	/** 수정/삭제하는 동안 다른 사용자가 상태를 바꾸지 못하게 행을 잠근다. */
	private KpPersistencyVO lock(KpPersistencyVO vo) throws Exception {
		KpPersistencyVO saved = kpPersistencyProcMapper.selectForUpdate(vo.getPersistNo());
		if (saved == null) {
			throw processException("info.nodata.msg");
		}
		return saved;
	}

}
