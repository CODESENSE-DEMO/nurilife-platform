package kr.co.nurilife.fis.tx.service.impl;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

import kr.co.nurilife.fis.tx.service.TxVatReportVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : TxVatReportProcMapper.java
 * @Description : 부가세신고 처리 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.18     권혁진         최초생성
 * @ 2013.08.27     한승우         CSR-2013-0146 검색조건 기본값 변경
 * @ 2016.01.03     이정민         CSR-2016-0514 성능 개선(인덱스 힌트 추가)
 * @ 2018.08.27     최동욱         CSR-2018-0336 검색조건 기본값 변경
 *
 * @author 누리생명 회계·결산시스템 개발팀 (권혁진)
 * @since 2012.04.18
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("txVatReportProcMapper")
public interface TxVatReportProcMapper {

	/** 처리할 행을 잠그고 조회 */
	TxVatReportVO selectForUpdate(String vatReportNo) throws Exception;

	/** 이전 상태가 그대로일 때만 바꾼다 */
	int updateStatus(Map<String, Object> param) throws Exception;

	/** 상태별 건수/금액 */
	List<?> selectStatusSummary(CmmDefaultVO searchVO) throws Exception;

	/** 기한 경과 건 */
	List<TxVatReportVO> selectOverdue(Map<String, Object> param) throws Exception;

	/** 연계 대상 건 */
	List<TxVatReportVO> selectForExport(String stdDt) throws Exception;

	/** 다음 이력순번 */
	int selectNextHistSeq(String vatReportNo) throws Exception;

	/** 처리 이력 */
	List<?> selectHistory(String vatReportNo) throws Exception;

	/** 다음 결재순번 */
	int selectNextAprvSeq(String vatReportNo) throws Exception;

	/** 대기 중인 결재 처리 */
	int updateApproval(Map<String, Object> param) throws Exception;

	/** 대기 중인 결재 건수 */
	int selectPendingAprvCnt(String vatReportNo) throws Exception;

	/** 상세금액 합계 (상세가 없으면 null) */
	BigDecimal selectDetailSum(String vatReportNo) throws Exception;

	/** 삭제되지 않은 첨부 건수 */
	int selectAtchCnt(String vatReportNo) throws Exception;
}
