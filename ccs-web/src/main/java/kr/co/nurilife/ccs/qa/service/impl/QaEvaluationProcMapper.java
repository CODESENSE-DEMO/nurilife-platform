package kr.co.nurilife.ccs.qa.service.impl;

import java.util.List;
import java.util.Map;

import kr.co.nurilife.ccs.qa.service.QaEvaluationVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : QaEvaluationProcMapper.java
 * @Description : 상담품질평가 처리 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.24     조은비         최초생성
 * @ 2019.12.18     신미경         CSR-2019-0860 페이징 오류 수정
 * @ 2024.04.26     장혜린         CSR-2024-0783 페이징 오류 수정
 * @ 2024.05.03     임재현         CSR-2024-0118 운영 오류 수정
 *
 * @author 누리생명 콜센터시스템 개발팀 (조은비)
 * @since 2013.09.24
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("qaEvaluationProcMapper")
public interface QaEvaluationProcMapper {

	/** 처리할 행을 잠그고 조회 */
	QaEvaluationVO selectForUpdate(String evalNo) throws Exception;

	/** 이전 상태가 그대로일 때만 바꾼다 */
	int updateStatus(Map<String, Object> param) throws Exception;

	/** 상태별 건수/금액 */
	List<?> selectStatusSummary(CmmDefaultVO searchVO) throws Exception;

	/** 기한 경과 건 */
	List<QaEvaluationVO> selectOverdue(Map<String, Object> param) throws Exception;

	/** 연계 대상 건 */
	List<QaEvaluationVO> selectForExport(String stdDt) throws Exception;

	/** 다음 이력순번 */
	int selectNextHistSeq(String evalNo) throws Exception;

	/** 처리 이력 */
	List<?> selectHistory(String evalNo) throws Exception;

	/** 다음 결재순번 */
	int selectNextAprvSeq(String evalNo) throws Exception;

	/** 대기 중인 결재 처리 */
	int updateApproval(Map<String, Object> param) throws Exception;

	/** 대기 중인 결재 건수 */
	int selectPendingAprvCnt(String evalNo) throws Exception;

	/** 대기 중인 결재의 요청자 */
	String selectAprvRequester(String evalNo) throws Exception;

	/** 마감 확정된 행수 */
	int selectClosedCnt(String closeYm) throws Exception;

	/** 재마감횟수 */
	int selectReopenCnt(String closeYm) throws Exception;

	int deleteMonCls(String closeYm) throws Exception;

	int insertMonCls(Map<String, Object> param) throws Exception;

	int updateMonClsReopen(Map<String, Object> param) throws Exception;
}
