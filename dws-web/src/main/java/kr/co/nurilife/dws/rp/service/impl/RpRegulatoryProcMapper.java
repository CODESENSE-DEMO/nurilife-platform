package kr.co.nurilife.dws.rp.service.impl;

import java.util.List;
import java.util.Map;

import kr.co.nurilife.dws.rp.service.RpRegulatoryVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : RpRegulatoryProcMapper.java
 * @Description : 감독보고 처리 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.04     정수진         최초생성
 * @ 2022.06.13     이정민         CSR-2022-0713 신규 상품 대응
 * @ 2023.06.03     서준호         CSR-2023-0218 상품 개정 반영
 * @ 2024.12.26     장혜린         CSR-2024-0559 조회조건 추가
 *
 * @author 누리생명 정보계시스템 개발팀 (정수진)
 * @since 2017.01.04
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("rpRegulatoryProcMapper")
public interface RpRegulatoryProcMapper {

	/** 처리할 행을 잠그고 조회 */
	RpRegulatoryVO selectForUpdate(String regReportNo) throws Exception;

	/** 이전 상태가 그대로일 때만 바꾼다 */
	int updateStatus(Map<String, Object> param) throws Exception;

	/** 상태별 건수/금액 */
	List<?> selectStatusSummary(CmmDefaultVO searchVO) throws Exception;

	/** 기한 경과 건 */
	List<RpRegulatoryVO> selectOverdue(Map<String, Object> param) throws Exception;

	/** 연계 대상 건 */
	List<RpRegulatoryVO> selectForExport(String stdDt) throws Exception;

	/** 다음 이력순번 */
	int selectNextHistSeq(String regReportNo) throws Exception;

	/** 처리 이력 */
	List<?> selectHistory(String regReportNo) throws Exception;

	/** 다음 결재순번 */
	int selectNextAprvSeq(String regReportNo) throws Exception;

	/** 대기 중인 결재 처리 */
	int updateApproval(Map<String, Object> param) throws Exception;

	/** 대기 중인 결재 건수 */
	int selectPendingAprvCnt(String regReportNo) throws Exception;

	/** 대기 중인 결재의 요청자 */
	String selectAprvRequester(String regReportNo) throws Exception;

	/** 일자별 건수(CNT)/금액(AMT) */
	Map<String, Object> selectDayTotal(String stdDt) throws Exception;

	int selectNextReconSeq(String stdDt) throws Exception;

	/** 다음 오류순번 */
	int selectNextErrSeq(String regReportNo) throws Exception;
}
