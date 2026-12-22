package kr.co.nurilife.ccs.ct.service.impl;

import java.util.List;

import kr.co.nurilife.ccs.ct.service.CtConsultDtlVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : CtConsultDtlDAO.java
 * @Description : 상담이력 상세에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.22     서준호         최초생성
 * @ 2019.03.21     이정민         CSR-2019-0537 상품 개정 반영
 *
 * @author 누리생명 콜센터시스템 개발팀 (서준호)
 * @since 2013.09.22
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("ctConsultDtlDAO")
public class CtConsultDtlDAO extends EgovAbstractMapper {

	/**
	 * 상담이력 상세을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CtConsultDtlVO
	 * @exception Exception
	 */
	public void insertCtConsultDtl(CtConsultDtlVO vo) throws Exception {
		insert("ctConsultDtlDAO.insertCtConsultDtl", vo);
	}

	/**
	 * 상담이력 상세을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CtConsultDtlVO
	 * @exception Exception
	 */
	public void updateCtConsultDtl(CtConsultDtlVO vo) throws Exception {
		update("ctConsultDtlDAO.updateCtConsultDtl", vo);
	}

	/**
	 * 상담이력 상세을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CtConsultDtlVO
	 * @exception Exception
	 */
	public void deleteCtConsultDtl(CtConsultDtlVO vo) throws Exception {
		delete("ctConsultDtlDAO.deleteCtConsultDtl", vo);
	}

	/**
	 * 상담이력 상세을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CtConsultDtlVO
	 * @return 조회한 상담이력 상세
	 * @exception Exception
	 */
	public CtConsultDtlVO selectCtConsultDtl(CtConsultDtlVO vo) throws Exception {
		return (CtConsultDtlVO) selectOne("ctConsultDtlDAO.selectCtConsultDtl", vo);
	}

	/**
	 * 상담이력 상세 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 상담이력 상세 목록
	 * @exception Exception
	 */
	public List<?> selectCtConsultDtlList(CmmDefaultVO searchVO) throws Exception {
		return selectList("ctConsultDtlDAO.selectCtConsultDtlList", searchVO);
	}

	/**
	 * 상담이력 상세 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 상담이력 상세 총 갯수
	 * @exception
	 */
	public int selectCtConsultDtlListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("ctConsultDtlDAO.selectCtConsultDtlListTotCnt", searchVO);
	}

}
