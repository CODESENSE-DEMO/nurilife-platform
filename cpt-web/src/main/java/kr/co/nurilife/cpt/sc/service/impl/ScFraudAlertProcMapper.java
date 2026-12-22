package kr.co.nurilife.cpt.sc.service.impl;

import java.util.List;
import java.util.Map;

import kr.co.nurilife.cpt.sc.service.ScFraudAlertVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : ScFraudAlertProcMapper.java
 * @Description : 이상거래탐지 처리 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.01     윤태식         최초생성
 *
 * @author 누리생명 고객포털 개발팀 (윤태식)
 * @since 2018.03.01
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("scFraudAlertProcMapper")
public interface ScFraudAlertProcMapper {

	/** 처리할 행을 잠그고 조회 */
	ScFraudAlertVO selectForUpdate(String alertNo) throws Exception;

	/** 이전 상태가 그대로일 때만 바꾼다 */
	int updateStatus(Map<String, Object> param) throws Exception;

	/** 상태별 건수/금액 */
	List<?> selectStatusSummary(CmmDefaultVO searchVO) throws Exception;

	/** 기한 경과 건 */
	List<ScFraudAlertVO> selectOverdue(Map<String, Object> param) throws Exception;

	/** 연계 대상 건 */
	List<ScFraudAlertVO> selectForExport(String stdDt) throws Exception;

	/** 다음 이력순번 */
	int selectNextHistSeq(String alertNo) throws Exception;

	/** 처리 이력 */
	List<?> selectHistory(String alertNo) throws Exception;

	/** 다음 통지순번 */
	int selectNextNotiSeq(String alertNo) throws Exception;

	/** 다음 결재순번 */
	int selectNextAprvSeq(String alertNo) throws Exception;

	/** 대기 중인 결재 처리 */
	int updateApproval(Map<String, Object> param) throws Exception;

	/** 대기 중인 결재 건수 */
	int selectPendingAprvCnt(String alertNo) throws Exception;

	/** 대기 중인 결재의 요청자 */
	String selectAprvRequester(String alertNo) throws Exception;

	/** 다음 오류순번 */
	int selectNextErrSeq(String alertNo) throws Exception;
}
