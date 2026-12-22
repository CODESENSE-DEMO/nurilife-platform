package kr.co.nurilife.ccs.ws.service.impl;

import java.util.List;
import java.util.Map;

import kr.co.nurilife.ccs.ws.service.WsForecastVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : WsForecastProcMapper.java
 * @Description : 콜예측 처리 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.17     최동욱         최초생성
 * @ 2019.01.10     권혁진         CSR-2019-0807 금감원 지적사항 반영
 * @ 2019.09.06     권혁진         CSR-2019-0433 개인정보 마스킹 적용
 *
 * @author 누리생명 콜센터시스템 개발팀 (최동욱)
 * @since 2013.09.17
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("wsForecastProcMapper")
public interface WsForecastProcMapper {

	/** 처리할 행을 잠그고 조회 */
	WsForecastVO selectForUpdate(String forecastNo) throws Exception;

	/** 이전 상태가 그대로일 때만 바꾼다 */
	int updateStatus(Map<String, Object> param) throws Exception;

	/** 상태별 건수/금액 */
	List<?> selectStatusSummary(CmmDefaultVO searchVO) throws Exception;

	/** 기한 경과 건 */
	List<WsForecastVO> selectOverdue(Map<String, Object> param) throws Exception;

	/** 연계 대상 건 */
	List<WsForecastVO> selectForExport(String stdDt) throws Exception;

	/** 다음 이력순번 */
	int selectNextHistSeq(String forecastNo) throws Exception;

	/** 처리 이력 */
	List<?> selectHistory(String forecastNo) throws Exception;

	int deleteDaySum(String stdDt) throws Exception;

	int insertDaySum(Map<String, Object> param) throws Exception;

	/** 마감 확정된 행수 */
	int selectClosedCnt(String closeYm) throws Exception;

	/** 재마감횟수 */
	int selectReopenCnt(String closeYm) throws Exception;

	int deleteMonCls(String closeYm) throws Exception;

	int insertMonCls(Map<String, Object> param) throws Exception;

	int updateMonClsReopen(Map<String, Object> param) throws Exception;

	/** 다음 정정순번 */
	int selectNextCrctSeq(String forecastNo) throws Exception;

	int updateCorrectValue(Map<String, Object> param) throws Exception;
}
