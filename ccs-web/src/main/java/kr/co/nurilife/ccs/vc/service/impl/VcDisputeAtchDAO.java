package kr.co.nurilife.ccs.vc.service.impl;

import java.util.List;

import kr.co.nurilife.ccs.vc.service.VcDisputeAtchVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : VcDisputeAtchDAO.java
 * @Description : 분쟁조정 첨부에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.26     김성훈         최초생성
 *
 * @author 누리생명 콜센터시스템 개발팀 (김성훈)
 * @since 2013.09.26
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("vcDisputeAtchDAO")
public class VcDisputeAtchDAO extends EgovAbstractMapper {

	/**
	 * 분쟁조정 첨부을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VcDisputeAtchVO
	 * @exception Exception
	 */
	public void insertVcDisputeAtch(VcDisputeAtchVO vo) throws Exception {
		insert("vcDisputeAtchDAO.insertVcDisputeAtch", vo);
	}

	/**
	 * 분쟁조정 첨부을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VcDisputeAtchVO
	 * @exception Exception
	 */
	public void updateVcDisputeAtch(VcDisputeAtchVO vo) throws Exception {
		update("vcDisputeAtchDAO.updateVcDisputeAtch", vo);
	}

	/**
	 * 분쟁조정 첨부을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VcDisputeAtchVO
	 * @exception Exception
	 */
	public void deleteVcDisputeAtch(VcDisputeAtchVO vo) throws Exception {
		delete("vcDisputeAtchDAO.deleteVcDisputeAtch", vo);
	}

	/**
	 * 분쟁조정 첨부을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 VcDisputeAtchVO
	 * @return 조회한 분쟁조정 첨부
	 * @exception Exception
	 */
	public VcDisputeAtchVO selectVcDisputeAtch(VcDisputeAtchVO vo) throws Exception {
		return (VcDisputeAtchVO) selectOne("vcDisputeAtchDAO.selectVcDisputeAtch", vo);
	}

	/**
	 * 분쟁조정 첨부 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 분쟁조정 첨부 목록
	 * @exception Exception
	 */
	public List<?> selectVcDisputeAtchList(CmmDefaultVO searchVO) throws Exception {
		return selectList("vcDisputeAtchDAO.selectVcDisputeAtchList", searchVO);
	}

	/**
	 * 분쟁조정 첨부 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 분쟁조정 첨부 총 갯수
	 * @exception
	 */
	public int selectVcDisputeAtchListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("vcDisputeAtchDAO.selectVcDisputeAtchListTotCnt", searchVO);
	}

}
