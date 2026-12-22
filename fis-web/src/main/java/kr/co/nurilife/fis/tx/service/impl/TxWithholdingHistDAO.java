package kr.co.nurilife.fis.tx.service.impl;

import java.util.List;

import kr.co.nurilife.fis.tx.service.TxWithholdingHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : TxWithholdingHistDAO.java
 * @Description : 원천세 변경이력에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.21     강민호         최초생성
 * @ 2013.06.01     권혁진         CSR-2013-0184 금감원 지적사항 반영
 * @ 2015.12.04     임재현         CSR-2015-0692 검색조건 기본값 변경
 * @ 2021.11.21     윤태식         CSR-2021-0657 성능 개선(인덱스 힌트 추가)
 * @ 2023.12.17     황보람         CSR-2023-0435 상품 개정 반영
 *
 * @author 누리생명 회계·결산시스템 개발팀 (강민호)
 * @since 2012.04.21
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("txWithholdingHistDAO")
public class TxWithholdingHistDAO extends EgovAbstractMapper {

	/**
	 * 원천세 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 TxWithholdingHistVO
	 * @exception Exception
	 */
	public void insertTxWithholdingHist(TxWithholdingHistVO vo) throws Exception {
		insert("txWithholdingHistDAO.insertTxWithholdingHist", vo);
	}

	/**
	 * 원천세 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 TxWithholdingHistVO
	 * @exception Exception
	 */
	public void updateTxWithholdingHist(TxWithholdingHistVO vo) throws Exception {
		update("txWithholdingHistDAO.updateTxWithholdingHist", vo);
	}

	/**
	 * 원천세 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 TxWithholdingHistVO
	 * @exception Exception
	 */
	public void deleteTxWithholdingHist(TxWithholdingHistVO vo) throws Exception {
		delete("txWithholdingHistDAO.deleteTxWithholdingHist", vo);
	}

	/**
	 * 원천세 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 TxWithholdingHistVO
	 * @return 조회한 원천세 변경이력
	 * @exception Exception
	 */
	public TxWithholdingHistVO selectTxWithholdingHist(TxWithholdingHistVO vo) throws Exception {
		return (TxWithholdingHistVO) selectOne("txWithholdingHistDAO.selectTxWithholdingHist", vo);
	}

	/**
	 * 원천세 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 원천세 변경이력 목록
	 * @exception Exception
	 */
	public List<?> selectTxWithholdingHistList(CmmDefaultVO searchVO) throws Exception {
		return selectList("txWithholdingHistDAO.selectTxWithholdingHistList", searchVO);
	}

	/**
	 * 원천세 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 원천세 변경이력 총 갯수
	 * @exception
	 */
	public int selectTxWithholdingHistListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("txWithholdingHistDAO.selectTxWithholdingHistListTotCnt", searchVO);
	}

}
