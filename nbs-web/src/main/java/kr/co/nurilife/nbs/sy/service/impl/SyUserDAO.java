package kr.co.nurilife.nbs.sy.service.impl;

import java.util.List;

import kr.co.nurilife.nbs.sy.service.SyUserVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : SyUserDAO.java
 * @Description : 사용자에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.08     박지영         최초생성
 * @ 2014.05.10     강민호         CSR-2014-0475 페이징 오류 수정
 * @ 2015.11.26     한승우         CSR-2015-0482 페이징 오류 수정
 * @ 2017.02.12     서준호         CSR-2017-0042 컬럼 추가에 따른 수정
 * @ 2020.07.09     오지은         CSR-2020-0353 불필요 로그 정리
 *
 * @author 누리생명 신계약시스템 구축 TF (박지영)
 * @since 2011.03.08
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("syUserDAO")
public class SyUserDAO extends EgovAbstractMapper {

	/**
	 * 사용자을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 SyUserVO
	 * @exception Exception
	 */
	public void insertSyUser(SyUserVO vo) throws Exception {
		insert("syUserDAO.insertSyUser", vo);
	}

	/**
	 * 사용자을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 SyUserVO
	 * @exception Exception
	 */
	public void updateSyUser(SyUserVO vo) throws Exception {
		update("syUserDAO.updateSyUser", vo);
	}

	/**
	 * 사용자을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 SyUserVO
	 * @exception Exception
	 */
	public void deleteSyUser(SyUserVO vo) throws Exception {
		delete("syUserDAO.deleteSyUser", vo);
	}

	/**
	 * 사용자을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 SyUserVO
	 * @return 조회한 사용자
	 * @exception Exception
	 */
	public SyUserVO selectSyUser(SyUserVO vo) throws Exception {
		return (SyUserVO) selectOne("syUserDAO.selectSyUser", vo);
	}

	/**
	 * 사용자 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 사용자 목록
	 * @exception Exception
	 */
	public List<?> selectSyUserList(CmmDefaultVO searchVO) throws Exception {
		return selectList("syUserDAO.selectSyUserList", searchVO);
	}

	/**
	 * 사용자 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 사용자 총 갯수
	 * @exception
	 */
	public int selectSyUserListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("syUserDAO.selectSyUserListTotCnt", searchVO);
	}

}
