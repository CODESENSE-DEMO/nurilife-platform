package kr.co.nurilife.ccs.cb.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : CbInCallService.java
 * @Description : 인바운드콜 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.25     오지은         최초생성
 *
 * @author 누리생명 콜센터시스템 개발팀 (오지은)
 * @since 2013.09.25
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface CbInCallService {

	/**
	 * 인바운드콜을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CbInCallVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertCbInCall(CbInCallVO vo) throws Exception;

	/**
	 * 인바운드콜을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CbInCallVO
	 * @return void형
	 * @exception Exception
	 */
	void updateCbInCall(CbInCallVO vo) throws Exception;

	/**
	 * 인바운드콜을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CbInCallVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteCbInCall(CbInCallVO vo) throws Exception;

	/**
	 * 인바운드콜을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CbInCallVO
	 * @return 조회한 인바운드콜
	 * @exception Exception
	 */
	CbInCallVO selectCbInCall(CbInCallVO vo) throws Exception;

	/**
	 * 인바운드콜 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 인바운드콜 목록
	 * @exception Exception
	 */
	List<?> selectCbInCallList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 인바운드콜 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 인바운드콜 총 갯수
	 * @exception
	 */
	int selectCbInCallListTotCnt(CmmDefaultVO searchVO);

}
