package kr.co.nurilife.fis.tx.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : TxWithholdingMonClsService.java
 * @Description : 원천세 월마감 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.09     서준호         최초생성
 *
 * @author 누리생명 회계·결산시스템 개발팀 (서준호)
 * @since 2012.04.09
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface TxWithholdingMonClsService {

	/**
	 * 원천세 월마감을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 TxWithholdingMonClsVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertTxWithholdingMonCls(TxWithholdingMonClsVO vo) throws Exception;

	/**
	 * 원천세 월마감을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 TxWithholdingMonClsVO
	 * @return void형
	 * @exception Exception
	 */
	void updateTxWithholdingMonCls(TxWithholdingMonClsVO vo) throws Exception;

	/**
	 * 원천세 월마감을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 TxWithholdingMonClsVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteTxWithholdingMonCls(TxWithholdingMonClsVO vo) throws Exception;

	/**
	 * 원천세 월마감을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 TxWithholdingMonClsVO
	 * @return 조회한 원천세 월마감
	 * @exception Exception
	 */
	TxWithholdingMonClsVO selectTxWithholdingMonCls(TxWithholdingMonClsVO vo) throws Exception;

	/**
	 * 원천세 월마감 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 원천세 월마감 목록
	 * @exception Exception
	 */
	List<?> selectTxWithholdingMonClsList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 원천세 월마감 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 원천세 월마감 총 갯수
	 * @exception
	 */
	int selectTxWithholdingMonClsListTotCnt(CmmDefaultVO searchVO);

}
