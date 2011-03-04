package kr.co.nurilife.nbs.nb.service.impl;

import java.util.List;

import kr.co.nurilife.nbs.nb.service.NbBeneficiaryVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : NbBeneficiaryDAO.java
 * @Description : 수익자에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.23     장혜린         최초생성
 *
 * @author 누리생명 신계약시스템 구축 TF (장혜린)
 * @since 2011.03.23
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("nbBeneficiaryDAO")
public class NbBeneficiaryDAO extends EgovAbstractMapper {

	/**
	 * 수익자을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 NbBeneficiaryVO
	 * @exception Exception
	 */
	public void insertNbBeneficiary(NbBeneficiaryVO vo) throws Exception {
		insert("nbBeneficiaryDAO.insertNbBeneficiary", vo);
	}

	/**
	 * 수익자을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 NbBeneficiaryVO
	 * @exception Exception
	 */
	public void updateNbBeneficiary(NbBeneficiaryVO vo) throws Exception {
		update("nbBeneficiaryDAO.updateNbBeneficiary", vo);
	}

	/**
	 * 수익자을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 NbBeneficiaryVO
	 * @exception Exception
	 */
	public void deleteNbBeneficiary(NbBeneficiaryVO vo) throws Exception {
		delete("nbBeneficiaryDAO.deleteNbBeneficiary", vo);
	}

	/**
	 * 수익자을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 NbBeneficiaryVO
	 * @return 조회한 수익자
	 * @exception Exception
	 */
	public NbBeneficiaryVO selectNbBeneficiary(NbBeneficiaryVO vo) throws Exception {
		return (NbBeneficiaryVO) selectOne("nbBeneficiaryDAO.selectNbBeneficiary", vo);
	}

	/**
	 * 수익자 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 수익자 목록
	 * @exception Exception
	 */
	public List<?> selectNbBeneficiaryList(CmmDefaultVO searchVO) throws Exception {
		return selectList("nbBeneficiaryDAO.selectNbBeneficiaryList", searchVO);
	}

	/**
	 * 수익자 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 수익자 총 갯수
	 * @exception
	 */
	public int selectNbBeneficiaryListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("nbBeneficiaryDAO.selectNbBeneficiaryListTotCnt", searchVO);
	}

}
