package kr.co.nurilife.nbs.uw.service.impl;

import java.util.List;

import kr.co.nurilife.nbs.uw.service.UwExtraPremVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : UwExtraPremDAO.java
 * @Description : 할증에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.28     박지영         최초생성
 *
 * @author 누리생명 신계약시스템 구축 TF (박지영)
 * @since 2011.03.28
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("uwExtraPremDAO")
public class UwExtraPremDAO extends EgovAbstractMapper {

	/**
	 * 할증을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 UwExtraPremVO
	 * @exception Exception
	 */
	public void insertUwExtraPrem(UwExtraPremVO vo) throws Exception {
		insert("uwExtraPremDAO.insertUwExtraPrem", vo);
	}

	/**
	 * 할증을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 UwExtraPremVO
	 * @exception Exception
	 */
	public void updateUwExtraPrem(UwExtraPremVO vo) throws Exception {
		update("uwExtraPremDAO.updateUwExtraPrem", vo);
	}

	/**
	 * 할증을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 UwExtraPremVO
	 * @exception Exception
	 */
	public void deleteUwExtraPrem(UwExtraPremVO vo) throws Exception {
		delete("uwExtraPremDAO.deleteUwExtraPrem", vo);
	}

	/**
	 * 할증을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 UwExtraPremVO
	 * @return 조회한 할증
	 * @exception Exception
	 */
	public UwExtraPremVO selectUwExtraPrem(UwExtraPremVO vo) throws Exception {
		return (UwExtraPremVO) selectOne("uwExtraPremDAO.selectUwExtraPrem", vo);
	}

	/**
	 * 할증 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 할증 목록
	 * @exception Exception
	 */
	public List<?> selectUwExtraPremList(CmmDefaultVO searchVO) throws Exception {
		return selectList("uwExtraPremDAO.selectUwExtraPremList", searchVO);
	}

	/**
	 * 할증 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 할증 총 갯수
	 * @exception
	 */
	public int selectUwExtraPremListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("uwExtraPremDAO.selectUwExtraPremListTotCnt", searchVO);
	}

}
