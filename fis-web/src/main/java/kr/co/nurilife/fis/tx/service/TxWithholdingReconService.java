package kr.co.nurilife.fis.tx.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : TxWithholdingReconService.java
 * @Description : 원천세 대사 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.11     윤태식         최초생성
 * @ 2023.08.26     박지영         CSR-2023-0614 예외처리 보완
 *
 * @author 누리생명 회계·결산시스템 개발팀 (윤태식)
 * @since 2012.04.11
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface TxWithholdingReconService {

	/**
	 * 원천세 대사을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 TxWithholdingReconVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertTxWithholdingRecon(TxWithholdingReconVO vo) throws Exception;

	/**
	 * 원천세 대사을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 TxWithholdingReconVO
	 * @return void형
	 * @exception Exception
	 */
	void updateTxWithholdingRecon(TxWithholdingReconVO vo) throws Exception;

	/**
	 * 원천세 대사을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 TxWithholdingReconVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteTxWithholdingRecon(TxWithholdingReconVO vo) throws Exception;

	/**
	 * 원천세 대사을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 TxWithholdingReconVO
	 * @return 조회한 원천세 대사
	 * @exception Exception
	 */
	TxWithholdingReconVO selectTxWithholdingRecon(TxWithholdingReconVO vo) throws Exception;

	/**
	 * 원천세 대사 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 원천세 대사 목록
	 * @exception Exception
	 */
	List<?> selectTxWithholdingReconList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 원천세 대사 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 원천세 대사 총 갯수
	 * @exception
	 */
	int selectTxWithholdingReconListTotCnt(CmmDefaultVO searchVO);

}
