package kr.co.nurilife.sfa.pf.service.impl;

import java.util.List;
import java.util.Map;

import kr.co.nurilife.sfa.pf.service.PfTargetVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : PfTargetProcMapper.java
 * @Description : 영업목표 처리 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.21     황보람         최초생성
 * @ 2020.11.08     김성훈         CSR-2020-0328 상품 개정 반영
 * @ 2021.12.07     서준호         CSR-2021-0666 검색조건 기본값 변경
 * @ 2022.10.25     서준호         CSR-2022-0863 개인정보 마스킹 적용
 *
 * @author 누리생명 영업지원시스템 개발팀 (황보람)
 * @since 2015.07.21
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("pfTargetProcMapper")
public interface PfTargetProcMapper {

	/** 처리할 행을 잠그고 조회 */
	PfTargetVO selectForUpdate(String targetNo) throws Exception;

	/** 이전 상태가 그대로일 때만 바꾼다 */
	int updateStatus(Map<String, Object> param) throws Exception;

	/** 상태별 건수/금액 */
	List<?> selectStatusSummary(CmmDefaultVO searchVO) throws Exception;

	/** 기한 경과 건 */
	List<PfTargetVO> selectOverdue(Map<String, Object> param) throws Exception;

	/** 연계 대상 건 */
	List<PfTargetVO> selectForExport(String stdDt) throws Exception;

	/** 다음 이력순번 */
	int selectNextHistSeq(String targetNo) throws Exception;

	/** 처리 이력 */
	List<?> selectHistory(String targetNo) throws Exception;

	/** 다음 결재순번 */
	int selectNextAprvSeq(String targetNo) throws Exception;

	/** 대기 중인 결재 처리 */
	int updateApproval(Map<String, Object> param) throws Exception;

	/** 대기 중인 결재 건수 */
	int selectPendingAprvCnt(String targetNo) throws Exception;

	/** 대기 중인 결재의 요청자 */
	String selectAprvRequester(String targetNo) throws Exception;

	int deleteDaySum(String stdDt) throws Exception;

	int insertDaySum(Map<String, Object> param) throws Exception;

	/** 마감 확정된 행수 */
	int selectClosedCnt(String closeYm) throws Exception;

	/** 재마감횟수 */
	int selectReopenCnt(String closeYm) throws Exception;

	int deleteMonCls(String closeYm) throws Exception;

	int insertMonCls(Map<String, Object> param) throws Exception;

	int updateMonClsReopen(Map<String, Object> param) throws Exception;
}
