package kr.co.nurilife.dws.st.service.impl;

import java.util.List;
import java.util.Map;

import kr.co.nurilife.dws.st.service.StChangeLogTrgtVO;
import kr.co.nurilife.dws.st.service.StChangeLogVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : StChangeLogProcMapper.java
 * @Description : 변경분수집 처리 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.10     강민호         최초생성
 * @ 2020.12.27     강민호         CSR-2020-0310 상품 개정 반영
 * @ 2021.11.14     황보람         CSR-2021-0436 상품 개정 반영
 * @ 2021.11.26     조은비         CSR-2021-0274 불필요 로그 정리
 * @ 2021.12.05     서준호         CSR-2021-0391 컬럼 추가에 따른 수정
 *
 * @author 누리생명 정보계시스템 개발팀 (강민호)
 * @since 2017.01.10
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("stChangeLogProcMapper")
public interface StChangeLogProcMapper {

	/** 처리할 행을 잠그고 조회 */
	StChangeLogVO selectForUpdate(String changeLogNo) throws Exception;

	/** 이전 상태가 그대로일 때만 바꾼다 */
	int updateStatus(Map<String, Object> param) throws Exception;

	/** 상태별 건수/금액 */
	List<?> selectStatusSummary(CmmDefaultVO searchVO) throws Exception;

	/** 기한 경과 건 */
	List<StChangeLogVO> selectOverdue(Map<String, Object> param) throws Exception;

	/** 연계 대상 건 */
	List<StChangeLogVO> selectForExport(String stdDt) throws Exception;

	/** 다음 이력순번 */
	int selectNextHistSeq(String changeLogNo) throws Exception;

	/** 처리 이력 */
	List<?> selectHistory(String changeLogNo) throws Exception;

	/** 일자별 건수(CNT)/금액(AMT) */
	Map<String, Object> selectDayTotal(String stdDt) throws Exception;

	int selectNextReconSeq(String stdDt) throws Exception;

	int deleteOpenTrgt(String extrDt) throws Exception;

	int insertTrgt(Map<String, Object> param) throws Exception;

	List<StChangeLogTrgtVO> selectOpenTrgt(String extrDt) throws Exception;

	int updateTrgtResult(Map<String, Object> param) throws Exception;

	/** 다음 오류순번 */
	int selectNextErrSeq(String changeLogNo) throws Exception;
}
