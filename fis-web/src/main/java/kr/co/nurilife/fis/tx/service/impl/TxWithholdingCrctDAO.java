package kr.co.nurilife.fis.tx.service.impl;

import java.util.List;

import kr.co.nurilife.fis.tx.service.TxWithholdingCrctVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : TxWithholdingCrctDAO.java
 * @Description : 원천세 정정에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.22     오지은         최초생성
 * @ 2013.03.08     강민호         CSR-2013-0670 정렬순서 변경
 * @ 2020.10.19     황보람         CSR-2020-0149 금감원 지적사항 반영
 * @ 2024.11.05     박지영         CSR-2024-0363 컬럼 추가에 따른 수정
 *
 * @author 누리생명 회계·결산시스템 개발팀 (오지은)
 * @since 2012.04.22
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("txWithholdingCrctDAO")
public class TxWithholdingCrctDAO extends EgovAbstractMapper {

	/**
	 * 원천세 정정을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 TxWithholdingCrctVO
	 * @exception Exception
	 */
	public void insertTxWithholdingCrct(TxWithholdingCrctVO vo) throws Exception {
		insert("txWithholdingCrctDAO.insertTxWithholdingCrct", vo);
	}

	/**
	 * 원천세 정정을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 TxWithholdingCrctVO
	 * @exception Exception
	 */
	public void updateTxWithholdingCrct(TxWithholdingCrctVO vo) throws Exception {
		update("txWithholdingCrctDAO.updateTxWithholdingCrct", vo);
	}

	/**
	 * 원천세 정정을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 TxWithholdingCrctVO
	 * @exception Exception
	 */
	public void deleteTxWithholdingCrct(TxWithholdingCrctVO vo) throws Exception {
		delete("txWithholdingCrctDAO.deleteTxWithholdingCrct", vo);
	}

	/**
	 * 원천세 정정을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 TxWithholdingCrctVO
	 * @return 조회한 원천세 정정
	 * @exception Exception
	 */
	public TxWithholdingCrctVO selectTxWithholdingCrct(TxWithholdingCrctVO vo) throws Exception {
		return (TxWithholdingCrctVO) selectOne("txWithholdingCrctDAO.selectTxWithholdingCrct", vo);
	}

	/**
	 * 원천세 정정 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 원천세 정정 목록
	 * @exception Exception
	 */
	public List<?> selectTxWithholdingCrctList(CmmDefaultVO searchVO) throws Exception {
		return selectList("txWithholdingCrctDAO.selectTxWithholdingCrctList", searchVO);
	}

	/**
	 * 원천세 정정 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 원천세 정정 총 갯수
	 * @exception
	 */
	public int selectTxWithholdingCrctListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("txWithholdingCrctDAO.selectTxWithholdingCrctListTotCnt", searchVO);
	}

}
