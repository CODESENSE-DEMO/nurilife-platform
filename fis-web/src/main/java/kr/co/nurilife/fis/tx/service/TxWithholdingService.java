package kr.co.nurilife.fis.tx.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : TxWithholdingService.java
 * @Description : 원천세 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.28     최동욱         최초생성
 * @ 2015.02.06     윤태식         CSR-2015-0172 차세대 전환 대응
 * @ 2017.08.28     임재현         CSR-2017-0831 차세대 전환 대응
 * @ 2019.02.01     황보람         CSR-2019-0420 차세대 전환 대응
 * @ 2023.08.05     윤태식         CSR-2023-0254 금감원 지적사항 반영
 *
 * @author 누리생명 회계·결산시스템 개발팀 (최동욱)
 * @since 2012.04.28
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface TxWithholdingService {

	/**
	 * 원천세을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 TxWithholdingVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertTxWithholding(TxWithholdingVO vo) throws Exception;

	/**
	 * 원천세을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 TxWithholdingVO
	 * @return void형
	 * @exception Exception
	 */
	void updateTxWithholding(TxWithholdingVO vo) throws Exception;

	/**
	 * 원천세을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 TxWithholdingVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteTxWithholding(TxWithholdingVO vo) throws Exception;

	/**
	 * 원천세을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 TxWithholdingVO
	 * @return 조회한 원천세
	 * @exception Exception
	 */
	TxWithholdingVO selectTxWithholding(TxWithholdingVO vo) throws Exception;

	/**
	 * 원천세 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 원천세 목록
	 * @exception Exception
	 */
	List<?> selectTxWithholdingList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 원천세 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 원천세 총 갯수
	 * @exception
	 */
	int selectTxWithholdingListTotCnt(CmmDefaultVO searchVO);

}
