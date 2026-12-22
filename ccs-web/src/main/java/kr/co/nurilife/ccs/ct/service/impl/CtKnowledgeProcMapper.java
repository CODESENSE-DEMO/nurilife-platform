package kr.co.nurilife.ccs.ct.service.impl;

import java.util.List;
import java.util.Map;

import kr.co.nurilife.ccs.ct.service.CtKnowledgeVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : CtKnowledgeProcMapper.java
 * @Description : 지식정보 처리 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.24     임재현         최초생성
 * @ 2017.09.28     장혜린         CSR-2017-0071 상품 개정 반영
 * @ 2022.12.24     권혁진         CSR-2022-0584 정렬순서 변경
 * @ 2024.04.08     권혁진         CSR-2024-0889 화면 항목 변경
 *
 * @author 누리생명 콜센터시스템 개발팀 (임재현)
 * @since 2013.09.24
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("ctKnowledgeProcMapper")
public interface CtKnowledgeProcMapper {

	/** 처리할 행을 잠그고 조회 */
	CtKnowledgeVO selectForUpdate(String knowNo) throws Exception;

	/** 이전 상태가 그대로일 때만 바꾼다 */
	int updateStatus(Map<String, Object> param) throws Exception;

	/** 상태별 건수/금액 */
	List<?> selectStatusSummary(CmmDefaultVO searchVO) throws Exception;

	/** 기한 경과 건 */
	List<CtKnowledgeVO> selectOverdue(Map<String, Object> param) throws Exception;

	/** 연계 대상 건 */
	List<CtKnowledgeVO> selectForExport(String stdDt) throws Exception;

	/** 다음 이력순번 */
	int selectNextHistSeq(String knowNo) throws Exception;

	/** 처리 이력 */
	List<?> selectHistory(String knowNo) throws Exception;

	/** 다음 결재순번 */
	int selectNextAprvSeq(String knowNo) throws Exception;

	/** 대기 중인 결재 처리 */
	int updateApproval(Map<String, Object> param) throws Exception;

	/** 대기 중인 결재 건수 */
	int selectPendingAprvCnt(String knowNo) throws Exception;

	/** 대기 중인 결재의 요청자 */
	String selectAprvRequester(String knowNo) throws Exception;

	/** 다음 정정순번 */
	int selectNextCrctSeq(String knowNo) throws Exception;

	int updateCorrectValue(Map<String, Object> param) throws Exception;
}
