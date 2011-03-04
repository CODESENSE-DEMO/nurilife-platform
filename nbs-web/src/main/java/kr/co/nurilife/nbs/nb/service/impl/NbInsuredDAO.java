package kr.co.nurilife.nbs.nb.service.impl;

import java.util.List;

import kr.co.nurilife.nbs.nb.service.NbInsuredVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : NbInsuredDAO.java
 * @Description : 피보험자에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.05     장혜린         최초생성
 * @ 2019.07.22     조은비         CSR-2019-0633 컬럼 추가에 따른 수정
 *
 * @author 누리생명 신계약시스템 구축 TF (장혜린)
 * @since 2011.03.05
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("nbInsuredDAO")
public class NbInsuredDAO extends EgovAbstractMapper {

	/**
	 * 피보험자을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 NbInsuredVO
	 * @exception Exception
	 */
	public void insertNbInsured(NbInsuredVO vo) throws Exception {
		insert("nbInsuredDAO.insertNbInsured", vo);
	}

	/**
	 * 피보험자을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 NbInsuredVO
	 * @exception Exception
	 */
	public void updateNbInsured(NbInsuredVO vo) throws Exception {
		update("nbInsuredDAO.updateNbInsured", vo);
	}

	/**
	 * 피보험자을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 NbInsuredVO
	 * @exception Exception
	 */
	public void deleteNbInsured(NbInsuredVO vo) throws Exception {
		delete("nbInsuredDAO.deleteNbInsured", vo);
	}

	/**
	 * 피보험자을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 NbInsuredVO
	 * @return 조회한 피보험자
	 * @exception Exception
	 */
	public NbInsuredVO selectNbInsured(NbInsuredVO vo) throws Exception {
		return (NbInsuredVO) selectOne("nbInsuredDAO.selectNbInsured", vo);
	}

	/**
	 * 피보험자 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 피보험자 목록
	 * @exception Exception
	 */
	public List<?> selectNbInsuredList(CmmDefaultVO searchVO) throws Exception {
		return selectList("nbInsuredDAO.selectNbInsuredList", searchVO);
	}

	/**
	 * 피보험자 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 피보험자 총 갯수
	 * @exception
	 */
	public int selectNbInsuredListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("nbInsuredDAO.selectNbInsuredListTotCnt", searchVO);
	}

}
