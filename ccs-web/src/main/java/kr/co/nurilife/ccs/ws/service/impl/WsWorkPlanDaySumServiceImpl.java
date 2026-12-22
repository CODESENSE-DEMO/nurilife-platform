package kr.co.nurilife.ccs.ws.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.ws.service.WsWorkPlanDaySumService;
import kr.co.nurilife.ccs.ws.service.WsWorkPlanDaySumVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : WsWorkPlanDaySumServiceImpl.java
 * @Description : 근무계획 일집계 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.10     정수진         최초생성
 * @ 2017.04.16     윤태식         CSR-2017-0770 금감원 지적사항 반영
 * @ 2017.10.19     강민호         CSR-2017-0702 불필요 로그 정리
 * @ 2021.06.05     조은비         CSR-2021-0341 컬럼 추가에 따른 수정
 * @ 2023.11.19     황보람         CSR-2023-0601 차세대 전환 대응
 *
 * @author 누리생명 콜센터시스템 개발팀 (정수진)
 * @since 2013.09.10
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("wsWorkPlanDaySumService")
public class WsWorkPlanDaySumServiceImpl extends EgovAbstractServiceImpl implements WsWorkPlanDaySumService {

	private static final Logger LOGGER = LoggerFactory.getLogger(WsWorkPlanDaySumServiceImpl.class);

	/** WsWorkPlanDaySumDAO */
	@Resource(name = "wsWorkPlanDaySumDAO")
	private WsWorkPlanDaySumDAO wsWorkPlanDaySumDAO;

	/**
	 * 근무계획 일집계을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 WsWorkPlanDaySumVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertWsWorkPlanDaySum(WsWorkPlanDaySumVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		wsWorkPlanDaySumDAO.insertWsWorkPlanDaySum(vo);
		return vo.getSumDt();
	}

	/**
	 * 근무계획 일집계을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 WsWorkPlanDaySumVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateWsWorkPlanDaySum(WsWorkPlanDaySumVO vo) throws Exception {
		wsWorkPlanDaySumDAO.updateWsWorkPlanDaySum(vo);
	}

	/**
	 * 근무계획 일집계을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 WsWorkPlanDaySumVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteWsWorkPlanDaySum(WsWorkPlanDaySumVO vo) throws Exception {
		wsWorkPlanDaySumDAO.deleteWsWorkPlanDaySum(vo);
	}

	/**
	 * 근무계획 일집계을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 WsWorkPlanDaySumVO
	 * @return 조회한 근무계획 일집계
	 * @exception Exception
	 */
	@Override
	public WsWorkPlanDaySumVO selectWsWorkPlanDaySum(WsWorkPlanDaySumVO vo) throws Exception {
		WsWorkPlanDaySumVO resultVO = wsWorkPlanDaySumDAO.selectWsWorkPlanDaySum(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 근무계획 일집계 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 근무계획 일집계 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectWsWorkPlanDaySumList(CmmDefaultVO searchVO) throws Exception {
		return wsWorkPlanDaySumDAO.selectWsWorkPlanDaySumList(searchVO);
	}

	/**
	 * 근무계획 일집계 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 근무계획 일집계 총 갯수
	 * @exception
	 */
	@Override
	public int selectWsWorkPlanDaySumListTotCnt(CmmDefaultVO searchVO) {
		return wsWorkPlanDaySumDAO.selectWsWorkPlanDaySumListTotCnt(searchVO);
	}

}
