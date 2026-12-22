package kr.co.nurilife.ccs.ws.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.ws.service.WsForecastService;
import kr.co.nurilife.ccs.ws.service.WsForecastVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import kr.co.nurilife.common.flow.BizRuleException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

import kr.co.nurilife.ccs.ws.service.WsForecastFlow;
import kr.co.nurilife.ccs.ws.service.WsForecastValidator;

/**
 * @Class Name : WsForecastServiceImpl.java
 * @Description : 콜예측 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.17     김성훈         최초생성
 * @ 2017.02.27     조은비         CSR-2017-0493 검색조건 기본값 변경
 * @ 2018.11.12     최동욱         CSR-2018-0406 불필요 로그 정리
 * @ 2022.04.13     이정민         CSR-2022-0454 검색조건 기본값 변경
 * @ 2024.03.15     윤태식         CSR-2024-0214 상품 개정 반영
 *
 * @author 누리생명 콜센터시스템 개발팀 (김성훈)
 * @since 2013.09.17
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("wsForecastService")
public class WsForecastServiceImpl extends EgovAbstractServiceImpl implements WsForecastService {

	private static final Logger LOGGER = LoggerFactory.getLogger(WsForecastServiceImpl.class);

	/** WsForecastDAO */
	@Resource(name = "wsForecastDAO")
	private WsForecastDAO wsForecastDAO;

	@Resource(name = "wsForecastProcMapper")
	private WsForecastProcMapper wsForecastProcMapper;

	/**
	 * 콜예측을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 WsForecastVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertWsForecast(WsForecastVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());
		// 상태는 화면에서 받지 않고 항상 최초 상태로 시작한다
		vo.setStatCd(WsForecastFlow.INIT);
		vo.setProcUserId(vo.getRegId());
		WsForecastValidator.check(vo);
		wsForecastDAO.insertWsForecast(vo);
		return vo.getForecastNo();
	}

	/**
	 * 콜예측을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 WsForecastVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateWsForecast(WsForecastVO vo) throws Exception {
		WsForecastVO saved = lock(vo);
		if (!WsForecastFlow.isEditable(saved.getStatCd())) {
			throw new BizRuleException(WsForecastFlow.RULE.stateName(saved.getStatCd()) + " 상태에서는 수정할 수 없습니다.");
		}
		WsForecastValidator.check(vo);
		wsForecastDAO.updateWsForecast(vo);
	}

	/**
	 * 콜예측을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 WsForecastVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteWsForecast(WsForecastVO vo) throws Exception {
		WsForecastVO saved = lock(vo);
		if (!WsForecastFlow.INIT.equals(saved.getStatCd())) {
			throw new BizRuleException("처리가 시작된 건은 삭제할 수 없습니다. 상태: " + WsForecastFlow.RULE.stateName(saved.getStatCd()));
		}
		wsForecastDAO.deleteWsForecast(vo);
	}

	/**
	 * 콜예측을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 WsForecastVO
	 * @return 조회한 콜예측
	 * @exception Exception
	 */
	@Override
	public WsForecastVO selectWsForecast(WsForecastVO vo) throws Exception {
		WsForecastVO resultVO = wsForecastDAO.selectWsForecast(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 콜예측 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 콜예측 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectWsForecastList(CmmDefaultVO searchVO) throws Exception {
		return wsForecastDAO.selectWsForecastList(searchVO);
	}

	/**
	 * 콜예측 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 콜예측 총 갯수
	 * @exception
	 */
	@Override
	public int selectWsForecastListTotCnt(CmmDefaultVO searchVO) {
		return wsForecastDAO.selectWsForecastListTotCnt(searchVO);
	}

	/** 수정/삭제하는 동안 다른 사용자가 상태를 바꾸지 못하게 행을 잠근다. */
	private WsForecastVO lock(WsForecastVO vo) throws Exception {
		WsForecastVO saved = wsForecastProcMapper.selectForUpdate(vo.getForecastNo());
		if (saved == null) {
			throw processException("info.nodata.msg");
		}
		return saved;
	}

}
