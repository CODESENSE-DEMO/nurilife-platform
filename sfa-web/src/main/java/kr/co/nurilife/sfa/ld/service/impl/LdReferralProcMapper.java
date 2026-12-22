package kr.co.nurilife.sfa.ld.service.impl;

import java.util.List;
import java.util.Map;

import kr.co.nurilife.sfa.ld.service.LdReferralVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : LdReferralProcMapper.java
 * @Description : 소개 처리 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.23     정수진         최초생성
 * @ 2018.01.24     권혁진         CSR-2018-0576 페이징 오류 수정
 * @ 2019.02.19     김성훈         CSR-2019-0105 예외처리 보완
 *
 * @author 누리생명 영업지원시스템 개발팀 (정수진)
 * @since 2015.07.23
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("ldReferralProcMapper")
public interface LdReferralProcMapper {

	/** 처리할 행을 잠그고 조회 */
	LdReferralVO selectForUpdate(String referNo) throws Exception;

	/** 이전 상태가 그대로일 때만 바꾼다 */
	int updateStatus(Map<String, Object> param) throws Exception;

	/** 상태별 건수/금액 */
	List<?> selectStatusSummary(CmmDefaultVO searchVO) throws Exception;

	/** 기한 경과 건 */
	List<LdReferralVO> selectOverdue(Map<String, Object> param) throws Exception;

	/** 연계 대상 건 */
	List<LdReferralVO> selectForExport(String stdDt) throws Exception;

	/** 다음 이력순번 */
	int selectNextHistSeq(String referNo) throws Exception;

	/** 처리 이력 */
	List<?> selectHistory(String referNo) throws Exception;

	/** 다음 통지순번 */
	int selectNextNotiSeq(String referNo) throws Exception;

	int deleteDaySum(String stdDt) throws Exception;

	int insertDaySum(Map<String, Object> param) throws Exception;

	/** 다음 정정순번 */
	int selectNextCrctSeq(String referNo) throws Exception;

	int updateCorrectValue(Map<String, Object> param) throws Exception;
}
