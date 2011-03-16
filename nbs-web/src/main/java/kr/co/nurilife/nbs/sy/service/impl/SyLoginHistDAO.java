package kr.co.nurilife.nbs.sy.service.impl;

import java.util.List;

import kr.co.nurilife.nbs.sy.service.SyLoginHistVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : SyLoginHistDAO.java
 * @Description : 접속이력에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.24     강민호         최초생성
 * @ 2021.12.14     박지영         CSR-2021-0201 권한 체크 추가
 *
 * @author 누리생명 신계약시스템 구축 TF (강민호)
 * @since 2011.03.24
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("syLoginHistDAO")
public class SyLoginHistDAO extends EgovAbstractMapper {

	/**
	 * 접속이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 SyLoginHistVO
	 * @exception Exception
	 */
	public void insertSyLoginHist(SyLoginHistVO vo) throws Exception {
		insert("syLoginHistDAO.insertSyLoginHist", vo);
	}

	/**
	 * 접속이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 SyLoginHistVO
	 * @exception Exception
	 */
	public void updateSyLoginHist(SyLoginHistVO vo) throws Exception {
		update("syLoginHistDAO.updateSyLoginHist", vo);
	}

	/**
	 * 접속이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 SyLoginHistVO
	 * @exception Exception
	 */
	public void deleteSyLoginHist(SyLoginHistVO vo) throws Exception {
		delete("syLoginHistDAO.deleteSyLoginHist", vo);
	}

	/**
	 * 접속이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 SyLoginHistVO
	 * @return 조회한 접속이력
	 * @exception Exception
	 */
	public SyLoginHistVO selectSyLoginHist(SyLoginHistVO vo) throws Exception {
		return (SyLoginHistVO) selectOne("syLoginHistDAO.selectSyLoginHist", vo);
	}

	/**
	 * 접속이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 접속이력 목록
	 * @exception Exception
	 */
	public List<?> selectSyLoginHistList(CmmDefaultVO searchVO) throws Exception {
		return selectList("syLoginHistDAO.selectSyLoginHistList", searchVO);
	}

	/**
	 * 접속이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 접속이력 총 갯수
	 * @exception
	 */
	public int selectSyLoginHistListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("syLoginHistDAO.selectSyLoginHistListTotCnt", searchVO);
	}

}
