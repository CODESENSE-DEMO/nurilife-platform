package kr.co.nurilife.sfa.cm.service.impl;

import java.util.List;
import java.util.Map;

import kr.co.nurilife.sfa.cm.service.CmEventTrgtVO;
import kr.co.nurilife.sfa.cm.service.CmEventVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : CmEventProcMapper.java
 * @Description : 고객이벤트 처리 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.14     임재현         최초생성
 * @ 2017.01.28     권혁진         CSR-2017-0529 조회조건 추가
 *
 * @author 누리생명 영업지원시스템 개발팀 (임재현)
 * @since 2015.07.14
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("cmEventProcMapper")
public interface CmEventProcMapper {

	/** 처리할 행을 잠그고 조회 */
	CmEventVO selectForUpdate(String eventNo) throws Exception;

	/** 이전 상태가 그대로일 때만 바꾼다 */
	int updateStatus(Map<String, Object> param) throws Exception;

	/** 상태별 건수/금액 */
	List<?> selectStatusSummary(CmmDefaultVO searchVO) throws Exception;

	/** 기한 경과 건 */
	List<CmEventVO> selectOverdue(Map<String, Object> param) throws Exception;

	/** 연계 대상 건 */
	List<CmEventVO> selectForExport(String stdDt) throws Exception;

	/** 다음 이력순번 */
	int selectNextHistSeq(String eventNo) throws Exception;

	/** 처리 이력 */
	List<?> selectHistory(String eventNo) throws Exception;

	/** 다음 통지순번 */
	int selectNextNotiSeq(String eventNo) throws Exception;

	/** 삭제되지 않은 첨부 건수 */
	int selectAtchCnt(String eventNo) throws Exception;

	int deleteOpenTrgt(String extrDt) throws Exception;

	int insertTrgt(Map<String, Object> param) throws Exception;

	List<CmEventTrgtVO> selectOpenTrgt(String extrDt) throws Exception;

	int updateTrgtResult(Map<String, Object> param) throws Exception;
}
