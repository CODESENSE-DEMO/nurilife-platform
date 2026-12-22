package kr.co.nurilife.ccs.ws.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.ws.service.WsWorkPlanAprvService;
import kr.co.nurilife.ccs.ws.service.WsWorkPlanAprvVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : WsWorkPlanAprvServiceImpl.java
 * @Description : 근무계획 결재 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.28     이정민         최초생성
 * @ 2014.02.10     오지은         CSR-2014-0480 화면 항목 변경
 * @ 2023.06.17     강민호         CSR-2023-0385 성능 개선(인덱스 힌트 추가)
 * @ 2024.02.11     장혜린         CSR-2024-0558 불필요 로그 정리
 * @ 2024.05.13     윤태식         CSR-2024-0028 컬럼 추가에 따른 수정
 *
 * @author 누리생명 콜센터시스템 개발팀 (이정민)
 * @since 2013.09.28
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("wsWorkPlanAprvService")
public class WsWorkPlanAprvServiceImpl extends EgovAbstractServiceImpl implements WsWorkPlanAprvService {

	private static final Logger LOGGER = LoggerFactory.getLogger(WsWorkPlanAprvServiceImpl.class);

	/** WsWorkPlanAprvDAO */
	@Resource(name = "wsWorkPlanAprvDAO")
	private WsWorkPlanAprvDAO wsWorkPlanAprvDAO;

	/**
	 * 근무계획 결재을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 WsWorkPlanAprvVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertWsWorkPlanAprv(WsWorkPlanAprvVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		wsWorkPlanAprvDAO.insertWsWorkPlanAprv(vo);
		return vo.getWorkPlanNo();
	}

	/**
	 * 근무계획 결재을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 WsWorkPlanAprvVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateWsWorkPlanAprv(WsWorkPlanAprvVO vo) throws Exception {
		wsWorkPlanAprvDAO.updateWsWorkPlanAprv(vo);
	}

	/**
	 * 근무계획 결재을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 WsWorkPlanAprvVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteWsWorkPlanAprv(WsWorkPlanAprvVO vo) throws Exception {
		wsWorkPlanAprvDAO.deleteWsWorkPlanAprv(vo);
	}

	/**
	 * 근무계획 결재을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 WsWorkPlanAprvVO
	 * @return 조회한 근무계획 결재
	 * @exception Exception
	 */
	@Override
	public WsWorkPlanAprvVO selectWsWorkPlanAprv(WsWorkPlanAprvVO vo) throws Exception {
		WsWorkPlanAprvVO resultVO = wsWorkPlanAprvDAO.selectWsWorkPlanAprv(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 근무계획 결재 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 근무계획 결재 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectWsWorkPlanAprvList(CmmDefaultVO searchVO) throws Exception {
		return wsWorkPlanAprvDAO.selectWsWorkPlanAprvList(searchVO);
	}

	/**
	 * 근무계획 결재 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 근무계획 결재 총 갯수
	 * @exception
	 */
	@Override
	public int selectWsWorkPlanAprvListTotCnt(CmmDefaultVO searchVO) {
		return wsWorkPlanAprvDAO.selectWsWorkPlanAprvListTotCnt(searchVO);
	}

}
