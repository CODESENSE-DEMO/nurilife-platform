package kr.co.nurilife.ccs.qa.service.impl;

import java.util.List;
import java.util.Map;

import kr.co.nurilife.ccs.qa.service.QaRecordingTrgtVO;
import kr.co.nurilife.ccs.qa.service.QaRecordingVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : QaRecordingProcMapper.java
 * @Description : 녹취 처리 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.13     임재현         최초생성
 * @ 2020.05.22     조은비         CSR-2020-0886 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 콜센터시스템 개발팀 (임재현)
 * @since 2013.09.13
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("qaRecordingProcMapper")
public interface QaRecordingProcMapper {

	/** 처리할 행을 잠그고 조회 */
	QaRecordingVO selectForUpdate(String recordNo) throws Exception;

	/** 이전 상태가 그대로일 때만 바꾼다 */
	int updateStatus(Map<String, Object> param) throws Exception;

	/** 상태별 건수/금액 */
	List<?> selectStatusSummary(CmmDefaultVO searchVO) throws Exception;

	/** 기한 경과 건 */
	List<QaRecordingVO> selectOverdue(Map<String, Object> param) throws Exception;

	/** 연계 대상 건 */
	List<QaRecordingVO> selectForExport(String stdDt) throws Exception;

	/** 다음 이력순번 */
	int selectNextHistSeq(String recordNo) throws Exception;

	/** 처리 이력 */
	List<?> selectHistory(String recordNo) throws Exception;

	int deleteOpenTrgt(String extrDt) throws Exception;

	int insertTrgt(Map<String, Object> param) throws Exception;

	List<QaRecordingTrgtVO> selectOpenTrgt(String extrDt) throws Exception;

	int updateTrgtResult(Map<String, Object> param) throws Exception;

	/** 다음 오류순번 */
	int selectNextErrSeq(String recordNo) throws Exception;
}
