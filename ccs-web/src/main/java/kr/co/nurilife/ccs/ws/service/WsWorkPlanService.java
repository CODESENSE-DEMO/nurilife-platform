package kr.co.nurilife.ccs.ws.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : WsWorkPlanService.java
 * @Description : 근무계획 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.24     이정민         최초생성
 *
 * @author 누리생명 콜센터시스템 개발팀 (이정민)
 * @since 2013.09.24
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface WsWorkPlanService {

	/**
	 * 근무계획을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 WsWorkPlanVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertWsWorkPlan(WsWorkPlanVO vo) throws Exception;

	/**
	 * 근무계획을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 WsWorkPlanVO
	 * @return void형
	 * @exception Exception
	 */
	void updateWsWorkPlan(WsWorkPlanVO vo) throws Exception;

	/**
	 * 근무계획을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 WsWorkPlanVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteWsWorkPlan(WsWorkPlanVO vo) throws Exception;

	/**
	 * 근무계획을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 WsWorkPlanVO
	 * @return 조회한 근무계획
	 * @exception Exception
	 */
	WsWorkPlanVO selectWsWorkPlan(WsWorkPlanVO vo) throws Exception;

	/**
	 * 근무계획 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 근무계획 목록
	 * @exception Exception
	 */
	List<?> selectWsWorkPlanList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 근무계획 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 근무계획 총 갯수
	 * @exception
	 */
	int selectWsWorkPlanListTotCnt(CmmDefaultVO searchVO);

}
