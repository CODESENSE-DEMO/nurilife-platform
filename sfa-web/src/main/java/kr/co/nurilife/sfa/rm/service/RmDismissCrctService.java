package kr.co.nurilife.sfa.rm.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : RmDismissCrctService.java
 * @Description : 해촉 정정 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.22     이정민         최초생성
 *
 * @author 누리생명 영업지원시스템 개발팀 (이정민)
 * @since 2015.07.22
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface RmDismissCrctService {

	/**
	 * 해촉 정정을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 RmDismissCrctVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registRmDismissCrct(RmDismissCrctVO vo) throws Exception;

	/**
	 * 해촉 정정을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 RmDismissCrctVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyRmDismissCrct(RmDismissCrctVO vo) throws Exception;

	/**
	 * 해촉 정정을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 RmDismissCrctVO
	 * @return void형
	 * @exception Exception
	 */
	void removeRmDismissCrct(RmDismissCrctVO vo) throws Exception;

	/**
	 * 해촉 정정을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RmDismissCrctVO
	 * @return 조회한 해촉 정정
	 * @exception Exception
	 */
	RmDismissCrctVO retrieveRmDismissCrct(RmDismissCrctVO vo) throws Exception;

	/**
	 * 해촉 정정 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 해촉 정정 목록
	 * @exception Exception
	 */
	List<?> retrieveRmDismissCrctList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 해촉 정정 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 해촉 정정 총 갯수
	 * @exception
	 */
	int retrieveRmDismissCrctListCnt(CmmDefaultVO searchVO);

}
