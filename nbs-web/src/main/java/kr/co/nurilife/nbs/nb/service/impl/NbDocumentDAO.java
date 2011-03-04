package kr.co.nurilife.nbs.nb.service.impl;

import java.util.List;

import kr.co.nurilife.nbs.nb.service.NbDocumentVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : NbDocumentDAO.java
 * @Description : 구비서류에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.02     신미경         최초생성
 *
 * @author 누리생명 신계약시스템 구축 TF (신미경)
 * @since 2011.03.02
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("nbDocumentDAO")
public class NbDocumentDAO extends EgovAbstractMapper {

	/**
	 * 구비서류을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 NbDocumentVO
	 * @exception Exception
	 */
	public void insertNbDocument(NbDocumentVO vo) throws Exception {
		insert("nbDocumentDAO.insertNbDocument", vo);
	}

	/**
	 * 구비서류을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 NbDocumentVO
	 * @exception Exception
	 */
	public void updateNbDocument(NbDocumentVO vo) throws Exception {
		update("nbDocumentDAO.updateNbDocument", vo);
	}

	/**
	 * 구비서류을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 NbDocumentVO
	 * @exception Exception
	 */
	public void deleteNbDocument(NbDocumentVO vo) throws Exception {
		delete("nbDocumentDAO.deleteNbDocument", vo);
	}

	/**
	 * 구비서류을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 NbDocumentVO
	 * @return 조회한 구비서류
	 * @exception Exception
	 */
	public NbDocumentVO selectNbDocument(NbDocumentVO vo) throws Exception {
		return (NbDocumentVO) selectOne("nbDocumentDAO.selectNbDocument", vo);
	}

	/**
	 * 구비서류 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 구비서류 목록
	 * @exception Exception
	 */
	public List<?> selectNbDocumentList(CmmDefaultVO searchVO) throws Exception {
		return selectList("nbDocumentDAO.selectNbDocumentList", searchVO);
	}

	/**
	 * 구비서류 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 구비서류 총 갯수
	 * @exception
	 */
	public int selectNbDocumentListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("nbDocumentDAO.selectNbDocumentListTotCnt", searchVO);
	}

}
