package kr.co.nurilife.cpt.rq.service.impl;

import java.util.List;
import java.util.Map;

import kr.co.nurilife.cpt.rq.service.RqInquiryVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : RqInquiryProcMapper.java
 * @Description : 온라인문의 처리 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.03     강민호         최초생성
 * @ 2020.01.26     강민호         CSR-2020-0595 예외처리 보완
 * @ 2023.12.06     권혁진         CSR-2023-0125 금감원 지적사항 반영
 * @ 2024.12.14     황보람         CSR-2024-0380 페이징 오류 수정
 *
 * @author 누리생명 고객포털 개발팀 (강민호)
 * @since 2018.03.03
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("rqInquiryProcMapper")
public interface RqInquiryProcMapper {

	/** 처리할 행을 잠그고 조회 */
	RqInquiryVO selectForUpdate(String inquiryNo) throws Exception;

	/** 이전 상태가 그대로일 때만 바꾼다 */
	int updateStatus(Map<String, Object> param) throws Exception;

	/** 상태별 건수/금액 */
	List<?> selectStatusSummary(CmmDefaultVO searchVO) throws Exception;

	/** 기한 경과 건 */
	List<RqInquiryVO> selectOverdue(Map<String, Object> param) throws Exception;

	/** 연계 대상 건 */
	List<RqInquiryVO> selectForExport(String stdDt) throws Exception;

	/** 다음 이력순번 */
	int selectNextHistSeq(String inquiryNo) throws Exception;

	/** 처리 이력 */
	List<?> selectHistory(String inquiryNo) throws Exception;

	/** 다음 통지순번 */
	int selectNextNotiSeq(String inquiryNo) throws Exception;

	/** 다음 오류순번 */
	int selectNextErrSeq(String inquiryNo) throws Exception;
}
