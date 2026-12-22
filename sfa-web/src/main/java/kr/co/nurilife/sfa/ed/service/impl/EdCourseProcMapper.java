package kr.co.nurilife.sfa.ed.service.impl;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

import kr.co.nurilife.sfa.ed.service.EdCourseTrgtVO;
import kr.co.nurilife.sfa.ed.service.EdCourseVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : EdCourseProcMapper.java
 * @Description : 교육과정 처리 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.22     이정민         최초생성
 * @ 2016.02.16     서준호         CSR-2016-0097 정렬순서 변경
 * @ 2019.06.14     강민호         CSR-2019-0194 차세대 전환 대응
 * @ 2019.06.21     박지영         CSR-2019-0027 상품 개정 반영
 * @ 2024.07.18     이정민         CSR-2024-0027 차세대 전환 대응
 *
 * @author 누리생명 영업지원시스템 개발팀 (이정민)
 * @since 2015.07.22
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("edCourseProcMapper")
public interface EdCourseProcMapper {

	/** 처리할 행을 잠그고 조회 */
	EdCourseVO selectForUpdate(String courseNo) throws Exception;

	/** 이전 상태가 그대로일 때만 바꾼다 */
	int updateStatus(Map<String, Object> param) throws Exception;

	/** 상태별 건수/금액 */
	List<?> selectStatusSummary(CmmDefaultVO searchVO) throws Exception;

	/** 기한 경과 건 */
	List<EdCourseVO> selectOverdue(Map<String, Object> param) throws Exception;

	/** 연계 대상 건 */
	List<EdCourseVO> selectForExport(String stdDt) throws Exception;

	/** 다음 이력순번 */
	int selectNextHistSeq(String courseNo) throws Exception;

	/** 처리 이력 */
	List<?> selectHistory(String courseNo) throws Exception;

	/** 상세금액 합계 (상세가 없으면 null) */
	BigDecimal selectDetailSum(String courseNo) throws Exception;

	/** 삭제되지 않은 첨부 건수 */
	int selectAtchCnt(String courseNo) throws Exception;

	int deleteOpenTrgt(String extrDt) throws Exception;

	int insertTrgt(Map<String, Object> param) throws Exception;

	List<EdCourseTrgtVO> selectOpenTrgt(String extrDt) throws Exception;

	int updateTrgtResult(Map<String, Object> param) throws Exception;
}
