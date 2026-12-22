package kr.co.nurilife.fis.tx.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : TxVatReportDtlService.java
 * @Description : 부가세신고 상세 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.03     김성훈         최초생성
 * @ 2016.12.16     이정민         CSR-2016-0164 예외처리 보완
 * @ 2023.11.22     권혁진         CSR-2023-0055 개인정보 마스킹 적용
 * @ 2024.06.07     김성훈         CSR-2024-0814 금감원 지적사항 반영
 * @ 2024.09.25     윤태식         CSR-2024-0759 운영 오류 수정
 *
 * @author 누리생명 회계·결산시스템 개발팀 (김성훈)
 * @since 2012.04.03
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface TxVatReportDtlService {

	/**
	 * 부가세신고 상세을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 TxVatReportDtlVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertTxVatReportDtl(TxVatReportDtlVO vo) throws Exception;

	/**
	 * 부가세신고 상세을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 TxVatReportDtlVO
	 * @return void형
	 * @exception Exception
	 */
	void updateTxVatReportDtl(TxVatReportDtlVO vo) throws Exception;

	/**
	 * 부가세신고 상세을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 TxVatReportDtlVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteTxVatReportDtl(TxVatReportDtlVO vo) throws Exception;

	/**
	 * 부가세신고 상세을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 TxVatReportDtlVO
	 * @return 조회한 부가세신고 상세
	 * @exception Exception
	 */
	TxVatReportDtlVO selectTxVatReportDtl(TxVatReportDtlVO vo) throws Exception;

	/**
	 * 부가세신고 상세 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 부가세신고 상세 목록
	 * @exception Exception
	 */
	List<?> selectTxVatReportDtlList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 부가세신고 상세 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 부가세신고 상세 총 갯수
	 * @exception
	 */
	int selectTxVatReportDtlListTotCnt(CmmDefaultVO searchVO);

}
