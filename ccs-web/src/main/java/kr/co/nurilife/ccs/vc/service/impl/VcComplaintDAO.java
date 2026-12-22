package kr.co.nurilife.ccs.vc.service.impl;

import java.util.List;

import kr.co.nurilife.ccs.vc.service.VcComplaintVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : VcComplaintDAO.java
 * @Description : 민원에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.24     장혜린         최초생성
 * @ 2014.02.15     강민호         CSR-2014-0320 정렬순서 변경
 * @ 2017.04.10     오지은         CSR-2017-0113 금감원 지적사항 반영
 *
 * @author 누리생명 콜센터시스템 개발팀 (장혜린)
 * @since 2013.09.24
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("vcComplaintDAO")
public class VcComplaintDAO extends EgovAbstractMapper {

	/**
	 * 민원을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VcComplaintVO
	 * @exception Exception
	 */
	public void insertVcComplaint(VcComplaintVO vo) throws Exception {
		insert("vcComplaintDAO.insertVcComplaint", vo);
	}

	/**
	 * 민원을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VcComplaintVO
	 * @exception Exception
	 */
	public void updateVcComplaint(VcComplaintVO vo) throws Exception {
		update("vcComplaintDAO.updateVcComplaint", vo);
	}

	/**
	 * 민원을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VcComplaintVO
	 * @exception Exception
	 */
	public void deleteVcComplaint(VcComplaintVO vo) throws Exception {
		delete("vcComplaintDAO.deleteVcComplaint", vo);
	}

	/**
	 * 민원을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 VcComplaintVO
	 * @return 조회한 민원
	 * @exception Exception
	 */
	public VcComplaintVO selectVcComplaint(VcComplaintVO vo) throws Exception {
		return (VcComplaintVO) selectOne("vcComplaintDAO.selectVcComplaint", vo);
	}

	/**
	 * 민원 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 민원 목록
	 * @exception Exception
	 */
	public List<?> selectVcComplaintList(CmmDefaultVO searchVO) throws Exception {
		return selectList("vcComplaintDAO.selectVcComplaintList", searchVO);
	}

	/**
	 * 민원 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 민원 총 갯수
	 * @exception
	 */
	public int selectVcComplaintListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("vcComplaintDAO.selectVcComplaintListTotCnt", searchVO);
	}

}
