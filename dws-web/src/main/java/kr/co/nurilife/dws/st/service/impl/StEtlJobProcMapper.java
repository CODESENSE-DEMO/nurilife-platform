package kr.co.nurilife.dws.st.service.impl;

import java.util.List;
import java.util.Map;

import kr.co.nurilife.dws.st.service.StEtlJobTrgtVO;
import kr.co.nurilife.dws.st.service.StEtlJobVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : StEtlJobProcMapper.java
 * @Description : 적재작업 처리 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.01     박지영         최초생성
 *
 * @author 누리생명 정보계시스템 개발팀 (박지영)
 * @since 2017.01.01
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("stEtlJobProcMapper")
public interface StEtlJobProcMapper {

	/** 처리할 행을 잠그고 조회 */
	StEtlJobVO selectForUpdate(String etlJobNo) throws Exception;

	/** 이전 상태가 그대로일 때만 바꾼다 */
	int updateStatus(Map<String, Object> param) throws Exception;

	/** 상태별 건수/금액 */
	List<?> selectStatusSummary(CmmDefaultVO searchVO) throws Exception;

	/** 기한 경과 건 */
	List<StEtlJobVO> selectOverdue(Map<String, Object> param) throws Exception;

	/** 연계 대상 건 */
	List<StEtlJobVO> selectForExport(String stdDt) throws Exception;

	/** 다음 이력순번 */
	int selectNextHistSeq(String etlJobNo) throws Exception;

	/** 처리 이력 */
	List<?> selectHistory(String etlJobNo) throws Exception;

	int deleteDaySum(String stdDt) throws Exception;

	int insertDaySum(Map<String, Object> param) throws Exception;

	int deleteOpenTrgt(String extrDt) throws Exception;

	int insertTrgt(Map<String, Object> param) throws Exception;

	List<StEtlJobTrgtVO> selectOpenTrgt(String extrDt) throws Exception;

	int updateTrgtResult(Map<String, Object> param) throws Exception;

	/** 다음 오류순번 */
	int selectNextErrSeq(String etlJobNo) throws Exception;
}
