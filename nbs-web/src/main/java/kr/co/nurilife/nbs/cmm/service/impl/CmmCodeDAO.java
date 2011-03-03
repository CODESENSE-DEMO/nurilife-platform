package kr.co.nurilife.nbs.cmm.service.impl;

import java.util.List;

import kr.co.nurilife.nbs.cmm.service.CmmCodeVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : CmmCodeDAO.java
 * @Description : 공통코드그룹에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.15     서준호         최초생성
 *
 * @author 누리생명 신계약시스템 구축 TF (서준호)
 * @since 2011.03.15
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("cmmCodeDAO")
public class CmmCodeDAO extends EgovAbstractMapper {

	/**
	 * 공통코드그룹을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CmmCodeVO
	 * @exception Exception
	 */
	public void insertCmmCode(CmmCodeVO vo) throws Exception {
		insert("cmmCodeDAO.insertCmmCode", vo);
	}

	/**
	 * 공통코드그룹을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CmmCodeVO
	 * @exception Exception
	 */
	public void updateCmmCode(CmmCodeVO vo) throws Exception {
		update("cmmCodeDAO.updateCmmCode", vo);
	}

	/**
	 * 공통코드그룹을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CmmCodeVO
	 * @exception Exception
	 */
	public void deleteCmmCode(CmmCodeVO vo) throws Exception {
		delete("cmmCodeDAO.deleteCmmCode", vo);
	}

	/**
	 * 공통코드그룹을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CmmCodeVO
	 * @return 조회한 공통코드그룹
	 * @exception Exception
	 */
	public CmmCodeVO selectCmmCode(CmmCodeVO vo) throws Exception {
		return (CmmCodeVO) selectOne("cmmCodeDAO.selectCmmCode", vo);
	}

	/**
	 * 공통코드그룹 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 공통코드그룹 목록
	 * @exception Exception
	 */
	public List<?> selectCmmCodeList(CmmDefaultVO searchVO) throws Exception {
		return selectList("cmmCodeDAO.selectCmmCodeList", searchVO);
	}

	/**
	 * 공통코드그룹 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 공통코드그룹 총 갯수
	 * @exception
	 */
	public int selectCmmCodeListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("cmmCodeDAO.selectCmmCodeListTotCnt", searchVO);
	}

}
