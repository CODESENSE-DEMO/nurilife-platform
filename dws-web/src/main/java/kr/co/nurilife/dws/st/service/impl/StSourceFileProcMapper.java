package kr.co.nurilife.dws.st.service.impl;

import java.util.List;
import java.util.Map;

import kr.co.nurilife.dws.st.service.StSourceFileVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : StSourceFileProcMapper.java
 * @Description : 원천파일 처리 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.03     황보람         최초생성
 * @ 2022.03.28     정수진         CSR-2022-0566 화면 항목 변경
 * @ 2022.10.16     이정민         CSR-2022-0728 운영 오류 수정
 *
 * @author 누리생명 정보계시스템 개발팀 (황보람)
 * @since 2017.01.03
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("stSourceFileProcMapper")
public interface StSourceFileProcMapper {

	/** 처리할 행을 잠그고 조회 */
	StSourceFileVO selectForUpdate(String srcFileNo) throws Exception;

	/** 이전 상태가 그대로일 때만 바꾼다 */
	int updateStatus(Map<String, Object> param) throws Exception;

	/** 상태별 건수/금액 */
	List<?> selectStatusSummary(CmmDefaultVO searchVO) throws Exception;

	/** 기한 경과 건 */
	List<StSourceFileVO> selectOverdue(Map<String, Object> param) throws Exception;

	/** 연계 대상 건 */
	List<StSourceFileVO> selectForExport(String stdDt) throws Exception;

	/** 다음 이력순번 */
	int selectNextHistSeq(String srcFileNo) throws Exception;

	/** 처리 이력 */
	List<?> selectHistory(String srcFileNo) throws Exception;

	/** 일자별 건수(CNT)/금액(AMT) */
	Map<String, Object> selectDayTotal(String stdDt) throws Exception;

	int selectNextReconSeq(String stdDt) throws Exception;

	/** 다음 오류순번 */
	int selectNextErrSeq(String srcFileNo) throws Exception;
}
