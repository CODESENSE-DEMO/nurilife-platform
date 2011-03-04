package kr.co.nurilife.nbs.nb.service.impl;

import java.util.List;

import kr.co.nurilife.nbs.nb.service.NbPayInfoVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : NbPayInfoDAO.java
 * @Description : 초회보험료납입에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.16     신미경         최초생성
 *
 * @author 누리생명 신계약시스템 구축 TF (신미경)
 * @since 2011.03.16
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("nbPayInfoDAO")
public class NbPayInfoDAO extends EgovAbstractMapper {

	/**
	 * 초회보험료납입을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 NbPayInfoVO
	 * @exception Exception
	 */
	public void insertNbPayInfo(NbPayInfoVO vo) throws Exception {
		insert("nbPayInfoDAO.insertNbPayInfo", vo);
	}

	/**
	 * 초회보험료납입을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 NbPayInfoVO
	 * @exception Exception
	 */
	public void updateNbPayInfo(NbPayInfoVO vo) throws Exception {
		update("nbPayInfoDAO.updateNbPayInfo", vo);
	}

	/**
	 * 초회보험료납입을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 NbPayInfoVO
	 * @exception Exception
	 */
	public void deleteNbPayInfo(NbPayInfoVO vo) throws Exception {
		delete("nbPayInfoDAO.deleteNbPayInfo", vo);
	}

	/**
	 * 초회보험료납입을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 NbPayInfoVO
	 * @return 조회한 초회보험료납입
	 * @exception Exception
	 */
	public NbPayInfoVO selectNbPayInfo(NbPayInfoVO vo) throws Exception {
		return (NbPayInfoVO) selectOne("nbPayInfoDAO.selectNbPayInfo", vo);
	}

	/**
	 * 초회보험료납입 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 초회보험료납입 목록
	 * @exception Exception
	 */
	public List<?> selectNbPayInfoList(CmmDefaultVO searchVO) throws Exception {
		return selectList("nbPayInfoDAO.selectNbPayInfoList", searchVO);
	}

	/**
	 * 초회보험료납입 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 초회보험료납입 총 갯수
	 * @exception
	 */
	public int selectNbPayInfoListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("nbPayInfoDAO.selectNbPayInfoListTotCnt", searchVO);
	}

}
