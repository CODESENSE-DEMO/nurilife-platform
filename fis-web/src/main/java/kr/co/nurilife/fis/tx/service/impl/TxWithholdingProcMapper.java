package kr.co.nurilife.fis.tx.service.impl;

import java.util.List;
import java.util.Map;

import kr.co.nurilife.fis.tx.service.TxWithholdingVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : TxWithholdingProcMapper.java
 * @Description : 원천세 처리 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.10     조은비         최초생성
 * @ 2015.01.17     임재현         CSR-2015-0751 컬럼 추가에 따른 수정
 * @ 2017.01.18     윤태식         CSR-2017-0432 정렬순서 변경
 *
 * @author 누리생명 회계·결산시스템 개발팀 (조은비)
 * @since 2012.04.10
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("txWithholdingProcMapper")
public interface TxWithholdingProcMapper {

	/** 처리할 행을 잠그고 조회 */
	TxWithholdingVO selectForUpdate(String withholdNo) throws Exception;

	/** 이전 상태가 그대로일 때만 바꾼다 */
	int updateStatus(Map<String, Object> param) throws Exception;

	/** 상태별 건수/금액 */
	List<?> selectStatusSummary(CmmDefaultVO searchVO) throws Exception;

	/** 기한 경과 건 */
	List<TxWithholdingVO> selectOverdue(Map<String, Object> param) throws Exception;

	/** 연계 대상 건 */
	List<TxWithholdingVO> selectForExport(String stdDt) throws Exception;

	/** 다음 이력순번 */
	int selectNextHistSeq(String withholdNo) throws Exception;

	/** 처리 이력 */
	List<?> selectHistory(String withholdNo) throws Exception;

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
	int selectNextCrctSeq(String withholdNo) throws Exception;

	int updateCorrectValue(Map<String, Object> param) throws Exception;
}
