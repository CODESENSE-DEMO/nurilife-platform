package kr.co.nurilife.nbs.nb.service.impl;

import java.util.List;

import kr.co.nurilife.nbs.nb.service.NbDisclosureVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : NbDisclosureDAO.java
 * @Description : 고지사항에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.22     정수진         최초생성
 *
 * @author 누리생명 신계약시스템 구축 TF (정수진)
 * @since 2011.03.22
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("nbDisclosureDAO")
public class NbDisclosureDAO extends EgovAbstractMapper {

	/**
	 * 고지사항을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 NbDisclosureVO
	 * @exception Exception
	 */
	public void insertNbDisclosure(NbDisclosureVO vo) throws Exception {
		insert("nbDisclosureDAO.insertNbDisclosure", vo);
	}

	/**
	 * 고지사항을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 NbDisclosureVO
	 * @exception Exception
	 */
	public void updateNbDisclosure(NbDisclosureVO vo) throws Exception {
		update("nbDisclosureDAO.updateNbDisclosure", vo);
	}

	/**
	 * 고지사항을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 NbDisclosureVO
	 * @exception Exception
	 */
	public void deleteNbDisclosure(NbDisclosureVO vo) throws Exception {
		delete("nbDisclosureDAO.deleteNbDisclosure", vo);
	}

	/**
	 * 고지사항을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 NbDisclosureVO
	 * @return 조회한 고지사항
	 * @exception Exception
	 */
	public NbDisclosureVO selectNbDisclosure(NbDisclosureVO vo) throws Exception {
		return (NbDisclosureVO) selectOne("nbDisclosureDAO.selectNbDisclosure", vo);
	}

	/**
	 * 고지사항 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 고지사항 목록
	 * @exception Exception
	 */
	public List<?> selectNbDisclosureList(CmmDefaultVO searchVO) throws Exception {
		return selectList("nbDisclosureDAO.selectNbDisclosureList", searchVO);
	}

	/**
	 * 고지사항 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 고지사항 총 갯수
	 * @exception
	 */
	public int selectNbDisclosureListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("nbDisclosureDAO.selectNbDisclosureListTotCnt", searchVO);
	}

}
