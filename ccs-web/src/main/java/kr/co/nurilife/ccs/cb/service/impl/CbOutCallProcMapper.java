package kr.co.nurilife.ccs.cb.service.impl;

import java.util.List;
import java.util.Map;

import kr.co.nurilife.ccs.cb.service.CbOutCallTrgtVO;
import kr.co.nurilife.ccs.cb.service.CbOutCallVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : CbOutCallProcMapper.java
 * @Description : 아웃바운드콜 처리 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.19     박지영         최초생성
 * @ 2014.07.06     김성훈         CSR-2014-0816 권한 체크 추가
 * @ 2017.10.14     이정민         CSR-2017-0304 권한 체크 추가
 * @ 2024.07.10     김성훈         CSR-2024-0809 화면 항목 변경
 *
 * @author 누리생명 콜센터시스템 개발팀 (박지영)
 * @since 2013.09.19
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("cbOutCallProcMapper")
public interface CbOutCallProcMapper {

	/** 처리할 행을 잠그고 조회 */
	CbOutCallVO selectForUpdate(String outCallNo) throws Exception;

	/** 이전 상태가 그대로일 때만 바꾼다 */
	int updateStatus(Map<String, Object> param) throws Exception;

	/** 상태별 건수/금액 */
	List<?> selectStatusSummary(CmmDefaultVO searchVO) throws Exception;

	/** 기한 경과 건 */
	List<CbOutCallVO> selectOverdue(Map<String, Object> param) throws Exception;

	/** 연계 대상 건 */
	List<CbOutCallVO> selectForExport(String stdDt) throws Exception;

	/** 다음 이력순번 */
	int selectNextHistSeq(String outCallNo) throws Exception;

	/** 처리 이력 */
	List<?> selectHistory(String outCallNo) throws Exception;

	int deleteDaySum(String stdDt) throws Exception;

	int insertDaySum(Map<String, Object> param) throws Exception;

	int deleteOpenTrgt(String extrDt) throws Exception;

	int insertTrgt(Map<String, Object> param) throws Exception;

	List<CbOutCallTrgtVO> selectOpenTrgt(String extrDt) throws Exception;

	int updateTrgtResult(Map<String, Object> param) throws Exception;

	/** 다음 오류순번 */
	int selectNextErrSeq(String outCallNo) throws Exception;
}
