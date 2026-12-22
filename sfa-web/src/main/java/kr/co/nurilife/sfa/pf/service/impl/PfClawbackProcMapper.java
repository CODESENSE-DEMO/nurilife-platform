package kr.co.nurilife.sfa.pf.service.impl;

import java.util.List;
import java.util.Map;

import kr.co.nurilife.sfa.pf.service.PfClawbackVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : PfClawbackProcMapper.java
 * @Description : 환수 처리 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.21     임재현         최초생성
 * @ 2018.05.22     권혁진         CSR-2018-0133 운영 오류 수정
 * @ 2018.06.25     서준호         CSR-2018-0199 신규 상품 대응
 * @ 2023.07.06     강민호         CSR-2023-0145 조회조건 추가
 *
 * @author 누리생명 영업지원시스템 개발팀 (임재현)
 * @since 2015.07.21
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("pfClawbackProcMapper")
public interface PfClawbackProcMapper {

	/** 처리할 행을 잠그고 조회 */
	PfClawbackVO selectForUpdate(String clawbackNo) throws Exception;

	/** 이전 상태가 그대로일 때만 바꾼다 */
	int updateStatus(Map<String, Object> param) throws Exception;

	/** 상태별 건수/금액 */
	List<?> selectStatusSummary(CmmDefaultVO searchVO) throws Exception;

	/** 기한 경과 건 */
	List<PfClawbackVO> selectOverdue(Map<String, Object> param) throws Exception;

	/** 연계 대상 건 */
	List<PfClawbackVO> selectForExport(String stdDt) throws Exception;

	/** 다음 이력순번 */
	int selectNextHistSeq(String clawbackNo) throws Exception;

	/** 처리 이력 */
	List<?> selectHistory(String clawbackNo) throws Exception;

	/** 다음 통지순번 */
	int selectNextNotiSeq(String clawbackNo) throws Exception;

	/** 일자별 건수(CNT)/금액(AMT) */
	Map<String, Object> selectDayTotal(String stdDt) throws Exception;

	int selectNextReconSeq(String stdDt) throws Exception;

	/** 다음 정정순번 */
	int selectNextCrctSeq(String clawbackNo) throws Exception;

	int updateCorrectValue(Map<String, Object> param) throws Exception;
}
