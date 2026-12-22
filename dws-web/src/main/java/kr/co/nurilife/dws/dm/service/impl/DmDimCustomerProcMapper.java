package kr.co.nurilife.dws.dm.service.impl;

import java.util.List;
import java.util.Map;

import kr.co.nurilife.dws.dm.service.DmDimCustomerVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : DmDimCustomerProcMapper.java
 * @Description : 고객차원 처리 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.26     서준호         최초생성
 *
 * @author 누리생명 정보계시스템 개발팀 (서준호)
 * @since 2017.01.26
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("dmDimCustomerProcMapper")
public interface DmDimCustomerProcMapper {

	/** 처리할 행을 잠그고 조회 */
	DmDimCustomerVO selectForUpdate(String custKey) throws Exception;

	/** 이전 상태가 그대로일 때만 바꾼다 */
	int updateStatus(Map<String, Object> param) throws Exception;

	/** 상태별 건수/금액 */
	List<?> selectStatusSummary(CmmDefaultVO searchVO) throws Exception;

	/** 기한 경과 건 */
	List<DmDimCustomerVO> selectOverdue(Map<String, Object> param) throws Exception;

	/** 연계 대상 건 */
	List<DmDimCustomerVO> selectForExport(String stdDt) throws Exception;

	/** 다음 이력순번 */
	int selectNextHistSeq(String custKey) throws Exception;

	/** 처리 이력 */
	List<?> selectHistory(String custKey) throws Exception;

	int deleteDaySum(String stdDt) throws Exception;

	int insertDaySum(Map<String, Object> param) throws Exception;

	/** 일자별 건수(CNT)/금액(AMT) */
	Map<String, Object> selectDayTotal(String stdDt) throws Exception;

	int selectNextReconSeq(String stdDt) throws Exception;

	/** 다음 정정순번 */
	int selectNextCrctSeq(String custKey) throws Exception;

	int updateCorrectValue(Map<String, Object> param) throws Exception;
}
