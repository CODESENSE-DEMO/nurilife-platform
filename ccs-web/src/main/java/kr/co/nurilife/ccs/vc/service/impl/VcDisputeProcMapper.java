package kr.co.nurilife.ccs.vc.service.impl;

import java.util.List;
import java.util.Map;

import kr.co.nurilife.ccs.vc.service.VcDisputeVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : VcDisputeProcMapper.java
 * @Description : 분쟁조정 처리 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.14     윤태식         최초생성
 * @ 2015.01.12     정수진         CSR-2015-0895 컬럼 추가에 따른 수정
 * @ 2022.11.19     서준호         CSR-2022-0784 금감원 지적사항 반영
 * @ 2023.09.21     권혁진         CSR-2023-0584 성능 개선(인덱스 힌트 추가)
 * @ 2024.08.28     신미경         CSR-2024-0681 권한 체크 추가
 *
 * @author 누리생명 콜센터시스템 개발팀 (윤태식)
 * @since 2013.09.14
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("vcDisputeProcMapper")
public interface VcDisputeProcMapper {

	/** 처리할 행을 잠그고 조회 */
	VcDisputeVO selectForUpdate(String disputeNo) throws Exception;

	/** 이전 상태가 그대로일 때만 바꾼다 */
	int updateStatus(Map<String, Object> param) throws Exception;

	/** 상태별 건수/금액 */
	List<?> selectStatusSummary(CmmDefaultVO searchVO) throws Exception;

	/** 기한 경과 건 */
	List<VcDisputeVO> selectOverdue(Map<String, Object> param) throws Exception;

	/** 연계 대상 건 */
	List<VcDisputeVO> selectForExport(String stdDt) throws Exception;

	/** 다음 이력순번 */
	int selectNextHistSeq(String disputeNo) throws Exception;

	/** 처리 이력 */
	List<?> selectHistory(String disputeNo) throws Exception;

	/** 다음 통지순번 */
	int selectNextNotiSeq(String disputeNo) throws Exception;

	/** 다음 결재순번 */
	int selectNextAprvSeq(String disputeNo) throws Exception;

	/** 대기 중인 결재 처리 */
	int updateApproval(Map<String, Object> param) throws Exception;

	/** 대기 중인 결재 건수 */
	int selectPendingAprvCnt(String disputeNo) throws Exception;

	/** 대기 중인 결재의 요청자 */
	String selectAprvRequester(String disputeNo) throws Exception;

	/** 삭제되지 않은 첨부 건수 */
	int selectAtchCnt(String disputeNo) throws Exception;
}
