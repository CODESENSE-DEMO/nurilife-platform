package kr.co.nurilife.nbs.uw.service.impl;

import java.util.List;

import kr.co.nurilife.nbs.uw.service.UwAuthorityVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : UwAuthorityDAO.java
 * @Description : 심사권한에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.27     김성훈         최초생성
 * @ 2022.01.13     정수진         CSR-2022-0248 개인정보 마스킹 적용
 *
 * @author 누리생명 신계약시스템 구축 TF (김성훈)
 * @since 2011.03.27
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("uwAuthorityDAO")
public class UwAuthorityDAO extends EgovAbstractMapper {

	/**
	 * 심사권한을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 UwAuthorityVO
	 * @exception Exception
	 */
	public void insertUwAuthority(UwAuthorityVO vo) throws Exception {
		insert("uwAuthorityDAO.insertUwAuthority", vo);
	}

	/**
	 * 심사권한을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 UwAuthorityVO
	 * @exception Exception
	 */
	public void updateUwAuthority(UwAuthorityVO vo) throws Exception {
		update("uwAuthorityDAO.updateUwAuthority", vo);
	}

	/**
	 * 심사권한을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 UwAuthorityVO
	 * @exception Exception
	 */
	public void deleteUwAuthority(UwAuthorityVO vo) throws Exception {
		delete("uwAuthorityDAO.deleteUwAuthority", vo);
	}

	/**
	 * 심사권한을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 UwAuthorityVO
	 * @return 조회한 심사권한
	 * @exception Exception
	 */
	public UwAuthorityVO selectUwAuthority(UwAuthorityVO vo) throws Exception {
		return (UwAuthorityVO) selectOne("uwAuthorityDAO.selectUwAuthority", vo);
	}

	/**
	 * 심사권한 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 심사권한 목록
	 * @exception Exception
	 */
	public List<?> selectUwAuthorityList(CmmDefaultVO searchVO) throws Exception {
		return selectList("uwAuthorityDAO.selectUwAuthorityList", searchVO);
	}

	/**
	 * 심사권한 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 심사권한 총 갯수
	 * @exception
	 */
	public int selectUwAuthorityListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("uwAuthorityDAO.selectUwAuthorityListTotCnt", searchVO);
	}

}
