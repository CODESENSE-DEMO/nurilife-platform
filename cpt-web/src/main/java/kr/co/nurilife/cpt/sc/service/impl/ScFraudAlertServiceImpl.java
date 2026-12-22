package kr.co.nurilife.cpt.sc.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.sc.service.ScFraudAlertService;
import kr.co.nurilife.cpt.sc.service.ScFraudAlertVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import kr.co.nurilife.common.flow.BizRuleException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

import kr.co.nurilife.cpt.sc.service.ScFraudAlertFlow;
import kr.co.nurilife.cpt.sc.service.ScFraudAlertValidator;

/**
 * @Class Name : ScFraudAlertServiceImpl.java
 * @Description : 이상거래탐지 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.13     박지영         최초생성
 *
 * @author 누리생명 고객포털 개발팀 (박지영)
 * @since 2018.03.13
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("scFraudAlertService")
public class ScFraudAlertServiceImpl extends EgovAbstractServiceImpl implements ScFraudAlertService {

	private static final Logger LOGGER = LoggerFactory.getLogger(ScFraudAlertServiceImpl.class);

	/** ScFraudAlertMapper */
	@Resource(name = "scFraudAlertMapper")
	private ScFraudAlertMapper scFraudAlertMapper;

	@Resource(name = "scFraudAlertProcMapper")
	private ScFraudAlertProcMapper scFraudAlertProcMapper;

	/**
	 * 이상거래탐지을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 ScFraudAlertVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registScFraudAlert(ScFraudAlertVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());
		// 상태는 화면에서 받지 않고 항상 최초 상태로 시작한다
		vo.setStatCd(ScFraudAlertFlow.INIT);
		vo.setProcUserId(vo.getRegId());
		ScFraudAlertValidator.check(vo);
		scFraudAlertMapper.registScFraudAlert(vo);
		return vo.getAlertNo();
	}

	/**
	 * 이상거래탐지을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 ScFraudAlertVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyScFraudAlert(ScFraudAlertVO vo) throws Exception {
		ScFraudAlertVO saved = lock(vo);
		if (!ScFraudAlertFlow.isEditable(saved.getStatCd())) {
			throw new BizRuleException(ScFraudAlertFlow.RULE.stateName(saved.getStatCd()) + " 상태에서는 수정할 수 없습니다.");
		}
		ScFraudAlertValidator.check(vo);
		scFraudAlertMapper.modifyScFraudAlert(vo);
	}

	/**
	 * 이상거래탐지을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 ScFraudAlertVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeScFraudAlert(ScFraudAlertVO vo) throws Exception {
		ScFraudAlertVO saved = lock(vo);
		if (!ScFraudAlertFlow.INIT.equals(saved.getStatCd())) {
			throw new BizRuleException("처리가 시작된 건은 삭제할 수 없습니다. 상태: " + ScFraudAlertFlow.RULE.stateName(saved.getStatCd()));
		}
		scFraudAlertMapper.removeScFraudAlert(vo);
	}

	/**
	 * 이상거래탐지을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 ScFraudAlertVO
	 * @return 조회한 이상거래탐지
	 * @exception Exception
	 */
	@Override
	public ScFraudAlertVO retrieveScFraudAlert(ScFraudAlertVO vo) throws Exception {
		ScFraudAlertVO resultVO = scFraudAlertMapper.retrieveScFraudAlert(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 이상거래탐지 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 이상거래탐지 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveScFraudAlertList(CmmDefaultVO searchVO) throws Exception {
		return scFraudAlertMapper.retrieveScFraudAlertList(searchVO);
	}

	/**
	 * 이상거래탐지 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 이상거래탐지 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveScFraudAlertListCnt(CmmDefaultVO searchVO) {
		return scFraudAlertMapper.retrieveScFraudAlertListCnt(searchVO);
	}

	/** 수정/삭제하는 동안 다른 사용자가 상태를 바꾸지 못하게 행을 잠근다. */
	private ScFraudAlertVO lock(ScFraudAlertVO vo) throws Exception {
		ScFraudAlertVO saved = scFraudAlertProcMapper.selectForUpdate(vo.getAlertNo());
		if (saved == null) {
			throw processException("info.nodata.msg");
		}
		return saved;
	}

}
