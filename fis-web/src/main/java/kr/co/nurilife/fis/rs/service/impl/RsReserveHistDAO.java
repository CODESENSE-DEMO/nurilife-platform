package kr.co.nurilife.fis.rs.service.impl;

import java.util.List;

import kr.co.nurilife.fis.rs.service.RsReserveHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : RsReserveHistDAO.java
 * @Description : 책임준비금 변경이력에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.11     정수진         최초생성
 * @ 2014.06.15     황보람         CSR-2014-0294 조회조건 추가
 * @ 2020.01.04     권혁진         CSR-2020-0062 조회조건 추가
 *
 * @author 누리생명 회계·결산시스템 개발팀 (정수진)
 * @since 2012.04.11
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("rsReserveHistDAO")
public class RsReserveHistDAO extends EgovAbstractMapper {

	/**
	 * 책임준비금 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 RsReserveHistVO
	 * @exception Exception
	 */
	public void insertRsReserveHist(RsReserveHistVO vo) throws Exception {
		insert("rsReserveHistDAO.insertRsReserveHist", vo);
	}

	/**
	 * 책임준비금 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 RsReserveHistVO
	 * @exception Exception
	 */
	public void updateRsReserveHist(RsReserveHistVO vo) throws Exception {
		update("rsReserveHistDAO.updateRsReserveHist", vo);
	}

	/**
	 * 책임준비금 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 RsReserveHistVO
	 * @exception Exception
	 */
	public void deleteRsReserveHist(RsReserveHistVO vo) throws Exception {
		delete("rsReserveHistDAO.deleteRsReserveHist", vo);
	}

	/**
	 * 책임준비금 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RsReserveHistVO
	 * @return 조회한 책임준비금 변경이력
	 * @exception Exception
	 */
	public RsReserveHistVO selectRsReserveHist(RsReserveHistVO vo) throws Exception {
		return (RsReserveHistVO) selectOne("rsReserveHistDAO.selectRsReserveHist", vo);
	}

	/**
	 * 책임준비금 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 책임준비금 변경이력 목록
	 * @exception Exception
	 */
	public List<?> selectRsReserveHistList(CmmDefaultVO searchVO) throws Exception {
		return selectList("rsReserveHistDAO.selectRsReserveHistList", searchVO);
	}

	/**
	 * 책임준비금 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 책임준비금 변경이력 총 갯수
	 * @exception
	 */
	public int selectRsReserveHistListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("rsReserveHistDAO.selectRsReserveHistListTotCnt", searchVO);
	}

}
