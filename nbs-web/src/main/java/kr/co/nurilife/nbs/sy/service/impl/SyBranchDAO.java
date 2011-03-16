package kr.co.nurilife.nbs.sy.service.impl;

import java.util.List;

import kr.co.nurilife.nbs.sy.service.SyBranchVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : SyBranchDAO.java
 * @Description : 지점에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.15     장혜린         최초생성
 * @ 2014.10.21     이정민         CSR-2014-0240 검색조건 기본값 변경
 * @ 2015.11.23     서준호         CSR-2015-0572 정렬순서 변경
 * @ 2017.01.23     장혜린         CSR-2017-0466 개인정보 마스킹 적용
 * @ 2018.02.09     서준호         CSR-2018-0314 신규 상품 대응
 *
 * @author 누리생명 신계약시스템 구축 TF (장혜린)
 * @since 2011.03.15
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("syBranchDAO")
public class SyBranchDAO extends EgovAbstractMapper {

	/**
	 * 지점을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 SyBranchVO
	 * @exception Exception
	 */
	public void insertSyBranch(SyBranchVO vo) throws Exception {
		insert("syBranchDAO.insertSyBranch", vo);
	}

	/**
	 * 지점을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 SyBranchVO
	 * @exception Exception
	 */
	public void updateSyBranch(SyBranchVO vo) throws Exception {
		update("syBranchDAO.updateSyBranch", vo);
	}

	/**
	 * 지점을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 SyBranchVO
	 * @exception Exception
	 */
	public void deleteSyBranch(SyBranchVO vo) throws Exception {
		delete("syBranchDAO.deleteSyBranch", vo);
	}

	/**
	 * 지점을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 SyBranchVO
	 * @return 조회한 지점
	 * @exception Exception
	 */
	public SyBranchVO selectSyBranch(SyBranchVO vo) throws Exception {
		return (SyBranchVO) selectOne("syBranchDAO.selectSyBranch", vo);
	}

	/**
	 * 지점 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 지점 목록
	 * @exception Exception
	 */
	public List<?> selectSyBranchList(CmmDefaultVO searchVO) throws Exception {
		return selectList("syBranchDAO.selectSyBranchList", searchVO);
	}

	/**
	 * 지점 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 지점 총 갯수
	 * @exception
	 */
	public int selectSyBranchListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("syBranchDAO.selectSyBranchListTotCnt", searchVO);
	}

}
