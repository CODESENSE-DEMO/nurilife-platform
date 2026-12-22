package kr.co.nurilife.ccs.ws.service.impl;

import java.util.List;
import java.util.Map;

import kr.co.nurilife.ccs.ws.service.WsWorkPlanVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : WsWorkPlanProcMapper.java
 * @Description : 근무계획 처리 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.07     황보람         최초생성
 *
 * @author 누리생명 콜센터시스템 개발팀 (황보람)
 * @since 2013.09.07
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("wsWorkPlanProcMapper")
public interface WsWorkPlanProcMapper {

	/** 처리할 행을 잠그고 조회 */
	WsWorkPlanVO selectForUpdate(String workPlanNo) throws Exception;

	/** 이전 상태가 그대로일 때만 바꾼다 */
	int updateStatus(Map<String, Object> param) throws Exception;

	/** 상태별 건수/금액 */
	List<?> selectStatusSummary(CmmDefaultVO searchVO) throws Exception;

	/** 기한 경과 건 */
	List<WsWorkPlanVO> selectOverdue(Map<String, Object> param) throws Exception;

	/** 연계 대상 건 */
	List<WsWorkPlanVO> selectForExport(String stdDt) throws Exception;

	/** 다음 이력순번 */
	int selectNextHistSeq(String workPlanNo) throws Exception;

	/** 처리 이력 */
	List<?> selectHistory(String workPlanNo) throws Exception;

	/** 다음 결재순번 */
	int selectNextAprvSeq(String workPlanNo) throws Exception;

	/** 대기 중인 결재 처리 */
	int updateApproval(Map<String, Object> param) throws Exception;

	/** 대기 중인 결재 건수 */
	int selectPendingAprvCnt(String workPlanNo) throws Exception;

	/** 대기 중인 결재의 요청자 */
	String selectAprvRequester(String workPlanNo) throws Exception;

	int deleteDaySum(String stdDt) throws Exception;

	int insertDaySum(Map<String, Object> param) throws Exception;
}
