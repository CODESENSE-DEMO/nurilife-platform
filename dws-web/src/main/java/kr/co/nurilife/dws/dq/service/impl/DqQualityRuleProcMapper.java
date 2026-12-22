package kr.co.nurilife.dws.dq.service.impl;

import java.util.List;
import java.util.Map;

import kr.co.nurilife.dws.dq.service.DqQualityRuleVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : DqQualityRuleProcMapper.java
 * @Description : 품질규칙 처리 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.13     한승우         최초생성
 * @ 2022.10.21     윤태식         CSR-2022-0087 권한 체크 추가
 * @ 2024.01.13     김성훈         CSR-2024-0313 신규 상품 대응
 * @ 2024.02.23     윤태식         CSR-2024-0558 운영 오류 수정
 *
 * @author 누리생명 정보계시스템 개발팀 (한승우)
 * @since 2017.01.13
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("dqQualityRuleProcMapper")
public interface DqQualityRuleProcMapper {

	/** 처리할 행을 잠그고 조회 */
	DqQualityRuleVO selectForUpdate(String dqRuleNo) throws Exception;

	/** 이전 상태가 그대로일 때만 바꾼다 */
	int updateStatus(Map<String, Object> param) throws Exception;

	/** 상태별 건수/금액 */
	List<?> selectStatusSummary(CmmDefaultVO searchVO) throws Exception;

	/** 기한 경과 건 */
	List<DqQualityRuleVO> selectOverdue(Map<String, Object> param) throws Exception;

	/** 연계 대상 건 */
	List<DqQualityRuleVO> selectForExport(String stdDt) throws Exception;

	/** 다음 이력순번 */
	int selectNextHistSeq(String dqRuleNo) throws Exception;

	/** 처리 이력 */
	List<?> selectHistory(String dqRuleNo) throws Exception;

	/** 다음 결재순번 */
	int selectNextAprvSeq(String dqRuleNo) throws Exception;

	/** 대기 중인 결재 처리 */
	int updateApproval(Map<String, Object> param) throws Exception;

	/** 대기 중인 결재 건수 */
	int selectPendingAprvCnt(String dqRuleNo) throws Exception;

	/** 대기 중인 결재의 요청자 */
	String selectAprvRequester(String dqRuleNo) throws Exception;

	/** 다음 오류순번 */
	int selectNextErrSeq(String dqRuleNo) throws Exception;

	/** 다음 정정순번 */
	int selectNextCrctSeq(String dqRuleNo) throws Exception;

	int updateCorrectValue(Map<String, Object> param) throws Exception;
}
