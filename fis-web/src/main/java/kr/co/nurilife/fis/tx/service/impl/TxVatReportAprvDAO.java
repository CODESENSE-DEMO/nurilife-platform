package kr.co.nurilife.fis.tx.service.impl;

import java.util.List;

import kr.co.nurilife.fis.tx.service.TxVatReportAprvVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : TxVatReportAprvDAO.java
 * @Description : 부가세신고 결재에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.24     서준호         최초생성
 * @ 2013.08.12     윤태식         CSR-2013-0009 조회조건 추가
 * @ 2016.09.09     오지은         CSR-2016-0413 정렬순서 변경
 * @ 2017.07.18     박지영         CSR-2017-0271 페이징 오류 수정
 *
 * @author 누리생명 회계·결산시스템 개발팀 (서준호)
 * @since 2012.04.24
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("txVatReportAprvDAO")
public class TxVatReportAprvDAO extends EgovAbstractMapper {

	/**
	 * 부가세신고 결재을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 TxVatReportAprvVO
	 * @exception Exception
	 */
	public void insertTxVatReportAprv(TxVatReportAprvVO vo) throws Exception {
		insert("txVatReportAprvDAO.insertTxVatReportAprv", vo);
	}

	/**
	 * 부가세신고 결재을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 TxVatReportAprvVO
	 * @exception Exception
	 */
	public void updateTxVatReportAprv(TxVatReportAprvVO vo) throws Exception {
		update("txVatReportAprvDAO.updateTxVatReportAprv", vo);
	}

	/**
	 * 부가세신고 결재을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 TxVatReportAprvVO
	 * @exception Exception
	 */
	public void deleteTxVatReportAprv(TxVatReportAprvVO vo) throws Exception {
		delete("txVatReportAprvDAO.deleteTxVatReportAprv", vo);
	}

	/**
	 * 부가세신고 결재을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 TxVatReportAprvVO
	 * @return 조회한 부가세신고 결재
	 * @exception Exception
	 */
	public TxVatReportAprvVO selectTxVatReportAprv(TxVatReportAprvVO vo) throws Exception {
		return (TxVatReportAprvVO) selectOne("txVatReportAprvDAO.selectTxVatReportAprv", vo);
	}

	/**
	 * 부가세신고 결재 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 부가세신고 결재 목록
	 * @exception Exception
	 */
	public List<?> selectTxVatReportAprvList(CmmDefaultVO searchVO) throws Exception {
		return selectList("txVatReportAprvDAO.selectTxVatReportAprvList", searchVO);
	}

	/**
	 * 부가세신고 결재 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 부가세신고 결재 총 갯수
	 * @exception
	 */
	public int selectTxVatReportAprvListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("txVatReportAprvDAO.selectTxVatReportAprvListTotCnt", searchVO);
	}

}
