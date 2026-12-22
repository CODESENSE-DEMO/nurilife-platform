package kr.co.nurilife.sfa.ed.service.impl;

import java.util.List;
import java.util.Map;

import kr.co.nurilife.sfa.ed.service.EdLicenseTrgtVO;
import kr.co.nurilife.sfa.ed.service.EdLicenseVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : EdLicenseProcMapper.java
 * @Description : 판매자격 처리 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.21     임재현         최초생성
 * @ 2024.12.08     이정민         CSR-2024-0629 페이징 오류 수정
 *
 * @author 누리생명 영업지원시스템 개발팀 (임재현)
 * @since 2015.07.21
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("edLicenseProcMapper")
public interface EdLicenseProcMapper {

	/** 처리할 행을 잠그고 조회 */
	EdLicenseVO selectForUpdate(String licenseNo) throws Exception;

	/** 이전 상태가 그대로일 때만 바꾼다 */
	int updateStatus(Map<String, Object> param) throws Exception;

	/** 상태별 건수/금액 */
	List<?> selectStatusSummary(CmmDefaultVO searchVO) throws Exception;

	/** 기한 경과 건 */
	List<EdLicenseVO> selectOverdue(Map<String, Object> param) throws Exception;

	/** 연계 대상 건 */
	List<EdLicenseVO> selectForExport(String stdDt) throws Exception;

	/** 다음 이력순번 */
	int selectNextHistSeq(String licenseNo) throws Exception;

	/** 처리 이력 */
	List<?> selectHistory(String licenseNo) throws Exception;

	/** 다음 통지순번 */
	int selectNextNotiSeq(String licenseNo) throws Exception;

	int deleteOpenTrgt(String extrDt) throws Exception;

	int insertTrgt(Map<String, Object> param) throws Exception;

	List<EdLicenseTrgtVO> selectOpenTrgt(String extrDt) throws Exception;

	int updateTrgtResult(Map<String, Object> param) throws Exception;
}
