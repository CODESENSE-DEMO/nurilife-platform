package kr.co.nurilife.ccs.cb.service.impl;

import java.util.List;
import java.util.Map;

import kr.co.nurilife.ccs.cb.service.CbInCallVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : CbInCallProcMapper.java
 * @Description : 인바운드콜 처리 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.02     황보람         최초생성
 * @ 2015.12.20     오지은         CSR-2015-0330 페이징 오류 수정
 *
 * @author 누리생명 콜센터시스템 개발팀 (황보람)
 * @since 2013.09.02
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("cbInCallProcMapper")
public interface CbInCallProcMapper {

	/** 처리할 행을 잠그고 조회 */
	CbInCallVO selectForUpdate(String callNo) throws Exception;

	/** 이전 상태가 그대로일 때만 바꾼다 */
	int updateStatus(Map<String, Object> param) throws Exception;

	/** 상태별 건수/금액 */
	List<?> selectStatusSummary(CmmDefaultVO searchVO) throws Exception;

	/** 기한 경과 건 */
	List<CbInCallVO> selectOverdue(Map<String, Object> param) throws Exception;

	/** 연계 대상 건 */
	List<CbInCallVO> selectForExport(String stdDt) throws Exception;

	/** 다음 이력순번 */
	int selectNextHistSeq(String callNo) throws Exception;

	/** 처리 이력 */
	List<?> selectHistory(String callNo) throws Exception;

	int deleteDaySum(String stdDt) throws Exception;

	int insertDaySum(Map<String, Object> param) throws Exception;

	/** 다음 오류순번 */
	int selectNextErrSeq(String callNo) throws Exception;
}
