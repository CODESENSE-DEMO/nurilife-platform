package kr.co.nurilife.sfa.cm.service.impl;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

import kr.co.nurilife.sfa.cm.service.CmPromotionVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : CmPromotionProcMapper.java
 * @Description : 시책 처리 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.12     윤태식         최초생성
 * @ 2021.11.25     김성훈         CSR-2021-0528 운영 오류 수정
 * @ 2022.09.26     서준호         CSR-2022-0154 화면 항목 변경
 * @ 2024.03.03     김성훈         CSR-2024-0444 불필요 로그 정리
 *
 * @author 누리생명 영업지원시스템 개발팀 (윤태식)
 * @since 2015.07.12
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("cmPromotionProcMapper")
public interface CmPromotionProcMapper {

	/** 처리할 행을 잠그고 조회 */
	CmPromotionVO selectForUpdate(String promoNo) throws Exception;

	/** 이전 상태가 그대로일 때만 바꾼다 */
	int updateStatus(Map<String, Object> param) throws Exception;

	/** 상태별 건수/금액 */
	List<?> selectStatusSummary(CmmDefaultVO searchVO) throws Exception;

	/** 기한 경과 건 */
	List<CmPromotionVO> selectOverdue(Map<String, Object> param) throws Exception;

	/** 연계 대상 건 */
	List<CmPromotionVO> selectForExport(String stdDt) throws Exception;

	/** 다음 이력순번 */
	int selectNextHistSeq(String promoNo) throws Exception;

	/** 처리 이력 */
	List<?> selectHistory(String promoNo) throws Exception;

	/** 다음 결재순번 */
	int selectNextAprvSeq(String promoNo) throws Exception;

	/** 대기 중인 결재 처리 */
	int updateApproval(Map<String, Object> param) throws Exception;

	/** 대기 중인 결재 건수 */
	int selectPendingAprvCnt(String promoNo) throws Exception;

	/** 대기 중인 결재의 요청자 */
	String selectAprvRequester(String promoNo) throws Exception;

	/** 상세금액 합계 (상세가 없으면 null) */
	BigDecimal selectDetailSum(String promoNo) throws Exception;

	/** 마감 확정된 행수 */
	int selectClosedCnt(String closeYm) throws Exception;

	/** 재마감횟수 */
	int selectReopenCnt(String closeYm) throws Exception;

	int deleteMonCls(String closeYm) throws Exception;

	int insertMonCls(Map<String, Object> param) throws Exception;

	int updateMonClsReopen(Map<String, Object> param) throws Exception;
}
