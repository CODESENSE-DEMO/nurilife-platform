package kr.co.nurilife.ccs.vc.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : VcComplaintAprvService.java
 * @Description : 민원 결재 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.11     박지영         최초생성
 * @ 2022.06.10     장혜린         CSR-2022-0671 불필요 로그 정리
 *
 * @author 누리생명 콜센터시스템 개발팀 (박지영)
 * @since 2013.09.11
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface VcComplaintAprvService {

	/**
	 * 민원 결재을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VcComplaintAprvVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertVcComplaintAprv(VcComplaintAprvVO vo) throws Exception;

	/**
	 * 민원 결재을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VcComplaintAprvVO
	 * @return void형
	 * @exception Exception
	 */
	void updateVcComplaintAprv(VcComplaintAprvVO vo) throws Exception;

	/**
	 * 민원 결재을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VcComplaintAprvVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteVcComplaintAprv(VcComplaintAprvVO vo) throws Exception;

	/**
	 * 민원 결재을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 VcComplaintAprvVO
	 * @return 조회한 민원 결재
	 * @exception Exception
	 */
	VcComplaintAprvVO selectVcComplaintAprv(VcComplaintAprvVO vo) throws Exception;

	/**
	 * 민원 결재 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 민원 결재 목록
	 * @exception Exception
	 */
	List<?> selectVcComplaintAprvList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 민원 결재 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 민원 결재 총 갯수
	 * @exception
	 */
	int selectVcComplaintAprvListTotCnt(CmmDefaultVO searchVO);

}
