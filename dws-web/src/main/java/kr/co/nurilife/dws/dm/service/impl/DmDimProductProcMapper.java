package kr.co.nurilife.dws.dm.service.impl;

import java.util.List;
import java.util.Map;

import kr.co.nurilife.dws.dm.service.DmDimProductVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : DmDimProductProcMapper.java
 * @Description : 상품차원 처리 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.16     최동욱         최초생성
 * @ 2018.09.08     윤태식         CSR-2018-0477 상품 개정 반영
 * @ 2021.01.20     권혁진         CSR-2021-0754 차세대 전환 대응
 * @ 2024.08.16     이정민         CSR-2024-0782 운영 오류 수정
 *
 * @author 누리생명 정보계시스템 개발팀 (최동욱)
 * @since 2017.01.16
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("dmDimProductProcMapper")
public interface DmDimProductProcMapper {

	/** 처리할 행을 잠그고 조회 */
	DmDimProductVO selectForUpdate(String prodKey) throws Exception;

	/** 이전 상태가 그대로일 때만 바꾼다 */
	int updateStatus(Map<String, Object> param) throws Exception;

	/** 상태별 건수/금액 */
	List<?> selectStatusSummary(CmmDefaultVO searchVO) throws Exception;

	/** 기한 경과 건 */
	List<DmDimProductVO> selectOverdue(Map<String, Object> param) throws Exception;

	/** 연계 대상 건 */
	List<DmDimProductVO> selectForExport(String stdDt) throws Exception;

	/** 다음 이력순번 */
	int selectNextHistSeq(String prodKey) throws Exception;

	/** 처리 이력 */
	List<?> selectHistory(String prodKey) throws Exception;

	int deleteDaySum(String stdDt) throws Exception;

	int insertDaySum(Map<String, Object> param) throws Exception;

	/** 일자별 건수(CNT)/금액(AMT) */
	Map<String, Object> selectDayTotal(String stdDt) throws Exception;

	int selectNextReconSeq(String stdDt) throws Exception;

	/** 다음 정정순번 */
	int selectNextCrctSeq(String prodKey) throws Exception;

	int updateCorrectValue(Map<String, Object> param) throws Exception;
}
