package kr.co.nurilife.dws.ft.service.impl;

import java.util.List;
import java.util.Map;

import kr.co.nurilife.dws.ft.service.FtFactContractVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : FtFactContractProcMapper.java
 * @Description : 계약팩트 처리 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.15     임재현         최초생성
 * @ 2019.06.04     임재현         CSR-2019-0006 검색조건 기본값 변경
 * @ 2020.06.23     오지은         CSR-2020-0502 컬럼 추가에 따른 수정
 * @ 2020.08.23     강민호         CSR-2020-0425 정렬순서 변경
 * @ 2020.11.11     정수진         CSR-2020-0667 정렬순서 변경
 *
 * @author 누리생명 정보계시스템 개발팀 (임재현)
 * @since 2017.01.15
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("ftFactContractProcMapper")
public interface FtFactContractProcMapper {

	/** 처리할 행을 잠그고 조회 */
	FtFactContractVO selectForUpdate(String factContNo) throws Exception;

	/** 이전 상태가 그대로일 때만 바꾼다 */
	int updateStatus(Map<String, Object> param) throws Exception;

	/** 상태별 건수/금액 */
	List<?> selectStatusSummary(CmmDefaultVO searchVO) throws Exception;

	/** 기한 경과 건 */
	List<FtFactContractVO> selectOverdue(Map<String, Object> param) throws Exception;

	/** 연계 대상 건 */
	List<FtFactContractVO> selectForExport(String stdDt) throws Exception;

	/** 다음 이력순번 */
	int selectNextHistSeq(String factContNo) throws Exception;

	/** 처리 이력 */
	List<?> selectHistory(String factContNo) throws Exception;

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
