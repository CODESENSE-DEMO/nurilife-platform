package kr.co.nurilife.sfa.pf.service.impl;

import java.util.List;
import java.util.Map;

import kr.co.nurilife.sfa.pf.service.PfAwardVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : PfAwardProcMapper.java
 * @Description : 시상 처리 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.18     오지은         최초생성
 * @ 2016.06.16     권혁진         CSR-2016-0725 운영 오류 수정
 *
 * @author 누리생명 영업지원시스템 개발팀 (오지은)
 * @since 2015.07.18
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("pfAwardProcMapper")
public interface PfAwardProcMapper {

	/** 처리할 행을 잠그고 조회 */
	PfAwardVO selectForUpdate(String awardNo) throws Exception;

	/** 이전 상태가 그대로일 때만 바꾼다 */
	int updateStatus(Map<String, Object> param) throws Exception;

	/** 상태별 건수/금액 */
	List<?> selectStatusSummary(CmmDefaultVO searchVO) throws Exception;

	/** 기한 경과 건 */
	List<PfAwardVO> selectOverdue(Map<String, Object> param) throws Exception;

	/** 연계 대상 건 */
	List<PfAwardVO> selectForExport(String stdDt) throws Exception;

	/** 다음 이력순번 */
	int selectNextHistSeq(String awardNo) throws Exception;

	/** 처리 이력 */
	List<?> selectHistory(String awardNo) throws Exception;

	/** 다음 통지순번 */
	int selectNextNotiSeq(String awardNo) throws Exception;

	/** 다음 결재순번 */
	int selectNextAprvSeq(String awardNo) throws Exception;

	/** 대기 중인 결재 처리 */
	int updateApproval(Map<String, Object> param) throws Exception;

	/** 대기 중인 결재 건수 */
	int selectPendingAprvCnt(String awardNo) throws Exception;

	/** 대기 중인 결재의 요청자 */
	String selectAprvRequester(String awardNo) throws Exception;

	/** 삭제되지 않은 첨부 건수 */
	int selectAtchCnt(String awardNo) throws Exception;
}
