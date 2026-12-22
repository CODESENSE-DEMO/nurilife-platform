package kr.co.nurilife.fis.rs.service.impl;

import java.util.List;

import kr.co.nurilife.fis.rs.service.RsIbnrCrctVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : RsIbnrCrctDAO.java
 * @Description : 미보고발생손해액 정정에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.28     박지영         최초생성
 *
 * @author 누리생명 회계·결산시스템 개발팀 (박지영)
 * @since 2012.04.28
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("rsIbnrCrctDAO")
public class RsIbnrCrctDAO extends EgovAbstractMapper {

	/**
	 * 미보고발생손해액 정정을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 RsIbnrCrctVO
	 * @exception Exception
	 */
	public void insertRsIbnrCrct(RsIbnrCrctVO vo) throws Exception {
		insert("rsIbnrCrctDAO.insertRsIbnrCrct", vo);
	}

	/**
	 * 미보고발생손해액 정정을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 RsIbnrCrctVO
	 * @exception Exception
	 */
	public void updateRsIbnrCrct(RsIbnrCrctVO vo) throws Exception {
		update("rsIbnrCrctDAO.updateRsIbnrCrct", vo);
	}

	/**
	 * 미보고발생손해액 정정을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 RsIbnrCrctVO
	 * @exception Exception
	 */
	public void deleteRsIbnrCrct(RsIbnrCrctVO vo) throws Exception {
		delete("rsIbnrCrctDAO.deleteRsIbnrCrct", vo);
	}

	/**
	 * 미보고발생손해액 정정을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RsIbnrCrctVO
	 * @return 조회한 미보고발생손해액 정정
	 * @exception Exception
	 */
	public RsIbnrCrctVO selectRsIbnrCrct(RsIbnrCrctVO vo) throws Exception {
		return (RsIbnrCrctVO) selectOne("rsIbnrCrctDAO.selectRsIbnrCrct", vo);
	}

	/**
	 * 미보고발생손해액 정정 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 미보고발생손해액 정정 목록
	 * @exception Exception
	 */
	public List<?> selectRsIbnrCrctList(CmmDefaultVO searchVO) throws Exception {
		return selectList("rsIbnrCrctDAO.selectRsIbnrCrctList", searchVO);
	}

	/**
	 * 미보고발생손해액 정정 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 미보고발생손해액 정정 총 갯수
	 * @exception
	 */
	public int selectRsIbnrCrctListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("rsIbnrCrctDAO.selectRsIbnrCrctListTotCnt", searchVO);
	}

}
