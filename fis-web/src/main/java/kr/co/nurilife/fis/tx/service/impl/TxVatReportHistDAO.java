package kr.co.nurilife.fis.tx.service.impl;

import java.util.List;

import kr.co.nurilife.fis.tx.service.TxVatReportHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : TxVatReportHistDAO.java
 * @Description : 부가세신고 변경이력에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.04     조은비         최초생성
 * @ 2020.06.06     윤태식         CSR-2020-0899 권한 체크 추가
 * @ 2022.03.07     이정민         CSR-2022-0207 화면 항목 변경
 * @ 2023.06.22     서준호         CSR-2023-0485 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 회계·결산시스템 개발팀 (조은비)
 * @since 2012.04.04
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("txVatReportHistDAO")
public class TxVatReportHistDAO extends EgovAbstractMapper {

	/**
	 * 부가세신고 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 TxVatReportHistVO
	 * @exception Exception
	 */
	public void insertTxVatReportHist(TxVatReportHistVO vo) throws Exception {
		insert("txVatReportHistDAO.insertTxVatReportHist", vo);
	}

	/**
	 * 부가세신고 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 TxVatReportHistVO
	 * @exception Exception
	 */
	public void updateTxVatReportHist(TxVatReportHistVO vo) throws Exception {
		update("txVatReportHistDAO.updateTxVatReportHist", vo);
	}

	/**
	 * 부가세신고 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 TxVatReportHistVO
	 * @exception Exception
	 */
	public void deleteTxVatReportHist(TxVatReportHistVO vo) throws Exception {
		delete("txVatReportHistDAO.deleteTxVatReportHist", vo);
	}

	/**
	 * 부가세신고 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 TxVatReportHistVO
	 * @return 조회한 부가세신고 변경이력
	 * @exception Exception
	 */
	public TxVatReportHistVO selectTxVatReportHist(TxVatReportHistVO vo) throws Exception {
		return (TxVatReportHistVO) selectOne("txVatReportHistDAO.selectTxVatReportHist", vo);
	}

	/**
	 * 부가세신고 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 부가세신고 변경이력 목록
	 * @exception Exception
	 */
	public List<?> selectTxVatReportHistList(CmmDefaultVO searchVO) throws Exception {
		return selectList("txVatReportHistDAO.selectTxVatReportHistList", searchVO);
	}

	/**
	 * 부가세신고 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 부가세신고 변경이력 총 갯수
	 * @exception
	 */
	public int selectTxVatReportHistListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("txVatReportHistDAO.selectTxVatReportHistListTotCnt", searchVO);
	}

}
