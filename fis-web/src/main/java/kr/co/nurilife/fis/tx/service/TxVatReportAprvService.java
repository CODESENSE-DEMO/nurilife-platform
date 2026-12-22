package kr.co.nurilife.fis.tx.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : TxVatReportAprvService.java
 * @Description : 부가세신고 결재 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.28     서준호         최초생성
 *
 * @author 누리생명 회계·결산시스템 개발팀 (서준호)
 * @since 2012.04.28
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface TxVatReportAprvService {

	/**
	 * 부가세신고 결재을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 TxVatReportAprvVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertTxVatReportAprv(TxVatReportAprvVO vo) throws Exception;

	/**
	 * 부가세신고 결재을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 TxVatReportAprvVO
	 * @return void형
	 * @exception Exception
	 */
	void updateTxVatReportAprv(TxVatReportAprvVO vo) throws Exception;

	/**
	 * 부가세신고 결재을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 TxVatReportAprvVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteTxVatReportAprv(TxVatReportAprvVO vo) throws Exception;

	/**
	 * 부가세신고 결재을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 TxVatReportAprvVO
	 * @return 조회한 부가세신고 결재
	 * @exception Exception
	 */
	TxVatReportAprvVO selectTxVatReportAprv(TxVatReportAprvVO vo) throws Exception;

	/**
	 * 부가세신고 결재 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 부가세신고 결재 목록
	 * @exception Exception
	 */
	List<?> selectTxVatReportAprvList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 부가세신고 결재 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 부가세신고 결재 총 갯수
	 * @exception
	 */
	int selectTxVatReportAprvListTotCnt(CmmDefaultVO searchVO);

}
