package kr.co.nurilife.fis.ap.service.impl;

import java.util.List;

import kr.co.nurilife.fis.ap.service.ApVendorCrctVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : ApVendorCrctDAO.java
 * @Description : 거래처 정정에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.25     조은비         최초생성
 * @ 2016.05.24     이정민         CSR-2016-0801 예외처리 보완
 * @ 2016.10.21     이정민         CSR-2016-0717 예외처리 보완
 * @ 2021.12.17     정수진         CSR-2021-0377 불필요 로그 정리
 *
 * @author 누리생명 회계·결산시스템 개발팀 (조은비)
 * @since 2012.04.25
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("apVendorCrctDAO")
public class ApVendorCrctDAO extends EgovAbstractMapper {

	/**
	 * 거래처 정정을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 ApVendorCrctVO
	 * @exception Exception
	 */
	public void insertApVendorCrct(ApVendorCrctVO vo) throws Exception {
		insert("apVendorCrctDAO.insertApVendorCrct", vo);
	}

	/**
	 * 거래처 정정을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 ApVendorCrctVO
	 * @exception Exception
	 */
	public void updateApVendorCrct(ApVendorCrctVO vo) throws Exception {
		update("apVendorCrctDAO.updateApVendorCrct", vo);
	}

	/**
	 * 거래처 정정을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 ApVendorCrctVO
	 * @exception Exception
	 */
	public void deleteApVendorCrct(ApVendorCrctVO vo) throws Exception {
		delete("apVendorCrctDAO.deleteApVendorCrct", vo);
	}

	/**
	 * 거래처 정정을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 ApVendorCrctVO
	 * @return 조회한 거래처 정정
	 * @exception Exception
	 */
	public ApVendorCrctVO selectApVendorCrct(ApVendorCrctVO vo) throws Exception {
		return (ApVendorCrctVO) selectOne("apVendorCrctDAO.selectApVendorCrct", vo);
	}

	/**
	 * 거래처 정정 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 거래처 정정 목록
	 * @exception Exception
	 */
	public List<?> selectApVendorCrctList(CmmDefaultVO searchVO) throws Exception {
		return selectList("apVendorCrctDAO.selectApVendorCrctList", searchVO);
	}

	/**
	 * 거래처 정정 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 거래처 정정 총 갯수
	 * @exception
	 */
	public int selectApVendorCrctListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("apVendorCrctDAO.selectApVendorCrctListTotCnt", searchVO);
	}

}
