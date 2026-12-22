package kr.co.nurilife.ccs.vc.service.impl;

import java.util.List;

import kr.co.nurilife.ccs.vc.service.VcRemedyHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : VcRemedyHistDAO.java
 * @Description : 개선과제 변경이력에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.26     오지은         최초생성
 *
 * @author 누리생명 콜센터시스템 개발팀 (오지은)
 * @since 2013.09.26
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("vcRemedyHistDAO")
public class VcRemedyHistDAO extends EgovAbstractMapper {

	/**
	 * 개선과제 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VcRemedyHistVO
	 * @exception Exception
	 */
	public void insertVcRemedyHist(VcRemedyHistVO vo) throws Exception {
		insert("vcRemedyHistDAO.insertVcRemedyHist", vo);
	}

	/**
	 * 개선과제 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VcRemedyHistVO
	 * @exception Exception
	 */
	public void updateVcRemedyHist(VcRemedyHistVO vo) throws Exception {
		update("vcRemedyHistDAO.updateVcRemedyHist", vo);
	}

	/**
	 * 개선과제 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VcRemedyHistVO
	 * @exception Exception
	 */
	public void deleteVcRemedyHist(VcRemedyHistVO vo) throws Exception {
		delete("vcRemedyHistDAO.deleteVcRemedyHist", vo);
	}

	/**
	 * 개선과제 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 VcRemedyHistVO
	 * @return 조회한 개선과제 변경이력
	 * @exception Exception
	 */
	public VcRemedyHistVO selectVcRemedyHist(VcRemedyHistVO vo) throws Exception {
		return (VcRemedyHistVO) selectOne("vcRemedyHistDAO.selectVcRemedyHist", vo);
	}

	/**
	 * 개선과제 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 개선과제 변경이력 목록
	 * @exception Exception
	 */
	public List<?> selectVcRemedyHistList(CmmDefaultVO searchVO) throws Exception {
		return selectList("vcRemedyHistDAO.selectVcRemedyHistList", searchVO);
	}

	/**
	 * 개선과제 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 개선과제 변경이력 총 갯수
	 * @exception
	 */
	public int selectVcRemedyHistListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("vcRemedyHistDAO.selectVcRemedyHistListTotCnt", searchVO);
	}

}
