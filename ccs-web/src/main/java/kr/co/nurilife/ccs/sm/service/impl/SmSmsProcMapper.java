package kr.co.nurilife.ccs.sm.service.impl;

import java.util.List;
import java.util.Map;

import kr.co.nurilife.ccs.sm.service.SmSmsTrgtVO;
import kr.co.nurilife.ccs.sm.service.SmSmsVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : SmSmsProcMapper.java
 * @Description : 문자발송 처리 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.14     장혜린         최초생성
 *
 * @author 누리생명 콜센터시스템 개발팀 (장혜린)
 * @since 2013.09.14
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("smSmsProcMapper")
public interface SmSmsProcMapper {

	/** 처리할 행을 잠그고 조회 */
	SmSmsVO selectForUpdate(String smsNo) throws Exception;

	/** 이전 상태가 그대로일 때만 바꾼다 */
	int updateStatus(Map<String, Object> param) throws Exception;

	/** 상태별 건수/금액 */
	List<?> selectStatusSummary(CmmDefaultVO searchVO) throws Exception;

	/** 기한 경과 건 */
	List<SmSmsVO> selectOverdue(Map<String, Object> param) throws Exception;

	/** 연계 대상 건 */
	List<SmSmsVO> selectForExport(String stdDt) throws Exception;

	/** 다음 이력순번 */
	int selectNextHistSeq(String smsNo) throws Exception;

	/** 처리 이력 */
	List<?> selectHistory(String smsNo) throws Exception;

	int deleteDaySum(String stdDt) throws Exception;

	int insertDaySum(Map<String, Object> param) throws Exception;

	int deleteOpenTrgt(String extrDt) throws Exception;

	int insertTrgt(Map<String, Object> param) throws Exception;

	List<SmSmsTrgtVO> selectOpenTrgt(String extrDt) throws Exception;

	int updateTrgtResult(Map<String, Object> param) throws Exception;

	/** 다음 오류순번 */
	int selectNextErrSeq(String smsNo) throws Exception;
}
