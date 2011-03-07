package kr.co.nurilife.nbs.cs.service.impl;

import java.util.List;

import kr.co.nurilife.nbs.cs.service.CsCustomerVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : CsCustomerDAO.java
 * @Description : 고객에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.23     임재현         최초생성
 * @ 2017.06.15     조은비         CSR-2017-0877 운영 오류 수정
 *
 * @author 누리생명 신계약시스템 구축 TF (임재현)
 * @since 2011.03.23
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("csCustomerDAO")
public class CsCustomerDAO extends EgovAbstractMapper {

	/**
	 * 고객을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CsCustomerVO
	 * @exception Exception
	 */
	public void insertCsCustomer(CsCustomerVO vo) throws Exception {
		insert("csCustomerDAO.insertCsCustomer", vo);
	}

	/**
	 * 고객을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CsCustomerVO
	 * @exception Exception
	 */
	public void updateCsCustomer(CsCustomerVO vo) throws Exception {
		update("csCustomerDAO.updateCsCustomer", vo);
	}

	/**
	 * 고객을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CsCustomerVO
	 * @exception Exception
	 */
	public void deleteCsCustomer(CsCustomerVO vo) throws Exception {
		delete("csCustomerDAO.deleteCsCustomer", vo);
	}

	/**
	 * 고객을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CsCustomerVO
	 * @return 조회한 고객
	 * @exception Exception
	 */
	public CsCustomerVO selectCsCustomer(CsCustomerVO vo) throws Exception {
		return (CsCustomerVO) selectOne("csCustomerDAO.selectCsCustomer", vo);
	}

	/**
	 * 고객 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 고객 목록
	 * @exception Exception
	 */
	public List<?> selectCsCustomerList(CmmDefaultVO searchVO) throws Exception {
		return selectList("csCustomerDAO.selectCsCustomerList", searchVO);
	}

	/**
	 * 고객 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 고객 총 갯수
	 * @exception
	 */
	public int selectCsCustomerListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("csCustomerDAO.selectCsCustomerListTotCnt", searchVO);
	}

}
