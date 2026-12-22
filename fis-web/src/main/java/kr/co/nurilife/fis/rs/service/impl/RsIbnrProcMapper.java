package kr.co.nurilife.fis.rs.service.impl;

import java.util.List;
import java.util.Map;

import kr.co.nurilife.fis.rs.service.RsIbnrVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : RsIbnrProcMapper.java
 * @Description : 미보고발생손해액 처리 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.27     윤태식         최초생성
 * @ 2016.05.04     오지은         CSR-2016-0160 검색조건 기본값 변경
 *
 * @author 누리생명 회계·결산시스템 개발팀 (윤태식)
 * @since 2012.04.27
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("rsIbnrProcMapper")
public interface RsIbnrProcMapper {

	/** 처리할 행을 잠그고 조회 */
	RsIbnrVO selectForUpdate(String ibnrNo) throws Exception;

	/** 이전 상태가 그대로일 때만 바꾼다 */
	int updateStatus(Map<String, Object> param) throws Exception;

	/** 상태별 건수/금액 */
	List<?> selectStatusSummary(CmmDefaultVO searchVO) throws Exception;

	/** 기한 경과 건 */
	List<RsIbnrVO> selectOverdue(Map<String, Object> param) throws Exception;

	/** 연계 대상 건 */
	List<RsIbnrVO> selectForExport(String stdDt) throws Exception;

	/** 다음 이력순번 */
	int selectNextHistSeq(String ibnrNo) throws Exception;

	/** 처리 이력 */
	List<?> selectHistory(String ibnrNo) throws Exception;

	/** 다음 결재순번 */
	int selectNextAprvSeq(String ibnrNo) throws Exception;

	/** 대기 중인 결재 처리 */
	int updateApproval(Map<String, Object> param) throws Exception;

	/** 대기 중인 결재 건수 */
	int selectPendingAprvCnt(String ibnrNo) throws Exception;

	/** 일자별 건수(CNT)/금액(AMT) */
	Map<String, Object> selectDayTotal(String stdDt) throws Exception;

	int selectNextReconSeq(String stdDt) throws Exception;

	/** 다음 정정순번 */
	int selectNextCrctSeq(String ibnrNo) throws Exception;

	int updateCorrectValue(Map<String, Object> param) throws Exception;
}
