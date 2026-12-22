package kr.co.nurilife.cpt.bd.service.impl;

import java.util.List;
import java.util.Map;

import kr.co.nurilife.cpt.bd.service.BdNoticeVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : BdNoticeProcMapper.java
 * @Description : 공지사항 처리 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.20     강민호         최초생성
 *
 * @author 누리생명 고객포털 개발팀 (강민호)
 * @since 2018.03.20
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("bdNoticeProcMapper")
public interface BdNoticeProcMapper {

	/** 처리할 행을 잠그고 조회 */
	BdNoticeVO selectForUpdate(String noticeNo) throws Exception;

	/** 이전 상태가 그대로일 때만 바꾼다 */
	int updateStatus(Map<String, Object> param) throws Exception;

	/** 상태별 건수/금액 */
	List<?> selectStatusSummary(CmmDefaultVO searchVO) throws Exception;

	/** 기한 경과 건 */
	List<BdNoticeVO> selectOverdue(Map<String, Object> param) throws Exception;

	/** 연계 대상 건 */
	List<BdNoticeVO> selectForExport(String stdDt) throws Exception;

	/** 다음 이력순번 */
	int selectNextHistSeq(String noticeNo) throws Exception;

	/** 처리 이력 */
	List<?> selectHistory(String noticeNo) throws Exception;

	/** 다음 결재순번 */
	int selectNextAprvSeq(String noticeNo) throws Exception;

	/** 대기 중인 결재 처리 */
	int updateApproval(Map<String, Object> param) throws Exception;

	/** 대기 중인 결재 건수 */
	int selectPendingAprvCnt(String noticeNo) throws Exception;

	/** 대기 중인 결재의 요청자 */
	String selectAprvRequester(String noticeNo) throws Exception;

	/** 다음 정정순번 */
	int selectNextCrctSeq(String noticeNo) throws Exception;

	int updateCorrectValue(Map<String, Object> param) throws Exception;
}
