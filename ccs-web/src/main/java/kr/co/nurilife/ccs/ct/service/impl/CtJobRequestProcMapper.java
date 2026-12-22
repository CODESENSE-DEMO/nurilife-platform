package kr.co.nurilife.ccs.ct.service.impl;

import java.util.List;
import java.util.Map;

import kr.co.nurilife.ccs.ct.service.CtJobRequestTrgtVO;
import kr.co.nurilife.ccs.ct.service.CtJobRequestVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : CtJobRequestProcMapper.java
 * @Description : 업무의뢰 처리 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.28     최동욱         최초생성
 *
 * @author 누리생명 콜센터시스템 개발팀 (최동욱)
 * @since 2013.09.28
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("ctJobRequestProcMapper")
public interface CtJobRequestProcMapper {

	/** 처리할 행을 잠그고 조회 */
	CtJobRequestVO selectForUpdate(String jobReqNo) throws Exception;

	/** 이전 상태가 그대로일 때만 바꾼다 */
	int updateStatus(Map<String, Object> param) throws Exception;

	/** 상태별 건수/금액 */
	List<?> selectStatusSummary(CmmDefaultVO searchVO) throws Exception;

	/** 기한 경과 건 */
	List<CtJobRequestVO> selectOverdue(Map<String, Object> param) throws Exception;

	/** 연계 대상 건 */
	List<CtJobRequestVO> selectForExport(String stdDt) throws Exception;

	/** 다음 이력순번 */
	int selectNextHistSeq(String jobReqNo) throws Exception;

	/** 처리 이력 */
	List<?> selectHistory(String jobReqNo) throws Exception;

	/** 다음 통지순번 */
	int selectNextNotiSeq(String jobReqNo) throws Exception;

	/** 다음 결재순번 */
	int selectNextAprvSeq(String jobReqNo) throws Exception;

	/** 대기 중인 결재 처리 */
	int updateApproval(Map<String, Object> param) throws Exception;

	/** 대기 중인 결재 건수 */
	int selectPendingAprvCnt(String jobReqNo) throws Exception;

	/** 대기 중인 결재의 요청자 */
	String selectAprvRequester(String jobReqNo) throws Exception;

	int deleteOpenTrgt(String extrDt) throws Exception;

	int insertTrgt(Map<String, Object> param) throws Exception;

	List<CtJobRequestTrgtVO> selectOpenTrgt(String extrDt) throws Exception;

	int updateTrgtResult(Map<String, Object> param) throws Exception;
}
