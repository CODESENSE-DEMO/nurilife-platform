package kr.co.nurilife.fis.ar.service.impl;

import java.util.List;
import java.util.Map;

import kr.co.nurilife.fis.ar.service.ArSuspenseTrgtVO;
import kr.co.nurilife.fis.ar.service.ArSuspenseVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : ArSuspenseProcMapper.java
 * @Description : 가수금 처리 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.12     박지영         최초생성
 * @ 2024.10.25     김성훈         CSR-2024-0113 운영 오류 수정
 *
 * @author 누리생명 회계·결산시스템 개발팀 (박지영)
 * @since 2012.04.12
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("arSuspenseProcMapper")
public interface ArSuspenseProcMapper {

	/** 처리할 행을 잠그고 조회 */
	ArSuspenseVO selectForUpdate(String suspNo) throws Exception;

	/** 이전 상태가 그대로일 때만 바꾼다 */
	int updateStatus(Map<String, Object> param) throws Exception;

	/** 상태별 건수/금액 */
	List<?> selectStatusSummary(CmmDefaultVO searchVO) throws Exception;

	/** 기한 경과 건 */
	List<ArSuspenseVO> selectOverdue(Map<String, Object> param) throws Exception;

	/** 연계 대상 건 */
	List<ArSuspenseVO> selectForExport(String stdDt) throws Exception;

	/** 다음 이력순번 */
	int selectNextHistSeq(String suspNo) throws Exception;

	/** 처리 이력 */
	List<?> selectHistory(String suspNo) throws Exception;

	/** 일자별 건수(CNT)/금액(AMT) */
	Map<String, Object> selectDayTotal(String stdDt) throws Exception;

	int selectNextReconSeq(String stdDt) throws Exception;

	int deleteOpenTrgt(String extrDt) throws Exception;

	int insertTrgt(Map<String, Object> param) throws Exception;

	List<ArSuspenseTrgtVO> selectOpenTrgt(String extrDt) throws Exception;

	int updateTrgtResult(Map<String, Object> param) throws Exception;

	/** 다음 오류순번 */
	int selectNextErrSeq(String suspNo) throws Exception;
}
