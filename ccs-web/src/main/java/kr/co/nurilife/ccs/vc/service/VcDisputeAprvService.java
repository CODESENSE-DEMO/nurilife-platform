package kr.co.nurilife.ccs.vc.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : VcDisputeAprvService.java
 * @Description : 분쟁조정 결재 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.22     권혁진         최초생성
 *
 * @author 누리생명 콜센터시스템 개발팀 (권혁진)
 * @since 2013.09.22
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface VcDisputeAprvService {

	/**
	 * 분쟁조정 결재을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VcDisputeAprvVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertVcDisputeAprv(VcDisputeAprvVO vo) throws Exception;

	/**
	 * 분쟁조정 결재을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VcDisputeAprvVO
	 * @return void형
	 * @exception Exception
	 */
	void updateVcDisputeAprv(VcDisputeAprvVO vo) throws Exception;

	/**
	 * 분쟁조정 결재을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VcDisputeAprvVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteVcDisputeAprv(VcDisputeAprvVO vo) throws Exception;

	/**
	 * 분쟁조정 결재을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 VcDisputeAprvVO
	 * @return 조회한 분쟁조정 결재
	 * @exception Exception
	 */
	VcDisputeAprvVO selectVcDisputeAprv(VcDisputeAprvVO vo) throws Exception;

	/**
	 * 분쟁조정 결재 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 분쟁조정 결재 목록
	 * @exception Exception
	 */
	List<?> selectVcDisputeAprvList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 분쟁조정 결재 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 분쟁조정 결재 총 갯수
	 * @exception
	 */
	int selectVcDisputeAprvListTotCnt(CmmDefaultVO searchVO);

}
