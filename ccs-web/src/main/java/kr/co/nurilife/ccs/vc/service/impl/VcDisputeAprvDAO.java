package kr.co.nurilife.ccs.vc.service.impl;

import java.util.List;

import kr.co.nurilife.ccs.vc.service.VcDisputeAprvVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : VcDisputeAprvDAO.java
 * @Description : 분쟁조정 결재에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.12     장혜린         최초생성
 * @ 2018.02.01     한승우         CSR-2018-0282 컬럼 추가에 따른 수정
 * @ 2019.10.26     박지영         CSR-2019-0387 페이징 오류 수정
 * @ 2019.11.07     권혁진         CSR-2019-0100 컬럼 추가에 따른 수정
 * @ 2024.10.27     신미경         CSR-2024-0489 예외처리 보완
 *
 * @author 누리생명 콜센터시스템 개발팀 (장혜린)
 * @since 2013.09.12
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("vcDisputeAprvDAO")
public class VcDisputeAprvDAO extends EgovAbstractMapper {

	/**
	 * 분쟁조정 결재을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VcDisputeAprvVO
	 * @exception Exception
	 */
	public void insertVcDisputeAprv(VcDisputeAprvVO vo) throws Exception {
		insert("vcDisputeAprvDAO.insertVcDisputeAprv", vo);
	}

	/**
	 * 분쟁조정 결재을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VcDisputeAprvVO
	 * @exception Exception
	 */
	public void updateVcDisputeAprv(VcDisputeAprvVO vo) throws Exception {
		update("vcDisputeAprvDAO.updateVcDisputeAprv", vo);
	}

	/**
	 * 분쟁조정 결재을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VcDisputeAprvVO
	 * @exception Exception
	 */
	public void deleteVcDisputeAprv(VcDisputeAprvVO vo) throws Exception {
		delete("vcDisputeAprvDAO.deleteVcDisputeAprv", vo);
	}

	/**
	 * 분쟁조정 결재을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 VcDisputeAprvVO
	 * @return 조회한 분쟁조정 결재
	 * @exception Exception
	 */
	public VcDisputeAprvVO selectVcDisputeAprv(VcDisputeAprvVO vo) throws Exception {
		return (VcDisputeAprvVO) selectOne("vcDisputeAprvDAO.selectVcDisputeAprv", vo);
	}

	/**
	 * 분쟁조정 결재 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 분쟁조정 결재 목록
	 * @exception Exception
	 */
	public List<?> selectVcDisputeAprvList(CmmDefaultVO searchVO) throws Exception {
		return selectList("vcDisputeAprvDAO.selectVcDisputeAprvList", searchVO);
	}

	/**
	 * 분쟁조정 결재 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 분쟁조정 결재 총 갯수
	 * @exception
	 */
	public int selectVcDisputeAprvListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("vcDisputeAprvDAO.selectVcDisputeAprvListTotCnt", searchVO);
	}

}
