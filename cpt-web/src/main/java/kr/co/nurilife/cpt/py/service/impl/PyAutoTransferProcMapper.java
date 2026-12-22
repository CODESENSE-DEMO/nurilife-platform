package kr.co.nurilife.cpt.py.service.impl;

import java.util.List;
import java.util.Map;

import kr.co.nurilife.cpt.py.service.PyAutoTransferVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : PyAutoTransferProcMapper.java
 * @Description : 자동이체신청 처리 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.10     이정민         최초생성
 * @ 2022.05.03     조은비         CSR-2022-0135 예외처리 보완
 *
 * @author 누리생명 고객포털 개발팀 (이정민)
 * @since 2018.03.10
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("pyAutoTransferProcMapper")
public interface PyAutoTransferProcMapper {

	/** 처리할 행을 잠그고 조회 */
	PyAutoTransferVO selectForUpdate(String autoTransferNo) throws Exception;

	/** 이전 상태가 그대로일 때만 바꾼다 */
	int updateStatus(Map<String, Object> param) throws Exception;

	/** 상태별 건수/금액 */
	List<?> selectStatusSummary(CmmDefaultVO searchVO) throws Exception;

	/** 기한 경과 건 */
	List<PyAutoTransferVO> selectOverdue(Map<String, Object> param) throws Exception;

	/** 연계 대상 건 */
	List<PyAutoTransferVO> selectForExport(String stdDt) throws Exception;

	/** 다음 이력순번 */
	int selectNextHistSeq(String autoTransferNo) throws Exception;

	/** 처리 이력 */
	List<?> selectHistory(String autoTransferNo) throws Exception;

	/** 다음 통지순번 */
	int selectNextNotiSeq(String autoTransferNo) throws Exception;

	/** 일자별 건수(CNT)/금액(AMT) */
	Map<String, Object> selectDayTotal(String stdDt) throws Exception;

	int selectNextReconSeq(String stdDt) throws Exception;

	/** 다음 오류순번 */
	int selectNextErrSeq(String autoTransferNo) throws Exception;
}
