package kr.co.nurilife.fis.tx.service.impl;

import java.util.List;

import kr.co.nurilife.fis.tx.service.TxVatReportVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : TxVatReportDAO.java
 * @Description : 부가세신고에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.27     이정민         최초생성
 * @ 2015.08.09     장혜린         CSR-2015-0773 예외처리 보완
 * @ 2017.11.02     김성훈         CSR-2017-0112 금감원 지적사항 반영
 * @ 2018.12.12     조은비         CSR-2018-0366 검색조건 기본값 변경
 *
 * @author 누리생명 회계·결산시스템 개발팀 (이정민)
 * @since 2012.04.27
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("txVatReportDAO")
public class TxVatReportDAO extends EgovAbstractMapper {

	/**
	 * 부가세신고을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 TxVatReportVO
	 * @exception Exception
	 */
	public void insertTxVatReport(TxVatReportVO vo) throws Exception {
		insert("txVatReportDAO.insertTxVatReport", vo);
	}

	/**
	 * 부가세신고을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 TxVatReportVO
	 * @exception Exception
	 */
	public void updateTxVatReport(TxVatReportVO vo) throws Exception {
		update("txVatReportDAO.updateTxVatReport", vo);
	}

	/**
	 * 부가세신고을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 TxVatReportVO
	 * @exception Exception
	 */
	public void deleteTxVatReport(TxVatReportVO vo) throws Exception {
		delete("txVatReportDAO.deleteTxVatReport", vo);
	}

	/**
	 * 부가세신고을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 TxVatReportVO
	 * @return 조회한 부가세신고
	 * @exception Exception
	 */
	public TxVatReportVO selectTxVatReport(TxVatReportVO vo) throws Exception {
		return (TxVatReportVO) selectOne("txVatReportDAO.selectTxVatReport", vo);
	}

	/**
	 * 부가세신고 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 부가세신고 목록
	 * @exception Exception
	 */
	public List<?> selectTxVatReportList(CmmDefaultVO searchVO) throws Exception {
		return selectList("txVatReportDAO.selectTxVatReportList", searchVO);
	}

	/**
	 * 부가세신고 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 부가세신고 총 갯수
	 * @exception
	 */
	public int selectTxVatReportListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("txVatReportDAO.selectTxVatReportListTotCnt", searchVO);
	}

}
