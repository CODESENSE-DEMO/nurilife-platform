package kr.co.nurilife.dws.gv.service.impl;

import java.util.List;
import java.util.Map;

import kr.co.nurilife.dws.gv.service.GvAccessGrantTrgtVO;
import kr.co.nurilife.dws.gv.service.GvAccessGrantVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : GvAccessGrantProcMapper.java
 * @Description : 데이터권한 처리 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.09     이정민         최초생성
 *
 * @author 누리생명 정보계시스템 개발팀 (이정민)
 * @since 2017.01.09
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("gvAccessGrantProcMapper")
public interface GvAccessGrantProcMapper {

	/** 처리할 행을 잠그고 조회 */
	GvAccessGrantVO selectForUpdate(String grantNo) throws Exception;

	/** 이전 상태가 그대로일 때만 바꾼다 */
	int updateStatus(Map<String, Object> param) throws Exception;

	/** 상태별 건수/금액 */
	List<?> selectStatusSummary(CmmDefaultVO searchVO) throws Exception;

	/** 기한 경과 건 */
	List<GvAccessGrantVO> selectOverdue(Map<String, Object> param) throws Exception;

	/** 연계 대상 건 */
	List<GvAccessGrantVO> selectForExport(String stdDt) throws Exception;

	/** 다음 이력순번 */
	int selectNextHistSeq(String grantNo) throws Exception;

	/** 처리 이력 */
	List<?> selectHistory(String grantNo) throws Exception;

	/** 다음 통지순번 */
	int selectNextNotiSeq(String grantNo) throws Exception;

	/** 다음 결재순번 */
	int selectNextAprvSeq(String grantNo) throws Exception;

	/** 대기 중인 결재 처리 */
	int updateApproval(Map<String, Object> param) throws Exception;

	/** 대기 중인 결재 건수 */
	int selectPendingAprvCnt(String grantNo) throws Exception;

	/** 대기 중인 결재의 요청자 */
	String selectAprvRequester(String grantNo) throws Exception;

	int deleteOpenTrgt(String extrDt) throws Exception;

	int insertTrgt(Map<String, Object> param) throws Exception;

	List<GvAccessGrantTrgtVO> selectOpenTrgt(String extrDt) throws Exception;

	int updateTrgtResult(Map<String, Object> param) throws Exception;
}
