package kr.co.nurilife.dws.rp.service.impl;

import java.util.List;
import java.util.Map;

import kr.co.nurilife.dws.rp.service.RpReportVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : RpReportProcMapper.java
 * @Description : 정형보고서 처리 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.16     신미경         최초생성
 *
 * @author 누리생명 정보계시스템 개발팀 (신미경)
 * @since 2017.01.16
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("rpReportProcMapper")
public interface RpReportProcMapper {

	/** 처리할 행을 잠그고 조회 */
	RpReportVO selectForUpdate(String reportNo) throws Exception;

	/** 이전 상태가 그대로일 때만 바꾼다 */
	int updateStatus(Map<String, Object> param) throws Exception;

	/** 상태별 건수/금액 */
	List<?> selectStatusSummary(CmmDefaultVO searchVO) throws Exception;

	/** 기한 경과 건 */
	List<RpReportVO> selectOverdue(Map<String, Object> param) throws Exception;

	/** 연계 대상 건 */
	List<RpReportVO> selectForExport(String stdDt) throws Exception;

	/** 다음 이력순번 */
	int selectNextHistSeq(String reportNo) throws Exception;

	/** 처리 이력 */
	List<?> selectHistory(String reportNo) throws Exception;

	/** 다음 결재순번 */
	int selectNextAprvSeq(String reportNo) throws Exception;

	/** 대기 중인 결재 처리 */
	int updateApproval(Map<String, Object> param) throws Exception;

	/** 대기 중인 결재 건수 */
	int selectPendingAprvCnt(String reportNo) throws Exception;

	/** 대기 중인 결재의 요청자 */
	String selectAprvRequester(String reportNo) throws Exception;
}
