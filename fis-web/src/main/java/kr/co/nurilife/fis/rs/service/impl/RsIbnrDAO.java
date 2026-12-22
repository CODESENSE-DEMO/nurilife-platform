package kr.co.nurilife.fis.rs.service.impl;

import java.util.List;

import kr.co.nurilife.fis.rs.service.RsIbnrVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : RsIbnrDAO.java
 * @Description : 미보고발생손해액에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.12     이정민         최초생성
 * @ 2023.04.23     신미경         CSR-2023-0523 검색조건 기본값 변경
 * @ 2023.09.05     임재현         CSR-2023-0130 차세대 전환 대응
 *
 * @author 누리생명 회계·결산시스템 개발팀 (이정민)
 * @since 2012.04.12
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("rsIbnrDAO")
public class RsIbnrDAO extends EgovAbstractMapper {

	/**
	 * 미보고발생손해액을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 RsIbnrVO
	 * @exception Exception
	 */
	public void insertRsIbnr(RsIbnrVO vo) throws Exception {
		insert("rsIbnrDAO.insertRsIbnr", vo);
	}

	/**
	 * 미보고발생손해액을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 RsIbnrVO
	 * @exception Exception
	 */
	public void updateRsIbnr(RsIbnrVO vo) throws Exception {
		update("rsIbnrDAO.updateRsIbnr", vo);
	}

	/**
	 * 미보고발생손해액을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 RsIbnrVO
	 * @exception Exception
	 */
	public void deleteRsIbnr(RsIbnrVO vo) throws Exception {
		delete("rsIbnrDAO.deleteRsIbnr", vo);
	}

	/**
	 * 미보고발생손해액을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RsIbnrVO
	 * @return 조회한 미보고발생손해액
	 * @exception Exception
	 */
	public RsIbnrVO selectRsIbnr(RsIbnrVO vo) throws Exception {
		return (RsIbnrVO) selectOne("rsIbnrDAO.selectRsIbnr", vo);
	}

	/**
	 * 미보고발생손해액 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 미보고발생손해액 목록
	 * @exception Exception
	 */
	public List<?> selectRsIbnrList(CmmDefaultVO searchVO) throws Exception {
		return selectList("rsIbnrDAO.selectRsIbnrList", searchVO);
	}

	/**
	 * 미보고발생손해액 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 미보고발생손해액 총 갯수
	 * @exception
	 */
	public int selectRsIbnrListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("rsIbnrDAO.selectRsIbnrListTotCnt", searchVO);
	}

}
