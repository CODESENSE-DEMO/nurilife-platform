package kr.co.nurilife.ccs.sm.service.impl;

import java.util.List;
import java.util.Map;

import kr.co.nurilife.ccs.sm.service.SmDmTrgtVO;
import kr.co.nurilife.ccs.sm.service.SmDmVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : SmDmProcMapper.java
 * @Description : 우편발송 처리 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.13     박지영         최초생성
 * @ 2018.02.28     황보람         CSR-2018-0528 화면 항목 변경
 * @ 2021.08.09     강민호         CSR-2021-0145 컬럼 추가에 따른 수정
 * @ 2023.04.15     최동욱         CSR-2023-0053 검색조건 기본값 변경
 *
 * @author 누리생명 콜센터시스템 개발팀 (박지영)
 * @since 2013.09.13
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("smDmProcMapper")
public interface SmDmProcMapper {

	/** 처리할 행을 잠그고 조회 */
	SmDmVO selectForUpdate(String dmNo) throws Exception;

	/** 이전 상태가 그대로일 때만 바꾼다 */
	int updateStatus(Map<String, Object> param) throws Exception;

	/** 상태별 건수/금액 */
	List<?> selectStatusSummary(CmmDefaultVO searchVO) throws Exception;

	/** 기한 경과 건 */
	List<SmDmVO> selectOverdue(Map<String, Object> param) throws Exception;

	/** 연계 대상 건 */
	List<SmDmVO> selectForExport(String stdDt) throws Exception;

	/** 다음 이력순번 */
	int selectNextHistSeq(String dmNo) throws Exception;

	/** 처리 이력 */
	List<?> selectHistory(String dmNo) throws Exception;

	int deleteDaySum(String stdDt) throws Exception;

	int insertDaySum(Map<String, Object> param) throws Exception;

	/** 일자별 건수(CNT)/금액(AMT) */
	Map<String, Object> selectDayTotal(String stdDt) throws Exception;

	int selectNextReconSeq(String stdDt) throws Exception;

	int deleteOpenTrgt(String extrDt) throws Exception;

	int insertTrgt(Map<String, Object> param) throws Exception;

	List<SmDmTrgtVO> selectOpenTrgt(String extrDt) throws Exception;

	int updateTrgtResult(Map<String, Object> param) throws Exception;
}
