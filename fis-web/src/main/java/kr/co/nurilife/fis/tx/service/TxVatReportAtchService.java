package kr.co.nurilife.fis.tx.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : TxVatReportAtchService.java
 * @Description : 부가세신고 첨부 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.20     오지은         최초생성
 * @ 2016.07.18     이정민         CSR-2016-0148 성능 개선(인덱스 힌트 추가)
 * @ 2019.02.26     이정민         CSR-2019-0266 조회조건 추가
 * @ 2020.12.25     오지은         CSR-2020-0407 개인정보 마스킹 적용
 *
 * @author 누리생명 회계·결산시스템 개발팀 (오지은)
 * @since 2012.04.20
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface TxVatReportAtchService {

	/**
	 * 부가세신고 첨부을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 TxVatReportAtchVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertTxVatReportAtch(TxVatReportAtchVO vo) throws Exception;

	/**
	 * 부가세신고 첨부을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 TxVatReportAtchVO
	 * @return void형
	 * @exception Exception
	 */
	void updateTxVatReportAtch(TxVatReportAtchVO vo) throws Exception;

	/**
	 * 부가세신고 첨부을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 TxVatReportAtchVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteTxVatReportAtch(TxVatReportAtchVO vo) throws Exception;

	/**
	 * 부가세신고 첨부을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 TxVatReportAtchVO
	 * @return 조회한 부가세신고 첨부
	 * @exception Exception
	 */
	TxVatReportAtchVO selectTxVatReportAtch(TxVatReportAtchVO vo) throws Exception;

	/**
	 * 부가세신고 첨부 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 부가세신고 첨부 목록
	 * @exception Exception
	 */
	List<?> selectTxVatReportAtchList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 부가세신고 첨부 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 부가세신고 첨부 총 갯수
	 * @exception
	 */
	int selectTxVatReportAtchListTotCnt(CmmDefaultVO searchVO);

}
