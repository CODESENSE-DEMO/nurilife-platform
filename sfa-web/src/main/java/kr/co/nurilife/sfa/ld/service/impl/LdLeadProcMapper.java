package kr.co.nurilife.sfa.ld.service.impl;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

import kr.co.nurilife.sfa.ld.service.LdLeadTrgtVO;
import kr.co.nurilife.sfa.ld.service.LdLeadVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : LdLeadProcMapper.java
 * @Description : 가망고객 처리 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.15     신미경         최초생성
 * @ 2017.11.22     장혜린         CSR-2017-0231 정렬순서 변경
 * @ 2018.07.03     조은비         CSR-2018-0459 차세대 전환 대응
 * @ 2021.01.10     윤태식         CSR-2021-0764 정렬순서 변경
 * @ 2024.04.11     김성훈         CSR-2024-0592 조회조건 추가
 *
 * @author 누리생명 영업지원시스템 개발팀 (신미경)
 * @since 2015.07.15
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("ldLeadProcMapper")
public interface LdLeadProcMapper {

	/** 처리할 행을 잠그고 조회 */
	LdLeadVO selectForUpdate(String leadNo) throws Exception;

	/** 이전 상태가 그대로일 때만 바꾼다 */
	int updateStatus(Map<String, Object> param) throws Exception;

	/** 상태별 건수/금액 */
	List<?> selectStatusSummary(CmmDefaultVO searchVO) throws Exception;

	/** 기한 경과 건 */
	List<LdLeadVO> selectOverdue(Map<String, Object> param) throws Exception;

	/** 연계 대상 건 */
	List<LdLeadVO> selectForExport(String stdDt) throws Exception;

	/** 다음 이력순번 */
	int selectNextHistSeq(String leadNo) throws Exception;

	/** 처리 이력 */
	List<?> selectHistory(String leadNo) throws Exception;

	/** 다음 통지순번 */
	int selectNextNotiSeq(String leadNo) throws Exception;

	/** 상세금액 합계 (상세가 없으면 null) */
	BigDecimal selectDetailSum(String leadNo) throws Exception;

	int deleteOpenTrgt(String extrDt) throws Exception;

	int insertTrgt(Map<String, Object> param) throws Exception;

	List<LdLeadTrgtVO> selectOpenTrgt(String extrDt) throws Exception;

	int updateTrgtResult(Map<String, Object> param) throws Exception;
}
