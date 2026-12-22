package kr.co.nurilife.dws.ft.service.impl;

import java.util.List;
import java.util.Map;

import kr.co.nurilife.dws.ft.service.FtFactClaimVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : FtFactClaimProcMapper.java
 * @Description : 보험금팩트 처리 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.17     한승우         최초생성
 * @ 2022.04.25     박지영         CSR-2022-0847 개인정보 마스킹 적용
 * @ 2023.10.28     조은비         CSR-2023-0124 화면 항목 변경
 *
 * @author 누리생명 정보계시스템 개발팀 (한승우)
 * @since 2017.01.17
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("ftFactClaimProcMapper")
public interface FtFactClaimProcMapper {

	/** 처리할 행을 잠그고 조회 */
	FtFactClaimVO selectForUpdate(String factClaimNo) throws Exception;

	/** 이전 상태가 그대로일 때만 바꾼다 */
	int updateStatus(Map<String, Object> param) throws Exception;

	/** 상태별 건수/금액 */
	List<?> selectStatusSummary(CmmDefaultVO searchVO) throws Exception;

	/** 기한 경과 건 */
	List<FtFactClaimVO> selectOverdue(Map<String, Object> param) throws Exception;

	/** 연계 대상 건 */
	List<FtFactClaimVO> selectForExport(String stdDt) throws Exception;

	/** 다음 이력순번 */
	int selectNextHistSeq(String factClaimNo) throws Exception;

	/** 처리 이력 */
	List<?> selectHistory(String factClaimNo) throws Exception;

	int deleteDaySum(String stdDt) throws Exception;

	int insertDaySum(Map<String, Object> param) throws Exception;

	/** 마감 확정된 행수 */
	int selectClosedCnt(String closeYm) throws Exception;

	/** 재마감횟수 */
	int selectReopenCnt(String closeYm) throws Exception;

	int deleteMonCls(String closeYm) throws Exception;

	int insertMonCls(Map<String, Object> param) throws Exception;

	int updateMonClsReopen(Map<String, Object> param) throws Exception;

	/** 일자별 건수(CNT)/금액(AMT) */
	Map<String, Object> selectDayTotal(String stdDt) throws Exception;

	int selectNextReconSeq(String stdDt) throws Exception;
}
