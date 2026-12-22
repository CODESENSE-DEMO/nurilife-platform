package kr.co.nurilife.dws.kp.service.impl;

import java.util.List;
import java.util.Map;

import kr.co.nurilife.dws.kp.service.KpKpiVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : KpKpiProcMapper.java
 * @Description : 핵심지표 처리 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.27     최동욱         최초생성
 * @ 2020.07.03     서준호         CSR-2020-0392 신규 상품 대응
 * @ 2024.05.03     최동욱         CSR-2024-0426 개인정보 마스킹 적용
 *
 * @author 누리생명 정보계시스템 개발팀 (최동욱)
 * @since 2017.01.27
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("kpKpiProcMapper")
public interface KpKpiProcMapper {

	/** 처리할 행을 잠그고 조회 */
	KpKpiVO selectForUpdate(String kpiNo) throws Exception;

	/** 이전 상태가 그대로일 때만 바꾼다 */
	int updateStatus(Map<String, Object> param) throws Exception;

	/** 상태별 건수/금액 */
	List<?> selectStatusSummary(CmmDefaultVO searchVO) throws Exception;

	/** 기한 경과 건 */
	List<KpKpiVO> selectOverdue(Map<String, Object> param) throws Exception;

	/** 연계 대상 건 */
	List<KpKpiVO> selectForExport(String stdDt) throws Exception;

	/** 다음 이력순번 */
	int selectNextHistSeq(String kpiNo) throws Exception;

	/** 처리 이력 */
	List<?> selectHistory(String kpiNo) throws Exception;

	/** 다음 결재순번 */
	int selectNextAprvSeq(String kpiNo) throws Exception;

	/** 대기 중인 결재 처리 */
	int updateApproval(Map<String, Object> param) throws Exception;

	/** 대기 중인 결재 건수 */
	int selectPendingAprvCnt(String kpiNo) throws Exception;

	/** 대기 중인 결재의 요청자 */
	String selectAprvRequester(String kpiNo) throws Exception;

	/** 마감 확정된 행수 */
	int selectClosedCnt(String closeYm) throws Exception;

	/** 재마감횟수 */
	int selectReopenCnt(String closeYm) throws Exception;

	int deleteMonCls(String closeYm) throws Exception;

	int insertMonCls(Map<String, Object> param) throws Exception;

	int updateMonClsReopen(Map<String, Object> param) throws Exception;

	/** 다음 정정순번 */
	int selectNextCrctSeq(String kpiNo) throws Exception;

	int updateCorrectValue(Map<String, Object> param) throws Exception;
}
