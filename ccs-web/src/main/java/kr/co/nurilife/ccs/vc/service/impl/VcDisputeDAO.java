package kr.co.nurilife.ccs.vc.service.impl;

import java.util.List;

import kr.co.nurilife.ccs.vc.service.VcDisputeVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : VcDisputeDAO.java
 * @Description : 분쟁조정에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.25     한승우         최초생성
 * @ 2014.01.04     권혁진         CSR-2014-0580 불필요 로그 정리
 * @ 2020.01.25     강민호         CSR-2020-0589 정렬순서 변경
 *
 * @author 누리생명 콜센터시스템 개발팀 (한승우)
 * @since 2013.09.25
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("vcDisputeDAO")
public class VcDisputeDAO extends EgovAbstractMapper {

	/**
	 * 분쟁조정을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VcDisputeVO
	 * @exception Exception
	 */
	public void insertVcDispute(VcDisputeVO vo) throws Exception {
		insert("vcDisputeDAO.insertVcDispute", vo);
	}

	/**
	 * 분쟁조정을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VcDisputeVO
	 * @exception Exception
	 */
	public void updateVcDispute(VcDisputeVO vo) throws Exception {
		update("vcDisputeDAO.updateVcDispute", vo);
	}

	/**
	 * 분쟁조정을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VcDisputeVO
	 * @exception Exception
	 */
	public void deleteVcDispute(VcDisputeVO vo) throws Exception {
		delete("vcDisputeDAO.deleteVcDispute", vo);
	}

	/**
	 * 분쟁조정을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 VcDisputeVO
	 * @return 조회한 분쟁조정
	 * @exception Exception
	 */
	public VcDisputeVO selectVcDispute(VcDisputeVO vo) throws Exception {
		return (VcDisputeVO) selectOne("vcDisputeDAO.selectVcDispute", vo);
	}

	/**
	 * 분쟁조정 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 분쟁조정 목록
	 * @exception Exception
	 */
	public List<?> selectVcDisputeList(CmmDefaultVO searchVO) throws Exception {
		return selectList("vcDisputeDAO.selectVcDisputeList", searchVO);
	}

	/**
	 * 분쟁조정 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 분쟁조정 총 갯수
	 * @exception
	 */
	public int selectVcDisputeListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("vcDisputeDAO.selectVcDisputeListTotCnt", searchVO);
	}

}
