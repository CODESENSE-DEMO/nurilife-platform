package kr.co.nurilife.ccs.ws.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.ws.service.WsForecastDaySumService;
import kr.co.nurilife.ccs.ws.service.WsForecastDaySumVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : WsForecastDaySumServiceImpl.java
 * @Description : 콜예측 일집계 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.09     오지은         최초생성
 * @ 2015.11.12     김성훈         CSR-2015-0499 컬럼 추가에 따른 수정
 * @ 2018.08.10     오지은         CSR-2018-0097 금감원 지적사항 반영
 * @ 2021.06.14     윤태식         CSR-2021-0681 금감원 지적사항 반영
 *
 * @author 누리생명 콜센터시스템 개발팀 (오지은)
 * @since 2013.09.09
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("wsForecastDaySumService")
public class WsForecastDaySumServiceImpl extends EgovAbstractServiceImpl implements WsForecastDaySumService {

	private static final Logger LOGGER = LoggerFactory.getLogger(WsForecastDaySumServiceImpl.class);

	/** WsForecastDaySumDAO */
	@Resource(name = "wsForecastDaySumDAO")
	private WsForecastDaySumDAO wsForecastDaySumDAO;

	/**
	 * 콜예측 일집계을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 WsForecastDaySumVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertWsForecastDaySum(WsForecastDaySumVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		wsForecastDaySumDAO.insertWsForecastDaySum(vo);
		return vo.getSumDt();
	}

	/**
	 * 콜예측 일집계을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 WsForecastDaySumVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateWsForecastDaySum(WsForecastDaySumVO vo) throws Exception {
		wsForecastDaySumDAO.updateWsForecastDaySum(vo);
	}

	/**
	 * 콜예측 일집계을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 WsForecastDaySumVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteWsForecastDaySum(WsForecastDaySumVO vo) throws Exception {
		wsForecastDaySumDAO.deleteWsForecastDaySum(vo);
	}

	/**
	 * 콜예측 일집계을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 WsForecastDaySumVO
	 * @return 조회한 콜예측 일집계
	 * @exception Exception
	 */
	@Override
	public WsForecastDaySumVO selectWsForecastDaySum(WsForecastDaySumVO vo) throws Exception {
		WsForecastDaySumVO resultVO = wsForecastDaySumDAO.selectWsForecastDaySum(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 콜예측 일집계 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 콜예측 일집계 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectWsForecastDaySumList(CmmDefaultVO searchVO) throws Exception {
		return wsForecastDaySumDAO.selectWsForecastDaySumList(searchVO);
	}

	/**
	 * 콜예측 일집계 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 콜예측 일집계 총 갯수
	 * @exception
	 */
	@Override
	public int selectWsForecastDaySumListTotCnt(CmmDefaultVO searchVO) {
		return wsForecastDaySumDAO.selectWsForecastDaySumListTotCnt(searchVO);
	}

}
