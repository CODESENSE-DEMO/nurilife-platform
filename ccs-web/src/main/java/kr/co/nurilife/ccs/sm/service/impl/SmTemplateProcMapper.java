package kr.co.nurilife.ccs.sm.service.impl;

import java.util.List;
import java.util.Map;

import kr.co.nurilife.ccs.sm.service.SmTemplateVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : SmTemplateProcMapper.java
 * @Description : 메시지템플릿 처리 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.24     서준호         최초생성
 * @ 2014.08.06     권혁진         CSR-2014-0857 조회조건 추가
 * @ 2016.04.01     한승우         CSR-2016-0879 상품 개정 반영
 * @ 2021.12.15     황보람         CSR-2021-0055 화면 항목 변경
 * @ 2023.01.15     윤태식         CSR-2023-0200 검색조건 기본값 변경
 *
 * @author 누리생명 콜센터시스템 개발팀 (서준호)
 * @since 2013.09.24
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("smTemplateProcMapper")
public interface SmTemplateProcMapper {

	/** 처리할 행을 잠그고 조회 */
	SmTemplateVO selectForUpdate(String templateNo) throws Exception;

	/** 이전 상태가 그대로일 때만 바꾼다 */
	int updateStatus(Map<String, Object> param) throws Exception;

	/** 상태별 건수/금액 */
	List<?> selectStatusSummary(CmmDefaultVO searchVO) throws Exception;

	/** 기한 경과 건 */
	List<SmTemplateVO> selectOverdue(Map<String, Object> param) throws Exception;

	/** 연계 대상 건 */
	List<SmTemplateVO> selectForExport(String stdDt) throws Exception;

	/** 다음 이력순번 */
	int selectNextHistSeq(String templateNo) throws Exception;

	/** 처리 이력 */
	List<?> selectHistory(String templateNo) throws Exception;

	/** 다음 결재순번 */
	int selectNextAprvSeq(String templateNo) throws Exception;

	/** 대기 중인 결재 처리 */
	int updateApproval(Map<String, Object> param) throws Exception;

	/** 대기 중인 결재 건수 */
	int selectPendingAprvCnt(String templateNo) throws Exception;

	/** 대기 중인 결재의 요청자 */
	String selectAprvRequester(String templateNo) throws Exception;

	/** 다음 정정순번 */
	int selectNextCrctSeq(String templateNo) throws Exception;

	int updateCorrectValue(Map<String, Object> param) throws Exception;
}
