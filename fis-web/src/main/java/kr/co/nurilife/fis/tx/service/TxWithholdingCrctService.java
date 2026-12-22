package kr.co.nurilife.fis.tx.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : TxWithholdingCrctService.java
 * @Description : 원천세 정정 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.09     장혜린         최초생성
 *
 * @author 누리생명 회계·결산시스템 개발팀 (장혜린)
 * @since 2012.04.09
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface TxWithholdingCrctService {

	/**
	 * 원천세 정정을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 TxWithholdingCrctVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertTxWithholdingCrct(TxWithholdingCrctVO vo) throws Exception;

	/**
	 * 원천세 정정을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 TxWithholdingCrctVO
	 * @return void형
	 * @exception Exception
	 */
	void updateTxWithholdingCrct(TxWithholdingCrctVO vo) throws Exception;

	/**
	 * 원천세 정정을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 TxWithholdingCrctVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteTxWithholdingCrct(TxWithholdingCrctVO vo) throws Exception;

	/**
	 * 원천세 정정을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 TxWithholdingCrctVO
	 * @return 조회한 원천세 정정
	 * @exception Exception
	 */
	TxWithholdingCrctVO selectTxWithholdingCrct(TxWithholdingCrctVO vo) throws Exception;

	/**
	 * 원천세 정정 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 원천세 정정 목록
	 * @exception Exception
	 */
	List<?> selectTxWithholdingCrctList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 원천세 정정 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 원천세 정정 총 갯수
	 * @exception
	 */
	int selectTxWithholdingCrctListTotCnt(CmmDefaultVO searchVO);

}
