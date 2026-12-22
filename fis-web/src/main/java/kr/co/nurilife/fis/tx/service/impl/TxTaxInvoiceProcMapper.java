package kr.co.nurilife.fis.tx.service.impl;

import java.util.List;
import java.util.Map;

import kr.co.nurilife.fis.tx.service.TxTaxInvoiceVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : TxTaxInvoiceProcMapper.java
 * @Description : 세금계산서 처리 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.01     한승우         최초생성
 * @ 2019.07.20     윤태식         CSR-2019-0023 페이징 오류 수정
 * @ 2020.01.03     최동욱         CSR-2020-0585 화면 항목 변경
 * @ 2022.04.06     정수진         CSR-2022-0767 검색조건 기본값 변경
 *
 * @author 누리생명 회계·결산시스템 개발팀 (한승우)
 * @since 2012.04.01
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("txTaxInvoiceProcMapper")
public interface TxTaxInvoiceProcMapper {

	/** 처리할 행을 잠그고 조회 */
	TxTaxInvoiceVO selectForUpdate(String invoiceNo) throws Exception;

	/** 이전 상태가 그대로일 때만 바꾼다 */
	int updateStatus(Map<String, Object> param) throws Exception;

	/** 상태별 건수/금액 */
	List<?> selectStatusSummary(CmmDefaultVO searchVO) throws Exception;

	/** 기한 경과 건 */
	List<TxTaxInvoiceVO> selectOverdue(Map<String, Object> param) throws Exception;

	/** 연계 대상 건 */
	List<TxTaxInvoiceVO> selectForExport(String stdDt) throws Exception;

	/** 다음 이력순번 */
	int selectNextHistSeq(String invoiceNo) throws Exception;

	/** 처리 이력 */
	List<?> selectHistory(String invoiceNo) throws Exception;

	/** 다음 통지순번 */
	int selectNextNotiSeq(String invoiceNo) throws Exception;

	/** 일자별 건수(CNT)/금액(AMT) */
	Map<String, Object> selectDayTotal(String stdDt) throws Exception;

	int selectNextReconSeq(String stdDt) throws Exception;

	/** 다음 오류순번 */
	int selectNextErrSeq(String invoiceNo) throws Exception;
}
