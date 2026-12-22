package kr.co.nurilife.ccs.vc.service.impl;

import java.util.List;

import kr.co.nurilife.ccs.vc.service.VcComplaintAprvVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : VcComplaintAprvDAO.java
 * @Description : 민원 결재에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.18     김성훈         최초생성
 *
 * @author 누리생명 콜센터시스템 개발팀 (김성훈)
 * @since 2013.09.18
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("vcComplaintAprvDAO")
public class VcComplaintAprvDAO extends EgovAbstractMapper {

	/**
	 * 민원 결재을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VcComplaintAprvVO
	 * @exception Exception
	 */
	public void insertVcComplaintAprv(VcComplaintAprvVO vo) throws Exception {
		insert("vcComplaintAprvDAO.insertVcComplaintAprv", vo);
	}

	/**
	 * 민원 결재을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VcComplaintAprvVO
	 * @exception Exception
	 */
	public void updateVcComplaintAprv(VcComplaintAprvVO vo) throws Exception {
		update("vcComplaintAprvDAO.updateVcComplaintAprv", vo);
	}

	/**
	 * 민원 결재을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VcComplaintAprvVO
	 * @exception Exception
	 */
	public void deleteVcComplaintAprv(VcComplaintAprvVO vo) throws Exception {
		delete("vcComplaintAprvDAO.deleteVcComplaintAprv", vo);
	}

	/**
	 * 민원 결재을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 VcComplaintAprvVO
	 * @return 조회한 민원 결재
	 * @exception Exception
	 */
	public VcComplaintAprvVO selectVcComplaintAprv(VcComplaintAprvVO vo) throws Exception {
		return (VcComplaintAprvVO) selectOne("vcComplaintAprvDAO.selectVcComplaintAprv", vo);
	}

	/**
	 * 민원 결재 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 민원 결재 목록
	 * @exception Exception
	 */
	public List<?> selectVcComplaintAprvList(CmmDefaultVO searchVO) throws Exception {
		return selectList("vcComplaintAprvDAO.selectVcComplaintAprvList", searchVO);
	}

	/**
	 * 민원 결재 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 민원 결재 총 갯수
	 * @exception
	 */
	public int selectVcComplaintAprvListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("vcComplaintAprvDAO.selectVcComplaintAprvListTotCnt", searchVO);
	}

}
