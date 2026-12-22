package kr.co.nurilife.fis.ap.service.impl;

import java.util.List;

import kr.co.nurilife.fis.ap.service.ApVendorHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : ApVendorHistDAO.java
 * @Description : 거래처 변경이력에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.03     김성훈         최초생성
 * @ 2013.04.09     임재현         CSR-2013-0849 정렬순서 변경
 * @ 2022.04.21     황보람         CSR-2022-0367 정렬순서 변경
 *
 * @author 누리생명 회계·결산시스템 개발팀 (김성훈)
 * @since 2012.04.03
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("apVendorHistDAO")
public class ApVendorHistDAO extends EgovAbstractMapper {

	/**
	 * 거래처 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 ApVendorHistVO
	 * @exception Exception
	 */
	public void insertApVendorHist(ApVendorHistVO vo) throws Exception {
		insert("apVendorHistDAO.insertApVendorHist", vo);
	}

	/**
	 * 거래처 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 ApVendorHistVO
	 * @exception Exception
	 */
	public void updateApVendorHist(ApVendorHistVO vo) throws Exception {
		update("apVendorHistDAO.updateApVendorHist", vo);
	}

	/**
	 * 거래처 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 ApVendorHistVO
	 * @exception Exception
	 */
	public void deleteApVendorHist(ApVendorHistVO vo) throws Exception {
		delete("apVendorHistDAO.deleteApVendorHist", vo);
	}

	/**
	 * 거래처 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 ApVendorHistVO
	 * @return 조회한 거래처 변경이력
	 * @exception Exception
	 */
	public ApVendorHistVO selectApVendorHist(ApVendorHistVO vo) throws Exception {
		return (ApVendorHistVO) selectOne("apVendorHistDAO.selectApVendorHist", vo);
	}

	/**
	 * 거래처 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 거래처 변경이력 목록
	 * @exception Exception
	 */
	public List<?> selectApVendorHistList(CmmDefaultVO searchVO) throws Exception {
		return selectList("apVendorHistDAO.selectApVendorHistList", searchVO);
	}

	/**
	 * 거래처 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 거래처 변경이력 총 갯수
	 * @exception
	 */
	public int selectApVendorHistListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("apVendorHistDAO.selectApVendorHistListTotCnt", searchVO);
	}

}
