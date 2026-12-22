package kr.co.nurilife.ccs.cb.service.impl;

import java.util.List;
import java.util.Map;

import kr.co.nurilife.ccs.cb.service.CbCallbackTrgtVO;
import kr.co.nurilife.ccs.cb.service.CbCallbackVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : CbCallbackProcMapper.java
 * @Description : 콜백 처리 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.23     임재현         최초생성
 * @ 2022.01.19     강민호         CSR-2022-0013 페이징 오류 수정
 *
 * @author 누리생명 콜센터시스템 개발팀 (임재현)
 * @since 2013.09.23
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("cbCallbackProcMapper")
public interface CbCallbackProcMapper {

	/** 처리할 행을 잠그고 조회 */
	CbCallbackVO selectForUpdate(String callbackNo) throws Exception;

	/** 이전 상태가 그대로일 때만 바꾼다 */
	int updateStatus(Map<String, Object> param) throws Exception;

	/** 상태별 건수/금액 */
	List<?> selectStatusSummary(CmmDefaultVO searchVO) throws Exception;

	/** 기한 경과 건 */
	List<CbCallbackVO> selectOverdue(Map<String, Object> param) throws Exception;

	/** 연계 대상 건 */
	List<CbCallbackVO> selectForExport(String stdDt) throws Exception;

	/** 다음 이력순번 */
	int selectNextHistSeq(String callbackNo) throws Exception;

	/** 처리 이력 */
	List<?> selectHistory(String callbackNo) throws Exception;

	/** 다음 통지순번 */
	int selectNextNotiSeq(String callbackNo) throws Exception;

	int deleteDaySum(String stdDt) throws Exception;

	int insertDaySum(Map<String, Object> param) throws Exception;

	int deleteOpenTrgt(String extrDt) throws Exception;

	int insertTrgt(Map<String, Object> param) throws Exception;

	List<CbCallbackTrgtVO> selectOpenTrgt(String extrDt) throws Exception;

	int updateTrgtResult(Map<String, Object> param) throws Exception;
}
