package kr.co.nurilife.ccs.vc.service.impl;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

import kr.co.nurilife.ccs.vc.service.VcComplaintVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : VcComplaintProcMapper.java
 * @Description : 민원 처리 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.19     권혁진         최초생성
 *
 * @author 누리생명 콜센터시스템 개발팀 (권혁진)
 * @since 2013.09.19
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("vcComplaintProcMapper")
public interface VcComplaintProcMapper {

	/** 처리할 행을 잠그고 조회 */
	VcComplaintVO selectForUpdate(String complaintNo) throws Exception;

	/** 이전 상태가 그대로일 때만 바꾼다 */
	int updateStatus(Map<String, Object> param) throws Exception;

	/** 상태별 건수/금액 */
	List<?> selectStatusSummary(CmmDefaultVO searchVO) throws Exception;

	/** 기한 경과 건 */
	List<VcComplaintVO> selectOverdue(Map<String, Object> param) throws Exception;

	/** 연계 대상 건 */
	List<VcComplaintVO> selectForExport(String stdDt) throws Exception;

	/** 다음 이력순번 */
	int selectNextHistSeq(String complaintNo) throws Exception;

	/** 처리 이력 */
	List<?> selectHistory(String complaintNo) throws Exception;

	/** 다음 결재순번 */
	int selectNextAprvSeq(String complaintNo) throws Exception;

	/** 대기 중인 결재 처리 */
	int updateApproval(Map<String, Object> param) throws Exception;

	/** 대기 중인 결재 건수 */
	int selectPendingAprvCnt(String complaintNo) throws Exception;

	/** 대기 중인 결재의 요청자 */
	String selectAprvRequester(String complaintNo) throws Exception;

	/** 상세금액 합계 (상세가 없으면 null) */
	BigDecimal selectDetailSum(String complaintNo) throws Exception;

	/** 삭제되지 않은 첨부 건수 */
	int selectAtchCnt(String complaintNo) throws Exception;
}
