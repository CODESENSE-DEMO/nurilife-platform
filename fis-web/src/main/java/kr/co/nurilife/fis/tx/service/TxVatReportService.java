package kr.co.nurilife.fis.tx.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : TxVatReportService.java
 * @Description : 부가세신고 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.07     박지영         최초생성
 * @ 2018.08.28     서준호         CSR-2018-0464 금감원 지적사항 반영
 * @ 2021.06.09     오지은         CSR-2021-0346 권한 체크 추가
 *
 * @author 누리생명 회계·결산시스템 개발팀 (박지영)
 * @since 2012.04.07
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface TxVatReportService {

	/**
	 * 부가세신고을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 TxVatReportVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertTxVatReport(TxVatReportVO vo) throws Exception;

	/**
	 * 부가세신고을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 TxVatReportVO
	 * @return void형
	 * @exception Exception
	 */
	void updateTxVatReport(TxVatReportVO vo) throws Exception;

	/**
	 * 부가세신고을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 TxVatReportVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteTxVatReport(TxVatReportVO vo) throws Exception;

	/**
	 * 부가세신고을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 TxVatReportVO
	 * @return 조회한 부가세신고
	 * @exception Exception
	 */
	TxVatReportVO selectTxVatReport(TxVatReportVO vo) throws Exception;

	/**
	 * 부가세신고 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 부가세신고 목록
	 * @exception Exception
	 */
	List<?> selectTxVatReportList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 부가세신고 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 부가세신고 총 갯수
	 * @exception
	 */
	int selectTxVatReportListTotCnt(CmmDefaultVO searchVO);

}
