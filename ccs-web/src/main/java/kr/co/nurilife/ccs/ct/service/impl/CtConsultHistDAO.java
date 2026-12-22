package kr.co.nurilife.ccs.ct.service.impl;

import java.util.List;

import kr.co.nurilife.ccs.ct.service.CtConsultHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : CtConsultHistDAO.java
 * @Description : 상담이력 변경이력에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.04     임재현         최초생성
 * @ 2018.10.17     조은비         CSR-2018-0139 예외처리 보완
 *
 * @author 누리생명 콜센터시스템 개발팀 (임재현)
 * @since 2013.09.04
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("ctConsultHistDAO")
public class CtConsultHistDAO extends EgovAbstractMapper {

	/**
	 * 상담이력 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CtConsultHistVO
	 * @exception Exception
	 */
	public void insertCtConsultHist(CtConsultHistVO vo) throws Exception {
		insert("ctConsultHistDAO.insertCtConsultHist", vo);
	}

	/**
	 * 상담이력 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CtConsultHistVO
	 * @exception Exception
	 */
	public void updateCtConsultHist(CtConsultHistVO vo) throws Exception {
		update("ctConsultHistDAO.updateCtConsultHist", vo);
	}

	/**
	 * 상담이력 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CtConsultHistVO
	 * @exception Exception
	 */
	public void deleteCtConsultHist(CtConsultHistVO vo) throws Exception {
		delete("ctConsultHistDAO.deleteCtConsultHist", vo);
	}

	/**
	 * 상담이력 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CtConsultHistVO
	 * @return 조회한 상담이력 변경이력
	 * @exception Exception
	 */
	public CtConsultHistVO selectCtConsultHist(CtConsultHistVO vo) throws Exception {
		return (CtConsultHistVO) selectOne("ctConsultHistDAO.selectCtConsultHist", vo);
	}

	/**
	 * 상담이력 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 상담이력 변경이력 목록
	 * @exception Exception
	 */
	public List<?> selectCtConsultHistList(CmmDefaultVO searchVO) throws Exception {
		return selectList("ctConsultHistDAO.selectCtConsultHistList", searchVO);
	}

	/**
	 * 상담이력 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 상담이력 변경이력 총 갯수
	 * @exception
	 */
	public int selectCtConsultHistListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("ctConsultHistDAO.selectCtConsultHistListTotCnt", searchVO);
	}

}
