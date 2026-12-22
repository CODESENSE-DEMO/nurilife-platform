package kr.co.nurilife.fis.ap.service.impl;

import java.util.List;

import kr.co.nurilife.fis.ap.service.ApVendorVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : ApVendorDAO.java
 * @Description : 거래처에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.12     윤태식         최초생성
 * @ 2013.08.25     신미경         CSR-2013-0103 조회조건 추가
 *
 * @author 누리생명 회계·결산시스템 개발팀 (윤태식)
 * @since 2012.04.12
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("apVendorDAO")
public class ApVendorDAO extends EgovAbstractMapper {

	/**
	 * 거래처을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 ApVendorVO
	 * @exception Exception
	 */
	public void insertApVendor(ApVendorVO vo) throws Exception {
		insert("apVendorDAO.insertApVendor", vo);
	}

	/**
	 * 거래처을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 ApVendorVO
	 * @exception Exception
	 */
	public void updateApVendor(ApVendorVO vo) throws Exception {
		update("apVendorDAO.updateApVendor", vo);
	}

	/**
	 * 거래처을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 ApVendorVO
	 * @exception Exception
	 */
	public void deleteApVendor(ApVendorVO vo) throws Exception {
		delete("apVendorDAO.deleteApVendor", vo);
	}

	/**
	 * 거래처을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 ApVendorVO
	 * @return 조회한 거래처
	 * @exception Exception
	 */
	public ApVendorVO selectApVendor(ApVendorVO vo) throws Exception {
		return (ApVendorVO) selectOne("apVendorDAO.selectApVendor", vo);
	}

	/**
	 * 거래처 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 거래처 목록
	 * @exception Exception
	 */
	public List<?> selectApVendorList(CmmDefaultVO searchVO) throws Exception {
		return selectList("apVendorDAO.selectApVendorList", searchVO);
	}

	/**
	 * 거래처 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 거래처 총 갯수
	 * @exception
	 */
	public int selectApVendorListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("apVendorDAO.selectApVendorListTotCnt", searchVO);
	}

}
