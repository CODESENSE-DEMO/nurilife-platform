package kr.co.nurilife.fis.rs.service.impl;

import java.util.List;
import java.util.Map;

import kr.co.nurilife.fis.rs.service.RsDacVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : RsDacProcMapper.java
 * @Description : 이연신계약비 처리 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.07     신미경         최초생성
 * @ 2014.12.12     윤태식         CSR-2014-0156 화면 항목 변경
 * @ 2021.05.14     한승우         CSR-2021-0884 페이징 오류 수정
 *
 * @author 누리생명 회계·결산시스템 개발팀 (신미경)
 * @since 2012.04.07
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("rsDacProcMapper")
public interface RsDacProcMapper {

	/** 처리할 행을 잠그고 조회 */
	RsDacVO selectForUpdate(String dacNo) throws Exception;

	/** 이전 상태가 그대로일 때만 바꾼다 */
	int updateStatus(Map<String, Object> param) throws Exception;

	/** 상태별 건수/금액 */
	List<?> selectStatusSummary(CmmDefaultVO searchVO) throws Exception;

	/** 기한 경과 건 */
	List<RsDacVO> selectOverdue(Map<String, Object> param) throws Exception;

	/** 연계 대상 건 */
	List<RsDacVO> selectForExport(String stdDt) throws Exception;

	/** 다음 이력순번 */
	int selectNextHistSeq(String dacNo) throws Exception;

	/** 처리 이력 */
	List<?> selectHistory(String dacNo) throws Exception;

	/** 마감 확정된 행수 */
	int selectClosedCnt(String closeYm) throws Exception;

	/** 재마감횟수 */
	int selectReopenCnt(String closeYm) throws Exception;

	int deleteMonCls(String closeYm) throws Exception;

	int insertMonCls(Map<String, Object> param) throws Exception;

	int updateMonClsReopen(Map<String, Object> param) throws Exception;

	/** 일자별 건수(CNT)/금액(AMT) */
	Map<String, Object> selectDayTotal(String stdDt) throws Exception;

	int selectNextReconSeq(String stdDt) throws Exception;

	/** 다음 정정순번 */
	int selectNextCrctSeq(String dacNo) throws Exception;

	int updateCorrectValue(Map<String, Object> param) throws Exception;
}
