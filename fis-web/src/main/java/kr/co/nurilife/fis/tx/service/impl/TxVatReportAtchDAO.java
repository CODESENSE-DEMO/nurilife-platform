package kr.co.nurilife.fis.tx.service.impl;

import java.util.List;

import kr.co.nurilife.fis.tx.service.TxVatReportAtchVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : TxVatReportAtchDAO.java
 * @Description : 부가세신고 첨부에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.14     신미경         최초생성
 * @ 2015.01.09     황보람         CSR-2015-0794 정렬순서 변경
 * @ 2017.04.20     조은비         CSR-2017-0878 검색조건 기본값 변경
 * @ 2017.12.12     한승우         CSR-2017-0424 권한 체크 추가
 * @ 2023.06.06     서준호         CSR-2023-0215 예외처리 보완
 *
 * @author 누리생명 회계·결산시스템 개발팀 (신미경)
 * @since 2012.04.14
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("txVatReportAtchDAO")
public class TxVatReportAtchDAO extends EgovAbstractMapper {

	/**
	 * 부가세신고 첨부을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 TxVatReportAtchVO
	 * @exception Exception
	 */
	public void insertTxVatReportAtch(TxVatReportAtchVO vo) throws Exception {
		insert("txVatReportAtchDAO.insertTxVatReportAtch", vo);
	}

	/**
	 * 부가세신고 첨부을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 TxVatReportAtchVO
	 * @exception Exception
	 */
	public void updateTxVatReportAtch(TxVatReportAtchVO vo) throws Exception {
		update("txVatReportAtchDAO.updateTxVatReportAtch", vo);
	}

	/**
	 * 부가세신고 첨부을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 TxVatReportAtchVO
	 * @exception Exception
	 */
	public void deleteTxVatReportAtch(TxVatReportAtchVO vo) throws Exception {
		delete("txVatReportAtchDAO.deleteTxVatReportAtch", vo);
	}

	/**
	 * 부가세신고 첨부을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 TxVatReportAtchVO
	 * @return 조회한 부가세신고 첨부
	 * @exception Exception
	 */
	public TxVatReportAtchVO selectTxVatReportAtch(TxVatReportAtchVO vo) throws Exception {
		return (TxVatReportAtchVO) selectOne("txVatReportAtchDAO.selectTxVatReportAtch", vo);
	}

	/**
	 * 부가세신고 첨부 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 부가세신고 첨부 목록
	 * @exception Exception
	 */
	public List<?> selectTxVatReportAtchList(CmmDefaultVO searchVO) throws Exception {
		return selectList("txVatReportAtchDAO.selectTxVatReportAtchList", searchVO);
	}

	/**
	 * 부가세신고 첨부 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 부가세신고 첨부 총 갯수
	 * @exception
	 */
	public int selectTxVatReportAtchListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("txVatReportAtchDAO.selectTxVatReportAtchListTotCnt", searchVO);
	}

}
