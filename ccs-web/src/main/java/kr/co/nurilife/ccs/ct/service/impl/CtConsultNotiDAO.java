package kr.co.nurilife.ccs.ct.service.impl;

import java.util.List;

import kr.co.nurilife.ccs.ct.service.CtConsultNotiVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : CtConsultNotiDAO.java
 * @Description : 상담이력 통지에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.15     정수진         최초생성
 *
 * @author 누리생명 콜센터시스템 개발팀 (정수진)
 * @since 2013.09.15
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("ctConsultNotiDAO")
public class CtConsultNotiDAO extends EgovAbstractMapper {

	/**
	 * 상담이력 통지을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CtConsultNotiVO
	 * @exception Exception
	 */
	public void insertCtConsultNoti(CtConsultNotiVO vo) throws Exception {
		insert("ctConsultNotiDAO.insertCtConsultNoti", vo);
	}

	/**
	 * 상담이력 통지을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CtConsultNotiVO
	 * @exception Exception
	 */
	public void updateCtConsultNoti(CtConsultNotiVO vo) throws Exception {
		update("ctConsultNotiDAO.updateCtConsultNoti", vo);
	}

	/**
	 * 상담이력 통지을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CtConsultNotiVO
	 * @exception Exception
	 */
	public void deleteCtConsultNoti(CtConsultNotiVO vo) throws Exception {
		delete("ctConsultNotiDAO.deleteCtConsultNoti", vo);
	}

	/**
	 * 상담이력 통지을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CtConsultNotiVO
	 * @return 조회한 상담이력 통지
	 * @exception Exception
	 */
	public CtConsultNotiVO selectCtConsultNoti(CtConsultNotiVO vo) throws Exception {
		return (CtConsultNotiVO) selectOne("ctConsultNotiDAO.selectCtConsultNoti", vo);
	}

	/**
	 * 상담이력 통지 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 상담이력 통지 목록
	 * @exception Exception
	 */
	public List<?> selectCtConsultNotiList(CmmDefaultVO searchVO) throws Exception {
		return selectList("ctConsultNotiDAO.selectCtConsultNotiList", searchVO);
	}

	/**
	 * 상담이력 통지 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 상담이력 통지 총 갯수
	 * @exception
	 */
	public int selectCtConsultNotiListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("ctConsultNotiDAO.selectCtConsultNotiListTotCnt", searchVO);
	}

}
