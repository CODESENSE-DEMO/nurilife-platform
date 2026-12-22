package kr.co.nurilife.ccs.vc.service.impl;

import java.util.List;
import java.util.Map;

import kr.co.nurilife.ccs.vc.service.VcRemedyVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : VcRemedyProcMapper.java
 * @Description : 개선과제 처리 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.15     오지은         최초생성
 * @ 2014.02.14     윤태식         CSR-2014-0146 금감원 지적사항 반영
 * @ 2015.01.03     황보람         CSR-2015-0829 화면 항목 변경
 * @ 2021.08.09     조은비         CSR-2021-0742 검색조건 기본값 변경
 *
 * @author 누리생명 콜센터시스템 개발팀 (오지은)
 * @since 2013.09.15
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("vcRemedyProcMapper")
public interface VcRemedyProcMapper {

	/** 처리할 행을 잠그고 조회 */
	VcRemedyVO selectForUpdate(String remedyNo) throws Exception;

	/** 이전 상태가 그대로일 때만 바꾼다 */
	int updateStatus(Map<String, Object> param) throws Exception;

	/** 상태별 건수/금액 */
	List<?> selectStatusSummary(CmmDefaultVO searchVO) throws Exception;

	/** 기한 경과 건 */
	List<VcRemedyVO> selectOverdue(Map<String, Object> param) throws Exception;

	/** 연계 대상 건 */
	List<VcRemedyVO> selectForExport(String stdDt) throws Exception;

	/** 다음 이력순번 */
	int selectNextHistSeq(String remedyNo) throws Exception;

	/** 처리 이력 */
	List<?> selectHistory(String remedyNo) throws Exception;

	/** 다음 결재순번 */
	int selectNextAprvSeq(String remedyNo) throws Exception;

	/** 대기 중인 결재 처리 */
	int updateApproval(Map<String, Object> param) throws Exception;

	/** 대기 중인 결재 건수 */
	int selectPendingAprvCnt(String remedyNo) throws Exception;

	/** 대기 중인 결재의 요청자 */
	String selectAprvRequester(String remedyNo) throws Exception;

	/** 삭제되지 않은 첨부 건수 */
	int selectAtchCnt(String remedyNo) throws Exception;

	/** 마감 확정된 행수 */
	int selectClosedCnt(String closeYm) throws Exception;

	/** 재마감횟수 */
	int selectReopenCnt(String closeYm) throws Exception;

	int deleteMonCls(String closeYm) throws Exception;

	int insertMonCls(Map<String, Object> param) throws Exception;

	int updateMonClsReopen(Map<String, Object> param) throws Exception;
}
