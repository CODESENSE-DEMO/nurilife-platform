package kr.co.nurilife.fis.rs.service.impl;

import java.util.List;

import kr.co.nurilife.fis.rs.service.RsIbnrAprvVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : RsIbnrAprvDAO.java
 * @Description : 미보고발생손해액 결재에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.13     서준호         최초생성
 *
 * @author 누리생명 회계·결산시스템 개발팀 (서준호)
 * @since 2012.04.13
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("rsIbnrAprvDAO")
public class RsIbnrAprvDAO extends EgovAbstractMapper {

	/**
	 * 미보고발생손해액 결재을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 RsIbnrAprvVO
	 * @exception Exception
	 */
	public void insertRsIbnrAprv(RsIbnrAprvVO vo) throws Exception {
		insert("rsIbnrAprvDAO.insertRsIbnrAprv", vo);
	}

	/**
	 * 미보고발생손해액 결재을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 RsIbnrAprvVO
	 * @exception Exception
	 */
	public void updateRsIbnrAprv(RsIbnrAprvVO vo) throws Exception {
		update("rsIbnrAprvDAO.updateRsIbnrAprv", vo);
	}

	/**
	 * 미보고발생손해액 결재을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 RsIbnrAprvVO
	 * @exception Exception
	 */
	public void deleteRsIbnrAprv(RsIbnrAprvVO vo) throws Exception {
		delete("rsIbnrAprvDAO.deleteRsIbnrAprv", vo);
	}

	/**
	 * 미보고발생손해액 결재을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RsIbnrAprvVO
	 * @return 조회한 미보고발생손해액 결재
	 * @exception Exception
	 */
	public RsIbnrAprvVO selectRsIbnrAprv(RsIbnrAprvVO vo) throws Exception {
		return (RsIbnrAprvVO) selectOne("rsIbnrAprvDAO.selectRsIbnrAprv", vo);
	}

	/**
	 * 미보고발생손해액 결재 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 미보고발생손해액 결재 목록
	 * @exception Exception
	 */
	public List<?> selectRsIbnrAprvList(CmmDefaultVO searchVO) throws Exception {
		return selectList("rsIbnrAprvDAO.selectRsIbnrAprvList", searchVO);
	}

	/**
	 * 미보고발생손해액 결재 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 미보고발생손해액 결재 총 갯수
	 * @exception
	 */
	public int selectRsIbnrAprvListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("rsIbnrAprvDAO.selectRsIbnrAprvListTotCnt", searchVO);
	}

}
