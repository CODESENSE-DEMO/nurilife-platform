package kr.co.nurilife.nbs.sy.service.impl;

import java.util.List;

import kr.co.nurilife.nbs.sy.service.SyAuthVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : SyAuthDAO.java
 * @Description : 권한에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.26     조은비         최초생성
 * @ 2012.04.08     권혁진         CSR-2012-0524 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 신계약시스템 구축 TF (조은비)
 * @since 2011.03.26
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("syAuthDAO")
public class SyAuthDAO extends EgovAbstractMapper {

	/**
	 * 권한을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 SyAuthVO
	 * @exception Exception
	 */
	public void insertSyAuth(SyAuthVO vo) throws Exception {
		insert("syAuthDAO.insertSyAuth", vo);
	}

	/**
	 * 권한을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 SyAuthVO
	 * @exception Exception
	 */
	public void updateSyAuth(SyAuthVO vo) throws Exception {
		update("syAuthDAO.updateSyAuth", vo);
	}

	/**
	 * 권한을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 SyAuthVO
	 * @exception Exception
	 */
	public void deleteSyAuth(SyAuthVO vo) throws Exception {
		delete("syAuthDAO.deleteSyAuth", vo);
	}

	/**
	 * 권한을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 SyAuthVO
	 * @return 조회한 권한
	 * @exception Exception
	 */
	public SyAuthVO selectSyAuth(SyAuthVO vo) throws Exception {
		return (SyAuthVO) selectOne("syAuthDAO.selectSyAuth", vo);
	}

	/**
	 * 권한 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 권한 목록
	 * @exception Exception
	 */
	public List<?> selectSyAuthList(CmmDefaultVO searchVO) throws Exception {
		return selectList("syAuthDAO.selectSyAuthList", searchVO);
	}

	/**
	 * 권한 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 권한 총 갯수
	 * @exception
	 */
	public int selectSyAuthListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("syAuthDAO.selectSyAuthListTotCnt", searchVO);
	}

}
