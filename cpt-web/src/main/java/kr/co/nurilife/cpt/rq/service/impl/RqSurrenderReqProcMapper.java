package kr.co.nurilife.cpt.rq.service.impl;

import java.util.List;
import java.util.Map;

import kr.co.nurilife.cpt.rq.service.RqSurrenderReqVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : RqSurrenderReqProcMapper.java
 * @Description : 해약신청 처리 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.14     정수진         최초생성
 * @ 2023.02.23     오지은         CSR-2023-0103 신규 상품 대응
 *
 * @author 누리생명 고객포털 개발팀 (정수진)
 * @since 2018.03.14
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("rqSurrenderReqProcMapper")
public interface RqSurrenderReqProcMapper {

	/** 처리할 행을 잠그고 조회 */
	RqSurrenderReqVO selectForUpdate(String surrReqNo) throws Exception;

	/** 이전 상태가 그대로일 때만 바꾼다 */
	int updateStatus(Map<String, Object> param) throws Exception;

	/** 상태별 건수/금액 */
	List<?> selectStatusSummary(CmmDefaultVO searchVO) throws Exception;

	/** 기한 경과 건 */
	List<RqSurrenderReqVO> selectOverdue(Map<String, Object> param) throws Exception;

	/** 연계 대상 건 */
	List<RqSurrenderReqVO> selectForExport(String stdDt) throws Exception;

	/** 다음 이력순번 */
	int selectNextHistSeq(String surrReqNo) throws Exception;

	/** 처리 이력 */
	List<?> selectHistory(String surrReqNo) throws Exception;

	/** 다음 통지순번 */
	int selectNextNotiSeq(String surrReqNo) throws Exception;

	/** 다음 결재순번 */
	int selectNextAprvSeq(String surrReqNo) throws Exception;

	/** 대기 중인 결재 처리 */
	int updateApproval(Map<String, Object> param) throws Exception;

	/** 대기 중인 결재 건수 */
	int selectPendingAprvCnt(String surrReqNo) throws Exception;

	/** 대기 중인 결재의 요청자 */
	String selectAprvRequester(String surrReqNo) throws Exception;

	/** 삭제되지 않은 첨부 건수 */
	int selectAtchCnt(String surrReqNo) throws Exception;
}
