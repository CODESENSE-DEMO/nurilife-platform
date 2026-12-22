package kr.co.nurilife.fis.tx.service.impl;

import java.util.List;

import kr.co.nurilife.fis.tx.service.TxWithholdingReconVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : TxWithholdingReconDAO.java
 * @Description : 원천세 대사에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.13     박지영         최초생성
 * @ 2020.01.21     임재현         CSR-2020-0425 예외처리 보완
 *
 * @author 누리생명 회계·결산시스템 개발팀 (박지영)
 * @since 2012.04.13
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("txWithholdingReconDAO")
public class TxWithholdingReconDAO extends EgovAbstractMapper {

	/**
	 * 원천세 대사을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 TxWithholdingReconVO
	 * @exception Exception
	 */
	public void insertTxWithholdingRecon(TxWithholdingReconVO vo) throws Exception {
		insert("txWithholdingReconDAO.insertTxWithholdingRecon", vo);
	}

	/**
	 * 원천세 대사을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 TxWithholdingReconVO
	 * @exception Exception
	 */
	public void updateTxWithholdingRecon(TxWithholdingReconVO vo) throws Exception {
		update("txWithholdingReconDAO.updateTxWithholdingRecon", vo);
	}

	/**
	 * 원천세 대사을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 TxWithholdingReconVO
	 * @exception Exception
	 */
	public void deleteTxWithholdingRecon(TxWithholdingReconVO vo) throws Exception {
		delete("txWithholdingReconDAO.deleteTxWithholdingRecon", vo);
	}

	/**
	 * 원천세 대사을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 TxWithholdingReconVO
	 * @return 조회한 원천세 대사
	 * @exception Exception
	 */
	public TxWithholdingReconVO selectTxWithholdingRecon(TxWithholdingReconVO vo) throws Exception {
		return (TxWithholdingReconVO) selectOne("txWithholdingReconDAO.selectTxWithholdingRecon", vo);
	}

	/**
	 * 원천세 대사 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 원천세 대사 목록
	 * @exception Exception
	 */
	public List<?> selectTxWithholdingReconList(CmmDefaultVO searchVO) throws Exception {
		return selectList("txWithholdingReconDAO.selectTxWithholdingReconList", searchVO);
	}

	/**
	 * 원천세 대사 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 원천세 대사 총 갯수
	 * @exception
	 */
	public int selectTxWithholdingReconListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("txWithholdingReconDAO.selectTxWithholdingReconListTotCnt", searchVO);
	}

}
