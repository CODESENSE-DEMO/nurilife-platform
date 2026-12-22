package kr.co.nurilife.cpt.bd.service.impl;

import java.util.List;
import java.util.Map;

import kr.co.nurilife.cpt.bd.service.BdFaqVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : BdFaqProcMapper.java
 * @Description : 자주묻는질문 처리 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.18     박지영         최초생성
 * @ 2020.01.05     한승우         CSR-2020-0348 차세대 전환 대응
 * @ 2022.09.21     장혜린         CSR-2022-0758 차세대 전환 대응
 *
 * @author 누리생명 고객포털 개발팀 (박지영)
 * @since 2018.03.18
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("bdFaqProcMapper")
public interface BdFaqProcMapper {

	/** 처리할 행을 잠그고 조회 */
	BdFaqVO selectForUpdate(String faqNo) throws Exception;

	/** 이전 상태가 그대로일 때만 바꾼다 */
	int updateStatus(Map<String, Object> param) throws Exception;

	/** 상태별 건수/금액 */
	List<?> selectStatusSummary(CmmDefaultVO searchVO) throws Exception;

	/** 기한 경과 건 */
	List<BdFaqVO> selectOverdue(Map<String, Object> param) throws Exception;

	/** 연계 대상 건 */
	List<BdFaqVO> selectForExport(String stdDt) throws Exception;

	/** 다음 이력순번 */
	int selectNextHistSeq(String faqNo) throws Exception;

	/** 처리 이력 */
	List<?> selectHistory(String faqNo) throws Exception;

	/** 다음 결재순번 */
	int selectNextAprvSeq(String faqNo) throws Exception;

	/** 대기 중인 결재 처리 */
	int updateApproval(Map<String, Object> param) throws Exception;

	/** 대기 중인 결재 건수 */
	int selectPendingAprvCnt(String faqNo) throws Exception;

	/** 대기 중인 결재의 요청자 */
	String selectAprvRequester(String faqNo) throws Exception;

	int deleteDaySum(String stdDt) throws Exception;

	int insertDaySum(Map<String, Object> param) throws Exception;

	/** 다음 정정순번 */
	int selectNextCrctSeq(String faqNo) throws Exception;

	int updateCorrectValue(Map<String, Object> param) throws Exception;
}
