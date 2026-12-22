package kr.co.nurilife.cpt.my.service.impl;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

import kr.co.nurilife.cpt.my.service.MySimulationVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : MySimulationProcMapper.java
 * @Description : 해약환급금조회 처리 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.07     정수진         최초생성
 *
 * @author 누리생명 고객포털 개발팀 (정수진)
 * @since 2018.03.07
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("mySimulationProcMapper")
public interface MySimulationProcMapper {

	/** 처리할 행을 잠그고 조회 */
	MySimulationVO selectForUpdate(String simulNo) throws Exception;

	/** 이전 상태가 그대로일 때만 바꾼다 */
	int updateStatus(Map<String, Object> param) throws Exception;

	/** 상태별 건수/금액 */
	List<?> selectStatusSummary(CmmDefaultVO searchVO) throws Exception;

	/** 기한 경과 건 */
	List<MySimulationVO> selectOverdue(Map<String, Object> param) throws Exception;

	/** 연계 대상 건 */
	List<MySimulationVO> selectForExport(String stdDt) throws Exception;

	/** 다음 이력순번 */
	int selectNextHistSeq(String simulNo) throws Exception;

	/** 처리 이력 */
	List<?> selectHistory(String simulNo) throws Exception;

	/** 상세금액 합계 (상세가 없으면 null) */
	BigDecimal selectDetailSum(String simulNo) throws Exception;

	int deleteDaySum(String stdDt) throws Exception;

	int insertDaySum(Map<String, Object> param) throws Exception;

	/** 다음 오류순번 */
	int selectNextErrSeq(String simulNo) throws Exception;
}
