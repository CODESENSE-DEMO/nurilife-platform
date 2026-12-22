package kr.co.nurilife.cpt.rq.service.impl;

import java.util.List;
import java.util.Map;

import kr.co.nurilife.cpt.rq.service.RqClaimReqVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : RqClaimReqProcMapper.java
 * @Description : 보험금청구 처리 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.26     오지은         최초생성
 * @ 2021.11.24     임재현         CSR-2021-0594 컬럼 추가에 따른 수정
 * @ 2022.11.22     권혁진         CSR-2022-0291 개인정보 마스킹 적용
 *
 * @author 누리생명 고객포털 개발팀 (오지은)
 * @since 2018.03.26
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("rqClaimReqProcMapper")
public interface RqClaimReqProcMapper {

	/** 처리할 행을 잠그고 조회 */
	RqClaimReqVO selectForUpdate(String claimReqNo) throws Exception;

	/** 이전 상태가 그대로일 때만 바꾼다 */
	int updateStatus(Map<String, Object> param) throws Exception;

	/** 상태별 건수/금액 */
	List<?> selectStatusSummary(CmmDefaultVO searchVO) throws Exception;

	/** 기한 경과 건 */
	List<RqClaimReqVO> selectOverdue(Map<String, Object> param) throws Exception;

	/** 연계 대상 건 */
	List<RqClaimReqVO> selectForExport(String stdDt) throws Exception;

	/** 다음 이력순번 */
	int selectNextHistSeq(String claimReqNo) throws Exception;

	/** 처리 이력 */
	List<?> selectHistory(String claimReqNo) throws Exception;

	/** 다음 통지순번 */
	int selectNextNotiSeq(String claimReqNo) throws Exception;

	/** 다음 결재순번 */
	int selectNextAprvSeq(String claimReqNo) throws Exception;

	/** 대기 중인 결재 처리 */
	int updateApproval(Map<String, Object> param) throws Exception;

	/** 대기 중인 결재 건수 */
	int selectPendingAprvCnt(String claimReqNo) throws Exception;

	/** 대기 중인 결재의 요청자 */
	String selectAprvRequester(String claimReqNo) throws Exception;

	/** 삭제되지 않은 첨부 건수 */
	int selectAtchCnt(String claimReqNo) throws Exception;
}
