package kr.co.nurilife.ccs.ct.service.impl;

import java.util.List;

import kr.co.nurilife.ccs.ct.service.CtConsultAtchVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : CtConsultAtchDAO.java
 * @Description : 상담이력 첨부에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.18     김성훈         최초생성
 * @ 2021.02.24     박지영         CSR-2021-0195 컬럼 추가에 따른 수정
 * @ 2023.05.01     임재현         CSR-2023-0089 금감원 지적사항 반영
 *
 * @author 누리생명 콜센터시스템 개발팀 (김성훈)
 * @since 2013.09.18
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("ctConsultAtchDAO")
public class CtConsultAtchDAO extends EgovAbstractMapper {

	/**
	 * 상담이력 첨부을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CtConsultAtchVO
	 * @exception Exception
	 */
	public void insertCtConsultAtch(CtConsultAtchVO vo) throws Exception {
		insert("ctConsultAtchDAO.insertCtConsultAtch", vo);
	}

	/**
	 * 상담이력 첨부을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CtConsultAtchVO
	 * @exception Exception
	 */
	public void updateCtConsultAtch(CtConsultAtchVO vo) throws Exception {
		update("ctConsultAtchDAO.updateCtConsultAtch", vo);
	}

	/**
	 * 상담이력 첨부을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CtConsultAtchVO
	 * @exception Exception
	 */
	public void deleteCtConsultAtch(CtConsultAtchVO vo) throws Exception {
		delete("ctConsultAtchDAO.deleteCtConsultAtch", vo);
	}

	/**
	 * 상담이력 첨부을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CtConsultAtchVO
	 * @return 조회한 상담이력 첨부
	 * @exception Exception
	 */
	public CtConsultAtchVO selectCtConsultAtch(CtConsultAtchVO vo) throws Exception {
		return (CtConsultAtchVO) selectOne("ctConsultAtchDAO.selectCtConsultAtch", vo);
	}

	/**
	 * 상담이력 첨부 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 상담이력 첨부 목록
	 * @exception Exception
	 */
	public List<?> selectCtConsultAtchList(CmmDefaultVO searchVO) throws Exception {
		return selectList("ctConsultAtchDAO.selectCtConsultAtchList", searchVO);
	}

	/**
	 * 상담이력 첨부 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 상담이력 첨부 총 갯수
	 * @exception
	 */
	public int selectCtConsultAtchListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("ctConsultAtchDAO.selectCtConsultAtchListTotCnt", searchVO);
	}

}
