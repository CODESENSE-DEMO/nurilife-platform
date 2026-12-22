package kr.co.nurilife.fis.tx.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : TxWithholdingHistService.java
 * @Description : 원천세 변경이력 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.18     오지은         최초생성
 * @ 2016.08.28     오지은         CSR-2016-0303 컬럼 추가에 따른 수정
 * @ 2017.10.27     최동욱         CSR-2017-0190 금감원 지적사항 반영
 * @ 2023.03.17     황보람         CSR-2023-0033 예외처리 보완
 *
 * @author 누리생명 회계·결산시스템 개발팀 (오지은)
 * @since 2012.04.18
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface TxWithholdingHistService {

	/**
	 * 원천세 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 TxWithholdingHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertTxWithholdingHist(TxWithholdingHistVO vo) throws Exception;

	/**
	 * 원천세 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 TxWithholdingHistVO
	 * @return void형
	 * @exception Exception
	 */
	void updateTxWithholdingHist(TxWithholdingHistVO vo) throws Exception;

	/**
	 * 원천세 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 TxWithholdingHistVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteTxWithholdingHist(TxWithholdingHistVO vo) throws Exception;

	/**
	 * 원천세 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 TxWithholdingHistVO
	 * @return 조회한 원천세 변경이력
	 * @exception Exception
	 */
	TxWithholdingHistVO selectTxWithholdingHist(TxWithholdingHistVO vo) throws Exception;

	/**
	 * 원천세 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 원천세 변경이력 목록
	 * @exception Exception
	 */
	List<?> selectTxWithholdingHistList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 원천세 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 원천세 변경이력 총 갯수
	 * @exception
	 */
	int selectTxWithholdingHistListTotCnt(CmmDefaultVO searchVO);

}
