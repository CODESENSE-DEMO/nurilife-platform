package kr.co.nurilife.fis.rs.service.impl;

import java.util.List;

import kr.co.nurilife.fis.rs.service.RsIbnrHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : RsIbnrHistDAO.java
 * @Description : 미보고발생손해액 변경이력에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.20     권혁진         최초생성
 * @ 2016.09.26     권혁진         CSR-2016-0399 개인정보 마스킹 적용
 * @ 2022.08.02     권혁진         CSR-2022-0381 권한 체크 추가
 *
 * @author 누리생명 회계·결산시스템 개발팀 (권혁진)
 * @since 2012.04.20
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("rsIbnrHistDAO")
public class RsIbnrHistDAO extends EgovAbstractMapper {

	/**
	 * 미보고발생손해액 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 RsIbnrHistVO
	 * @exception Exception
	 */
	public void insertRsIbnrHist(RsIbnrHistVO vo) throws Exception {
		insert("rsIbnrHistDAO.insertRsIbnrHist", vo);
	}

	/**
	 * 미보고발생손해액 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 RsIbnrHistVO
	 * @exception Exception
	 */
	public void updateRsIbnrHist(RsIbnrHistVO vo) throws Exception {
		update("rsIbnrHistDAO.updateRsIbnrHist", vo);
	}

	/**
	 * 미보고발생손해액 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 RsIbnrHistVO
	 * @exception Exception
	 */
	public void deleteRsIbnrHist(RsIbnrHistVO vo) throws Exception {
		delete("rsIbnrHistDAO.deleteRsIbnrHist", vo);
	}

	/**
	 * 미보고발생손해액 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RsIbnrHistVO
	 * @return 조회한 미보고발생손해액 변경이력
	 * @exception Exception
	 */
	public RsIbnrHistVO selectRsIbnrHist(RsIbnrHistVO vo) throws Exception {
		return (RsIbnrHistVO) selectOne("rsIbnrHistDAO.selectRsIbnrHist", vo);
	}

	/**
	 * 미보고발생손해액 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 미보고발생손해액 변경이력 목록
	 * @exception Exception
	 */
	public List<?> selectRsIbnrHistList(CmmDefaultVO searchVO) throws Exception {
		return selectList("rsIbnrHistDAO.selectRsIbnrHistList", searchVO);
	}

	/**
	 * 미보고발생손해액 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 미보고발생손해액 변경이력 총 갯수
	 * @exception
	 */
	public int selectRsIbnrHistListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("rsIbnrHistDAO.selectRsIbnrHistListTotCnt", searchVO);
	}

}
