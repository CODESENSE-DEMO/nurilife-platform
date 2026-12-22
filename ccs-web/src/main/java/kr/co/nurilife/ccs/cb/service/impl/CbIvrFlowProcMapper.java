package kr.co.nurilife.ccs.cb.service.impl;

import java.util.List;
import java.util.Map;

import kr.co.nurilife.ccs.cb.service.CbIvrFlowVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : CbIvrFlowProcMapper.java
 * @Description : ARS시나리오 처리 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.10     정수진         최초생성
 *
 * @author 누리생명 콜센터시스템 개발팀 (정수진)
 * @since 2013.09.10
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("cbIvrFlowProcMapper")
public interface CbIvrFlowProcMapper {

	/** 처리할 행을 잠그고 조회 */
	CbIvrFlowVO selectForUpdate(String ivrFlowNo) throws Exception;

	/** 이전 상태가 그대로일 때만 바꾼다 */
	int updateStatus(Map<String, Object> param) throws Exception;

	/** 상태별 건수/금액 */
	List<?> selectStatusSummary(CmmDefaultVO searchVO) throws Exception;

	/** 기한 경과 건 */
	List<CbIvrFlowVO> selectOverdue(Map<String, Object> param) throws Exception;

	/** 연계 대상 건 */
	List<CbIvrFlowVO> selectForExport(String stdDt) throws Exception;

	/** 다음 이력순번 */
	int selectNextHistSeq(String ivrFlowNo) throws Exception;

	/** 처리 이력 */
	List<?> selectHistory(String ivrFlowNo) throws Exception;

	/** 다음 결재순번 */
	int selectNextAprvSeq(String ivrFlowNo) throws Exception;

	/** 대기 중인 결재 처리 */
	int updateApproval(Map<String, Object> param) throws Exception;

	/** 대기 중인 결재 건수 */
	int selectPendingAprvCnt(String ivrFlowNo) throws Exception;

	/** 대기 중인 결재의 요청자 */
	String selectAprvRequester(String ivrFlowNo) throws Exception;
}
