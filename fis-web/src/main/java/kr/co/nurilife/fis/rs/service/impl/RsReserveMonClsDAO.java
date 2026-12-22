package kr.co.nurilife.fis.rs.service.impl;

import java.util.List;

import kr.co.nurilife.fis.rs.service.RsReserveMonClsVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : RsReserveMonClsDAO.java
 * @Description : 책임준비금 월마감에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.16     김성훈         최초생성
 *
 * @author 누리생명 회계·결산시스템 개발팀 (김성훈)
 * @since 2012.04.16
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("rsReserveMonClsDAO")
public class RsReserveMonClsDAO extends EgovAbstractMapper {

	/**
	 * 책임준비금 월마감을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 RsReserveMonClsVO
	 * @exception Exception
	 */
	public void insertRsReserveMonCls(RsReserveMonClsVO vo) throws Exception {
		insert("rsReserveMonClsDAO.insertRsReserveMonCls", vo);
	}

	/**
	 * 책임준비금 월마감을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 RsReserveMonClsVO
	 * @exception Exception
	 */
	public void updateRsReserveMonCls(RsReserveMonClsVO vo) throws Exception {
		update("rsReserveMonClsDAO.updateRsReserveMonCls", vo);
	}

	/**
	 * 책임준비금 월마감을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 RsReserveMonClsVO
	 * @exception Exception
	 */
	public void deleteRsReserveMonCls(RsReserveMonClsVO vo) throws Exception {
		delete("rsReserveMonClsDAO.deleteRsReserveMonCls", vo);
	}

	/**
	 * 책임준비금 월마감을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RsReserveMonClsVO
	 * @return 조회한 책임준비금 월마감
	 * @exception Exception
	 */
	public RsReserveMonClsVO selectRsReserveMonCls(RsReserveMonClsVO vo) throws Exception {
		return (RsReserveMonClsVO) selectOne("rsReserveMonClsDAO.selectRsReserveMonCls", vo);
	}

	/**
	 * 책임준비금 월마감 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 책임준비금 월마감 목록
	 * @exception Exception
	 */
	public List<?> selectRsReserveMonClsList(CmmDefaultVO searchVO) throws Exception {
		return selectList("rsReserveMonClsDAO.selectRsReserveMonClsList", searchVO);
	}

	/**
	 * 책임준비금 월마감 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 책임준비금 월마감 총 갯수
	 * @exception
	 */
	public int selectRsReserveMonClsListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("rsReserveMonClsDAO.selectRsReserveMonClsListTotCnt", searchVO);
	}

}
