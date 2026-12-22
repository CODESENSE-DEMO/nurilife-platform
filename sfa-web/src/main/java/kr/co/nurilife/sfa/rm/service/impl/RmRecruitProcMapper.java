package kr.co.nurilife.sfa.rm.service.impl;

import java.util.List;
import java.util.Map;

import kr.co.nurilife.sfa.rm.service.RmRecruitVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : RmRecruitProcMapper.java
 * @Description : 위촉 처리 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.04     오지은         최초생성
 * @ 2017.07.05     오지은         CSR-2017-0015 개인정보 마스킹 적용
 * @ 2017.09.15     권혁진         CSR-2017-0495 운영 오류 수정
 *
 * @author 누리생명 영업지원시스템 개발팀 (오지은)
 * @since 2015.07.04
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("rmRecruitProcMapper")
public interface RmRecruitProcMapper {

	/** 처리할 행을 잠그고 조회 */
	RmRecruitVO selectForUpdate(String recruitNo) throws Exception;

	/** 이전 상태가 그대로일 때만 바꾼다 */
	int updateStatus(Map<String, Object> param) throws Exception;

	/** 상태별 건수/금액 */
	List<?> selectStatusSummary(CmmDefaultVO searchVO) throws Exception;

	/** 기한 경과 건 */
	List<RmRecruitVO> selectOverdue(Map<String, Object> param) throws Exception;

	/** 연계 대상 건 */
	List<RmRecruitVO> selectForExport(String stdDt) throws Exception;

	/** 다음 이력순번 */
	int selectNextHistSeq(String recruitNo) throws Exception;

	/** 처리 이력 */
	List<?> selectHistory(String recruitNo) throws Exception;

	/** 다음 통지순번 */
	int selectNextNotiSeq(String recruitNo) throws Exception;

	/** 다음 결재순번 */
	int selectNextAprvSeq(String recruitNo) throws Exception;

	/** 대기 중인 결재 처리 */
	int updateApproval(Map<String, Object> param) throws Exception;

	/** 대기 중인 결재 건수 */
	int selectPendingAprvCnt(String recruitNo) throws Exception;

	/** 대기 중인 결재의 요청자 */
	String selectAprvRequester(String recruitNo) throws Exception;

	/** 삭제되지 않은 첨부 건수 */
	int selectAtchCnt(String recruitNo) throws Exception;
}
