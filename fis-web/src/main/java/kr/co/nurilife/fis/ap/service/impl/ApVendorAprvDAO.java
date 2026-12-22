package kr.co.nurilife.fis.ap.service.impl;

import java.util.List;

import kr.co.nurilife.fis.ap.service.ApVendorAprvVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : ApVendorAprvDAO.java
 * @Description : 거래처 결재에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.10     이정민         최초생성
 * @ 2014.04.16     오지은         CSR-2014-0383 상품 개정 반영
 * @ 2014.07.19     박지영         CSR-2014-0765 검색조건 기본값 변경
 * @ 2014.11.17     장혜린         CSR-2014-0898 개인정보 마스킹 적용
 * @ 2019.11.19     조은비         CSR-2019-0607 차세대 전환 대응
 *
 * @author 누리생명 회계·결산시스템 개발팀 (이정민)
 * @since 2012.04.10
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("apVendorAprvDAO")
public class ApVendorAprvDAO extends EgovAbstractMapper {

	/**
	 * 거래처 결재을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 ApVendorAprvVO
	 * @exception Exception
	 */
	public void insertApVendorAprv(ApVendorAprvVO vo) throws Exception {
		insert("apVendorAprvDAO.insertApVendorAprv", vo);
	}

	/**
	 * 거래처 결재을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 ApVendorAprvVO
	 * @exception Exception
	 */
	public void updateApVendorAprv(ApVendorAprvVO vo) throws Exception {
		update("apVendorAprvDAO.updateApVendorAprv", vo);
	}

	/**
	 * 거래처 결재을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 ApVendorAprvVO
	 * @exception Exception
	 */
	public void deleteApVendorAprv(ApVendorAprvVO vo) throws Exception {
		delete("apVendorAprvDAO.deleteApVendorAprv", vo);
	}

	/**
	 * 거래처 결재을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 ApVendorAprvVO
	 * @return 조회한 거래처 결재
	 * @exception Exception
	 */
	public ApVendorAprvVO selectApVendorAprv(ApVendorAprvVO vo) throws Exception {
		return (ApVendorAprvVO) selectOne("apVendorAprvDAO.selectApVendorAprv", vo);
	}

	/**
	 * 거래처 결재 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 거래처 결재 목록
	 * @exception Exception
	 */
	public List<?> selectApVendorAprvList(CmmDefaultVO searchVO) throws Exception {
		return selectList("apVendorAprvDAO.selectApVendorAprvList", searchVO);
	}

	/**
	 * 거래처 결재 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 거래처 결재 총 갯수
	 * @exception
	 */
	public int selectApVendorAprvListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("apVendorAprvDAO.selectApVendorAprvListTotCnt", searchVO);
	}

}
