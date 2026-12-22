package kr.co.nurilife.dws.ft.service.impl;

import java.util.List;
import java.util.Map;

import kr.co.nurilife.dws.ft.service.FtFactPremiumVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : FtFactPremiumProcMapper.java
 * @Description : 수입보험료팩트 처리 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.02     임재현         최초생성
 * @ 2022.01.06     황보람         CSR-2022-0136 성능 개선(인덱스 힌트 추가)
 * @ 2022.02.03     박지영         CSR-2022-0475 불필요 로그 정리
 *
 * @author 누리생명 정보계시스템 개발팀 (임재현)
 * @since 2017.01.02
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("ftFactPremiumProcMapper")
public interface FtFactPremiumProcMapper {

	/** 처리할 행을 잠그고 조회 */
	FtFactPremiumVO selectForUpdate(String factPremNo) throws Exception;

	/** 이전 상태가 그대로일 때만 바꾼다 */
	int updateStatus(Map<String, Object> param) throws Exception;

	/** 상태별 건수/금액 */
	List<?> selectStatusSummary(CmmDefaultVO searchVO) throws Exception;

	/** 기한 경과 건 */
	List<FtFactPremiumVO> selectOverdue(Map<String, Object> param) throws Exception;

	/** 연계 대상 건 */
	List<FtFactPremiumVO> selectForExport(String stdDt) throws Exception;

	/** 다음 이력순번 */
	int selectNextHistSeq(String factPremNo) throws Exception;

	/** 처리 이력 */
	List<?> selectHistory(String factPremNo) throws Exception;

	int deleteDaySum(String stdDt) throws Exception;

	int insertDaySum(Map<String, Object> param) throws Exception;

	/** 마감 확정된 행수 */
	int selectClosedCnt(String closeYm) throws Exception;

	/** 재마감횟수 */
	int selectReopenCnt(String closeYm) throws Exception;

	int deleteMonCls(String closeYm) throws Exception;

	int insertMonCls(Map<String, Object> param) throws Exception;

	int updateMonClsReopen(Map<String, Object> param) throws Exception;

	/** 일자별 건수(CNT)/금액(AMT) */
	Map<String, Object> selectDayTotal(String stdDt) throws Exception;

	int selectNextReconSeq(String stdDt) throws Exception;
}
