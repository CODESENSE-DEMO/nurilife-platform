package kr.co.nurilife.ccs.ct.service.impl;

import java.util.List;
import java.util.Map;

import kr.co.nurilife.ccs.ct.service.CtScriptVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : CtScriptProcMapper.java
 * @Description : 상담스크립트 처리 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.13     신미경         최초생성
 * @ 2014.10.04     오지은         CSR-2014-0547 운영 오류 수정
 * @ 2015.05.14     황보람         CSR-2015-0314 운영 오류 수정
 *
 * @author 누리생명 콜센터시스템 개발팀 (신미경)
 * @since 2013.09.13
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("ctScriptProcMapper")
public interface CtScriptProcMapper {

	/** 처리할 행을 잠그고 조회 */
	CtScriptVO selectForUpdate(String scriptNo) throws Exception;

	/** 이전 상태가 그대로일 때만 바꾼다 */
	int updateStatus(Map<String, Object> param) throws Exception;

	/** 상태별 건수/금액 */
	List<?> selectStatusSummary(CmmDefaultVO searchVO) throws Exception;

	/** 기한 경과 건 */
	List<CtScriptVO> selectOverdue(Map<String, Object> param) throws Exception;

	/** 연계 대상 건 */
	List<CtScriptVO> selectForExport(String stdDt) throws Exception;

	/** 다음 이력순번 */
	int selectNextHistSeq(String scriptNo) throws Exception;

	/** 처리 이력 */
	List<?> selectHistory(String scriptNo) throws Exception;

	/** 다음 결재순번 */
	int selectNextAprvSeq(String scriptNo) throws Exception;

	/** 대기 중인 결재 처리 */
	int updateApproval(Map<String, Object> param) throws Exception;

	/** 대기 중인 결재 건수 */
	int selectPendingAprvCnt(String scriptNo) throws Exception;

	/** 대기 중인 결재의 요청자 */
	String selectAprvRequester(String scriptNo) throws Exception;

	/** 다음 정정순번 */
	int selectNextCrctSeq(String scriptNo) throws Exception;

	int updateCorrectValue(Map<String, Object> param) throws Exception;
}
