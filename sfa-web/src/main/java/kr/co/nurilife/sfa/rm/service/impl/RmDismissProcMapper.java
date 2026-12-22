package kr.co.nurilife.sfa.rm.service.impl;

import java.util.List;
import java.util.Map;

import kr.co.nurilife.sfa.rm.service.RmDismissVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : RmDismissProcMapper.java
 * @Description : 해촉 처리 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.26     이정민         최초생성
 *
 * @author 누리생명 영업지원시스템 개발팀 (이정민)
 * @since 2015.07.26
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("rmDismissProcMapper")
public interface RmDismissProcMapper {

	/** 처리할 행을 잠그고 조회 */
	RmDismissVO selectForUpdate(String dismissNo) throws Exception;

	/** 이전 상태가 그대로일 때만 바꾼다 */
	int updateStatus(Map<String, Object> param) throws Exception;

	/** 상태별 건수/금액 */
	List<?> selectStatusSummary(CmmDefaultVO searchVO) throws Exception;

	/** 기한 경과 건 */
	List<RmDismissVO> selectOverdue(Map<String, Object> param) throws Exception;

	/** 연계 대상 건 */
	List<RmDismissVO> selectForExport(String stdDt) throws Exception;

	/** 다음 이력순번 */
	int selectNextHistSeq(String dismissNo) throws Exception;

	/** 처리 이력 */
	List<?> selectHistory(String dismissNo) throws Exception;

	/** 다음 결재순번 */
	int selectNextAprvSeq(String dismissNo) throws Exception;

	/** 대기 중인 결재 처리 */
	int updateApproval(Map<String, Object> param) throws Exception;

	/** 대기 중인 결재 건수 */
	int selectPendingAprvCnt(String dismissNo) throws Exception;

	/** 대기 중인 결재의 요청자 */
	String selectAprvRequester(String dismissNo) throws Exception;

	/** 일자별 건수(CNT)/금액(AMT) */
	Map<String, Object> selectDayTotal(String stdDt) throws Exception;

	int selectNextReconSeq(String stdDt) throws Exception;

	/** 다음 정정순번 */
	int selectNextCrctSeq(String dismissNo) throws Exception;

	int updateCorrectValue(Map<String, Object> param) throws Exception;
}
