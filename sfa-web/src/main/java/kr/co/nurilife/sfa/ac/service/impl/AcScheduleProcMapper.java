package kr.co.nurilife.sfa.ac.service.impl;

import java.util.List;
import java.util.Map;

import kr.co.nurilife.sfa.ac.service.AcScheduleVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : AcScheduleProcMapper.java
 * @Description : 영업일정 처리 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.18     윤태식         최초생성
 * @ 2016.11.19     김성훈         CSR-2016-0365 정렬순서 변경
 * @ 2017.02.16     서준호         CSR-2017-0017 컬럼 추가에 따른 수정
 *
 * @author 누리생명 영업지원시스템 개발팀 (윤태식)
 * @since 2015.07.18
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("acScheduleProcMapper")
public interface AcScheduleProcMapper {

	/** 처리할 행을 잠그고 조회 */
	AcScheduleVO selectForUpdate(String scheduleNo) throws Exception;

	/** 이전 상태가 그대로일 때만 바꾼다 */
	int updateStatus(Map<String, Object> param) throws Exception;

	/** 상태별 건수/금액 */
	List<?> selectStatusSummary(CmmDefaultVO searchVO) throws Exception;

	/** 기한 경과 건 */
	List<AcScheduleVO> selectOverdue(Map<String, Object> param) throws Exception;

	/** 연계 대상 건 */
	List<AcScheduleVO> selectForExport(String stdDt) throws Exception;

	/** 다음 이력순번 */
	int selectNextHistSeq(String scheduleNo) throws Exception;

	/** 처리 이력 */
	List<?> selectHistory(String scheduleNo) throws Exception;

	/** 다음 통지순번 */
	int selectNextNotiSeq(String scheduleNo) throws Exception;

	int deleteDaySum(String stdDt) throws Exception;

	int insertDaySum(Map<String, Object> param) throws Exception;

	/** 다음 오류순번 */
	int selectNextErrSeq(String scheduleNo) throws Exception;
}
