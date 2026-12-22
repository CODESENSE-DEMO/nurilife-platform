package kr.co.nurilife.fis.tx.service.impl;

import java.util.List;

import kr.co.nurilife.fis.tx.service.TxWithholdingVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : TxWithholdingDAO.java
 * @Description : 원천세에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.22     이정민         최초생성
 *
 * @author 누리생명 회계·결산시스템 개발팀 (이정민)
 * @since 2012.04.22
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("txWithholdingDAO")
public class TxWithholdingDAO extends EgovAbstractMapper {

	/**
	 * 원천세을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 TxWithholdingVO
	 * @exception Exception
	 */
	public void insertTxWithholding(TxWithholdingVO vo) throws Exception {
		insert("txWithholdingDAO.insertTxWithholding", vo);
	}

	/**
	 * 원천세을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 TxWithholdingVO
	 * @exception Exception
	 */
	public void updateTxWithholding(TxWithholdingVO vo) throws Exception {
		update("txWithholdingDAO.updateTxWithholding", vo);
	}

	/**
	 * 원천세을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 TxWithholdingVO
	 * @exception Exception
	 */
	public void deleteTxWithholding(TxWithholdingVO vo) throws Exception {
		delete("txWithholdingDAO.deleteTxWithholding", vo);
	}

	/**
	 * 원천세을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 TxWithholdingVO
	 * @return 조회한 원천세
	 * @exception Exception
	 */
	public TxWithholdingVO selectTxWithholding(TxWithholdingVO vo) throws Exception {
		return (TxWithholdingVO) selectOne("txWithholdingDAO.selectTxWithholding", vo);
	}

	/**
	 * 원천세 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 원천세 목록
	 * @exception Exception
	 */
	public List<?> selectTxWithholdingList(CmmDefaultVO searchVO) throws Exception {
		return selectList("txWithholdingDAO.selectTxWithholdingList", searchVO);
	}

	/**
	 * 원천세 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 원천세 총 갯수
	 * @exception
	 */
	public int selectTxWithholdingListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("txWithholdingDAO.selectTxWithholdingListTotCnt", searchVO);
	}

}
