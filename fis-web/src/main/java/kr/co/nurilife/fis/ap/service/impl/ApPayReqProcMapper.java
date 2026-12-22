package kr.co.nurilife.fis.ap.service.impl;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

import kr.co.nurilife.fis.ap.service.ApPayReqVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : ApPayReqProcMapper.java
 * @Description : 지급요청 처리 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.22     김성훈         최초생성
 *
 * @author 누리생명 회계·결산시스템 개발팀 (김성훈)
 * @since 2012.04.22
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("apPayReqProcMapper")
public interface ApPayReqProcMapper {

	/** 처리할 행을 잠그고 조회 */
	ApPayReqVO selectForUpdate(String payReqNo) throws Exception;

	/** 이전 상태가 그대로일 때만 바꾼다 */
	int updateStatus(Map<String, Object> param) throws Exception;

	/** 상태별 건수/금액 */
	List<?> selectStatusSummary(CmmDefaultVO searchVO) throws Exception;

	/** 기한 경과 건 */
	List<ApPayReqVO> selectOverdue(Map<String, Object> param) throws Exception;

	/** 연계 대상 건 */
	List<ApPayReqVO> selectForExport(String stdDt) throws Exception;

	/** 다음 이력순번 */
	int selectNextHistSeq(String payReqNo) throws Exception;

	/** 처리 이력 */
	List<?> selectHistory(String payReqNo) throws Exception;

	/** 다음 통지순번 */
	int selectNextNotiSeq(String payReqNo) throws Exception;

	/** 다음 결재순번 */
	int selectNextAprvSeq(String payReqNo) throws Exception;

	/** 대기 중인 결재 처리 */
	int updateApproval(Map<String, Object> param) throws Exception;

	/** 대기 중인 결재 건수 */
	int selectPendingAprvCnt(String payReqNo) throws Exception;

	/** 상세금액 합계 (상세가 없으면 null) */
	BigDecimal selectDetailSum(String payReqNo) throws Exception;
}
