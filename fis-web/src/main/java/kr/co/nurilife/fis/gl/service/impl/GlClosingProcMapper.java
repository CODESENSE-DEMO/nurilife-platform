package kr.co.nurilife.fis.gl.service.impl;

import java.util.List;
import java.util.Map;

import kr.co.nurilife.fis.gl.service.GlClosingVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : GlClosingProcMapper.java
 * @Description : 결산작업 처리 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.06     조은비         최초생성
 * @ 2015.04.23     한승우         CSR-2015-0179 차세대 전환 대응
 * @ 2022.09.07     신미경         CSR-2022-0717 개인정보 마스킹 적용
 * @ 2024.07.27     조은비         CSR-2024-0020 정렬순서 변경
 *
 * @author 누리생명 회계·결산시스템 개발팀 (조은비)
 * @since 2012.04.06
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("glClosingProcMapper")
public interface GlClosingProcMapper {

	/** 처리할 행을 잠그고 조회 */
	GlClosingVO selectForUpdate(String closingNo) throws Exception;

	/** 이전 상태가 그대로일 때만 바꾼다 */
	int updateStatus(Map<String, Object> param) throws Exception;

	/** 상태별 건수/금액 */
	List<?> selectStatusSummary(CmmDefaultVO searchVO) throws Exception;

	/** 기한 경과 건 */
	List<GlClosingVO> selectOverdue(Map<String, Object> param) throws Exception;

	/** 연계 대상 건 */
	List<GlClosingVO> selectForExport(String stdDt) throws Exception;

	/** 다음 이력순번 */
	int selectNextHistSeq(String closingNo) throws Exception;

	/** 처리 이력 */
	List<?> selectHistory(String closingNo) throws Exception;

	/** 다음 결재순번 */
	int selectNextAprvSeq(String closingNo) throws Exception;

	/** 대기 중인 결재 처리 */
	int updateApproval(Map<String, Object> param) throws Exception;

	/** 대기 중인 결재 건수 */
	int selectPendingAprvCnt(String closingNo) throws Exception;

	/** 일자별 건수(CNT)/금액(AMT) */
	Map<String, Object> selectDayTotal(String stdDt) throws Exception;

	int selectNextReconSeq(String stdDt) throws Exception;

	/** 다음 오류순번 */
	int selectNextErrSeq(String closingNo) throws Exception;
}
