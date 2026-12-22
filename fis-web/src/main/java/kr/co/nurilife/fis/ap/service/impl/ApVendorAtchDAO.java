package kr.co.nurilife.fis.ap.service.impl;

import java.util.List;

import kr.co.nurilife.fis.ap.service.ApVendorAtchVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : ApVendorAtchDAO.java
 * @Description : 거래처 첨부에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.06     한승우         최초생성
 * @ 2019.09.14     정수진         CSR-2019-0487 컬럼 추가에 따른 수정
 * @ 2019.11.06     강민호         CSR-2019-0309 개인정보 마스킹 적용
 *
 * @author 누리생명 회계·결산시스템 개발팀 (한승우)
 * @since 2012.04.06
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("apVendorAtchDAO")
public class ApVendorAtchDAO extends EgovAbstractMapper {

	/**
	 * 거래처 첨부을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 ApVendorAtchVO
	 * @exception Exception
	 */
	public void insertApVendorAtch(ApVendorAtchVO vo) throws Exception {
		insert("apVendorAtchDAO.insertApVendorAtch", vo);
	}

	/**
	 * 거래처 첨부을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 ApVendorAtchVO
	 * @exception Exception
	 */
	public void updateApVendorAtch(ApVendorAtchVO vo) throws Exception {
		update("apVendorAtchDAO.updateApVendorAtch", vo);
	}

	/**
	 * 거래처 첨부을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 ApVendorAtchVO
	 * @exception Exception
	 */
	public void deleteApVendorAtch(ApVendorAtchVO vo) throws Exception {
		delete("apVendorAtchDAO.deleteApVendorAtch", vo);
	}

	/**
	 * 거래처 첨부을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 ApVendorAtchVO
	 * @return 조회한 거래처 첨부
	 * @exception Exception
	 */
	public ApVendorAtchVO selectApVendorAtch(ApVendorAtchVO vo) throws Exception {
		return (ApVendorAtchVO) selectOne("apVendorAtchDAO.selectApVendorAtch", vo);
	}

	/**
	 * 거래처 첨부 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 거래처 첨부 목록
	 * @exception Exception
	 */
	public List<?> selectApVendorAtchList(CmmDefaultVO searchVO) throws Exception {
		return selectList("apVendorAtchDAO.selectApVendorAtchList", searchVO);
	}

	/**
	 * 거래처 첨부 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 거래처 첨부 총 갯수
	 * @exception
	 */
	public int selectApVendorAtchListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("apVendorAtchDAO.selectApVendorAtchListTotCnt", searchVO);
	}

}
