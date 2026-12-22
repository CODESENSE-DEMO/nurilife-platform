package kr.co.nurilife.cpt.rq.service.impl;

import java.util.List;
import java.util.Map;

import kr.co.nurilife.cpt.rq.service.RqLoanReqVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : RqLoanReqProcMapper.java
 * @Description : 보험계약대출신청 처리 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.18     박지영         최초생성
 * @ 2019.06.15     임재현         CSR-2019-0278 상품 개정 반영
 * @ 2021.12.13     김성훈         CSR-2021-0728 조회조건 추가
 * @ 2023.12.16     황보람         CSR-2023-0519 금감원 지적사항 반영
 *
 * @author 누리생명 고객포털 개발팀 (박지영)
 * @since 2018.03.18
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("rqLoanReqProcMapper")
public interface RqLoanReqProcMapper {

	/** 처리할 행을 잠그고 조회 */
	RqLoanReqVO selectForUpdate(String loanReqNo) throws Exception;

	/** 이전 상태가 그대로일 때만 바꾼다 */
	int updateStatus(Map<String, Object> param) throws Exception;

	/** 상태별 건수/금액 */
	List<?> selectStatusSummary(CmmDefaultVO searchVO) throws Exception;

	/** 기한 경과 건 */
	List<RqLoanReqVO> selectOverdue(Map<String, Object> param) throws Exception;

	/** 연계 대상 건 */
	List<RqLoanReqVO> selectForExport(String stdDt) throws Exception;

	/** 다음 이력순번 */
	int selectNextHistSeq(String loanReqNo) throws Exception;

	/** 처리 이력 */
	List<?> selectHistory(String loanReqNo) throws Exception;

	/** 다음 통지순번 */
	int selectNextNotiSeq(String loanReqNo) throws Exception;

	/** 다음 결재순번 */
	int selectNextAprvSeq(String loanReqNo) throws Exception;

	/** 대기 중인 결재 처리 */
	int updateApproval(Map<String, Object> param) throws Exception;

	/** 대기 중인 결재 건수 */
	int selectPendingAprvCnt(String loanReqNo) throws Exception;

	/** 대기 중인 결재의 요청자 */
	String selectAprvRequester(String loanReqNo) throws Exception;

	/** 삭제되지 않은 첨부 건수 */
	int selectAtchCnt(String loanReqNo) throws Exception;
}
