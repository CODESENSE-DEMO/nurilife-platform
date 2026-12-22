package kr.co.nurilife.sfa.rm.service.impl;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

import kr.co.nurilife.sfa.rm.service.RmContTransferTrgtVO;
import kr.co.nurilife.sfa.rm.service.RmContTransferVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : RmContTransferProcMapper.java
 * @Description : 계약이관 처리 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.13     장혜린         최초생성
 * @ 2017.03.10     장혜린         CSR-2017-0283 운영 오류 수정
 * @ 2024.08.06     정수진         CSR-2024-0070 금감원 지적사항 반영
 *
 * @author 누리생명 영업지원시스템 개발팀 (장혜린)
 * @since 2015.07.13
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("rmContTransferProcMapper")
public interface RmContTransferProcMapper {

	/** 처리할 행을 잠그고 조회 */
	RmContTransferVO selectForUpdate(String contTransferNo) throws Exception;

	/** 이전 상태가 그대로일 때만 바꾼다 */
	int updateStatus(Map<String, Object> param) throws Exception;

	/** 상태별 건수/금액 */
	List<?> selectStatusSummary(CmmDefaultVO searchVO) throws Exception;

	/** 기한 경과 건 */
	List<RmContTransferVO> selectOverdue(Map<String, Object> param) throws Exception;

	/** 연계 대상 건 */
	List<RmContTransferVO> selectForExport(String stdDt) throws Exception;

	/** 다음 이력순번 */
	int selectNextHistSeq(String contTransferNo) throws Exception;

	/** 처리 이력 */
	List<?> selectHistory(String contTransferNo) throws Exception;

	/** 상세금액 합계 (상세가 없으면 null) */
	BigDecimal selectDetailSum(String contTransferNo) throws Exception;

	int deleteOpenTrgt(String extrDt) throws Exception;

	int insertTrgt(Map<String, Object> param) throws Exception;

	List<RmContTransferTrgtVO> selectOpenTrgt(String extrDt) throws Exception;

	int updateTrgtResult(Map<String, Object> param) throws Exception;

	/** 다음 오류순번 */
	int selectNextErrSeq(String contTransferNo) throws Exception;
}
