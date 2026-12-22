package kr.co.nurilife.sfa.ac.service.impl;

import java.util.List;
import java.util.Map;

import kr.co.nurilife.sfa.ac.service.AcVisitVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : AcVisitProcMapper.java
 * @Description : 방문활동 처리 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.01     임재현         최초생성
 * @ 2021.08.16     최동욱         CSR-2021-0495 컬럼 추가에 따른 수정
 * @ 2024.03.27     황보람         CSR-2024-0593 페이징 오류 수정
 *
 * @author 누리생명 영업지원시스템 개발팀 (임재현)
 * @since 2015.07.01
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("acVisitProcMapper")
public interface AcVisitProcMapper {

	/** 처리할 행을 잠그고 조회 */
	AcVisitVO selectForUpdate(String visitNo) throws Exception;

	/** 이전 상태가 그대로일 때만 바꾼다 */
	int updateStatus(Map<String, Object> param) throws Exception;

	/** 상태별 건수/금액 */
	List<?> selectStatusSummary(CmmDefaultVO searchVO) throws Exception;

	/** 기한 경과 건 */
	List<AcVisitVO> selectOverdue(Map<String, Object> param) throws Exception;

	/** 연계 대상 건 */
	List<AcVisitVO> selectForExport(String stdDt) throws Exception;

	/** 다음 이력순번 */
	int selectNextHistSeq(String visitNo) throws Exception;

	/** 처리 이력 */
	List<?> selectHistory(String visitNo) throws Exception;

	/** 다음 통지순번 */
	int selectNextNotiSeq(String visitNo) throws Exception;

	int deleteDaySum(String stdDt) throws Exception;

	int insertDaySum(Map<String, Object> param) throws Exception;
}
