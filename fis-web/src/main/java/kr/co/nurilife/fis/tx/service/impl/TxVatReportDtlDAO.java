package kr.co.nurilife.fis.tx.service.impl;

import java.util.List;

import kr.co.nurilife.fis.tx.service.TxVatReportDtlVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : TxVatReportDtlDAO.java
 * @Description : 부가세신고 상세에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.16     권혁진         최초생성
 * @ 2013.01.08     권혁진         CSR-2013-0185 검색조건 기본값 변경
 * @ 2019.01.02     서준호         CSR-2019-0267 정렬순서 변경
 * @ 2024.01.11     서준호         CSR-2024-0713 페이징 오류 수정
 *
 * @author 누리생명 회계·결산시스템 개발팀 (권혁진)
 * @since 2012.04.16
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("txVatReportDtlDAO")
public class TxVatReportDtlDAO extends EgovAbstractMapper {

	/**
	 * 부가세신고 상세을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 TxVatReportDtlVO
	 * @exception Exception
	 */
	public void insertTxVatReportDtl(TxVatReportDtlVO vo) throws Exception {
		insert("txVatReportDtlDAO.insertTxVatReportDtl", vo);
	}

	/**
	 * 부가세신고 상세을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 TxVatReportDtlVO
	 * @exception Exception
	 */
	public void updateTxVatReportDtl(TxVatReportDtlVO vo) throws Exception {
		update("txVatReportDtlDAO.updateTxVatReportDtl", vo);
	}

	/**
	 * 부가세신고 상세을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 TxVatReportDtlVO
	 * @exception Exception
	 */
	public void deleteTxVatReportDtl(TxVatReportDtlVO vo) throws Exception {
		delete("txVatReportDtlDAO.deleteTxVatReportDtl", vo);
	}

	/**
	 * 부가세신고 상세을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 TxVatReportDtlVO
	 * @return 조회한 부가세신고 상세
	 * @exception Exception
	 */
	public TxVatReportDtlVO selectTxVatReportDtl(TxVatReportDtlVO vo) throws Exception {
		return (TxVatReportDtlVO) selectOne("txVatReportDtlDAO.selectTxVatReportDtl", vo);
	}

	/**
	 * 부가세신고 상세 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 부가세신고 상세 목록
	 * @exception Exception
	 */
	public List<?> selectTxVatReportDtlList(CmmDefaultVO searchVO) throws Exception {
		return selectList("txVatReportDtlDAO.selectTxVatReportDtlList", searchVO);
	}

	/**
	 * 부가세신고 상세 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 부가세신고 상세 총 갯수
	 * @exception
	 */
	public int selectTxVatReportDtlListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("txVatReportDtlDAO.selectTxVatReportDtlListTotCnt", searchVO);
	}

}
