package kr.co.nurilife.nbs.pd.service.impl;

import java.util.List;

import kr.co.nurilife.nbs.pd.service.PdRateVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : PdRateDAO.java
 * @Description : 보험료율에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.19     정수진         최초생성
 *
 * @author 누리생명 신계약시스템 구축 TF (정수진)
 * @since 2011.03.19
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("pdRateDAO")
public class PdRateDAO extends EgovAbstractMapper {

	/**
	 * 보험료율을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 PdRateVO
	 * @exception Exception
	 */
	public void insertPdRate(PdRateVO vo) throws Exception {
		insert("pdRateDAO.insertPdRate", vo);
	}

	/**
	 * 보험료율을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 PdRateVO
	 * @exception Exception
	 */
	public void updatePdRate(PdRateVO vo) throws Exception {
		update("pdRateDAO.updatePdRate", vo);
	}

	/**
	 * 보험료율을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 PdRateVO
	 * @exception Exception
	 */
	public void deletePdRate(PdRateVO vo) throws Exception {
		delete("pdRateDAO.deletePdRate", vo);
	}

	/**
	 * 보험료율을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PdRateVO
	 * @return 조회한 보험료율
	 * @exception Exception
	 */
	public PdRateVO selectPdRate(PdRateVO vo) throws Exception {
		return (PdRateVO) selectOne("pdRateDAO.selectPdRate", vo);
	}

	/**
	 * 보험료율 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 보험료율 목록
	 * @exception Exception
	 */
	public List<?> selectPdRateList(CmmDefaultVO searchVO) throws Exception {
		return selectList("pdRateDAO.selectPdRateList", searchVO);
	}

	/**
	 * 보험료율 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 보험료율 총 갯수
	 * @exception
	 */
	public int selectPdRateListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("pdRateDAO.selectPdRateListTotCnt", searchVO);
	}

}
