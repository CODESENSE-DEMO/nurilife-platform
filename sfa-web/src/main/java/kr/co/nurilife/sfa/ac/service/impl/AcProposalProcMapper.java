package kr.co.nurilife.sfa.ac.service.impl;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

import kr.co.nurilife.sfa.ac.service.AcProposalVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : AcProposalProcMapper.java
 * @Description : 가입설계 처리 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.22     김성훈         최초생성
 *
 * @author 누리생명 영업지원시스템 개발팀 (김성훈)
 * @since 2015.07.22
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("acProposalProcMapper")
public interface AcProposalProcMapper {

	/** 처리할 행을 잠그고 조회 */
	AcProposalVO selectForUpdate(String proposalNo) throws Exception;

	/** 이전 상태가 그대로일 때만 바꾼다 */
	int updateStatus(Map<String, Object> param) throws Exception;

	/** 상태별 건수/금액 */
	List<?> selectStatusSummary(CmmDefaultVO searchVO) throws Exception;

	/** 기한 경과 건 */
	List<AcProposalVO> selectOverdue(Map<String, Object> param) throws Exception;

	/** 연계 대상 건 */
	List<AcProposalVO> selectForExport(String stdDt) throws Exception;

	/** 다음 이력순번 */
	int selectNextHistSeq(String proposalNo) throws Exception;

	/** 처리 이력 */
	List<?> selectHistory(String proposalNo) throws Exception;

	/** 다음 결재순번 */
	int selectNextAprvSeq(String proposalNo) throws Exception;

	/** 대기 중인 결재 처리 */
	int updateApproval(Map<String, Object> param) throws Exception;

	/** 대기 중인 결재 건수 */
	int selectPendingAprvCnt(String proposalNo) throws Exception;

	/** 대기 중인 결재의 요청자 */
	String selectAprvRequester(String proposalNo) throws Exception;

	/** 상세금액 합계 (상세가 없으면 null) */
	BigDecimal selectDetailSum(String proposalNo) throws Exception;

	/** 삭제되지 않은 첨부 건수 */
	int selectAtchCnt(String proposalNo) throws Exception;
}
