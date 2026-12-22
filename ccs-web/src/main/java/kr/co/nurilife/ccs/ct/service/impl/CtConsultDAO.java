package kr.co.nurilife.ccs.ct.service.impl;

import java.util.List;

import kr.co.nurilife.ccs.ct.service.CtConsultVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : CtConsultDAO.java
 * @Description : 상담이력에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.11     황보람         최초생성
 * @ 2014.02.27     정수진         CSR-2014-0888 권한 체크 추가
 * @ 2019.09.15     최동욱         CSR-2019-0233 상품 개정 반영
 * @ 2020.11.05     최동욱         CSR-2020-0426 컬럼 추가에 따른 수정
 * @ 2023.10.21     권혁진         CSR-2023-0665 신규 상품 대응
 *
 * @author 누리생명 콜센터시스템 개발팀 (황보람)
 * @since 2013.09.11
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("ctConsultDAO")
public class CtConsultDAO extends EgovAbstractMapper {

	/**
	 * 상담이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CtConsultVO
	 * @exception Exception
	 */
	public void insertCtConsult(CtConsultVO vo) throws Exception {
		insert("ctConsultDAO.insertCtConsult", vo);
	}

	/**
	 * 상담이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CtConsultVO
	 * @exception Exception
	 */
	public void updateCtConsult(CtConsultVO vo) throws Exception {
		update("ctConsultDAO.updateCtConsult", vo);
	}

	/**
	 * 상담이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CtConsultVO
	 * @exception Exception
	 */
	public void deleteCtConsult(CtConsultVO vo) throws Exception {
		delete("ctConsultDAO.deleteCtConsult", vo);
	}

	/**
	 * 상담이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CtConsultVO
	 * @return 조회한 상담이력
	 * @exception Exception
	 */
	public CtConsultVO selectCtConsult(CtConsultVO vo) throws Exception {
		return (CtConsultVO) selectOne("ctConsultDAO.selectCtConsult", vo);
	}

	/**
	 * 상담이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 상담이력 목록
	 * @exception Exception
	 */
	public List<?> selectCtConsultList(CmmDefaultVO searchVO) throws Exception {
		return selectList("ctConsultDAO.selectCtConsultList", searchVO);
	}

	/**
	 * 상담이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 상담이력 총 갯수
	 * @exception
	 */
	public int selectCtConsultListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("ctConsultDAO.selectCtConsultListTotCnt", searchVO);
	}

}
