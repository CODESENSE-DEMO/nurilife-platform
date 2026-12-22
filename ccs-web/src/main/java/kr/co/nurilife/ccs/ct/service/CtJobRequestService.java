package kr.co.nurilife.ccs.ct.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : CtJobRequestService.java
 * @Description : 업무의뢰 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.04     최동욱         최초생성
 *
 * @author 누리생명 콜센터시스템 개발팀 (최동욱)
 * @since 2013.09.04
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface CtJobRequestService {

	/**
	 * 업무의뢰을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CtJobRequestVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertCtJobRequest(CtJobRequestVO vo) throws Exception;

	/**
	 * 업무의뢰을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CtJobRequestVO
	 * @return void형
	 * @exception Exception
	 */
	void updateCtJobRequest(CtJobRequestVO vo) throws Exception;

	/**
	 * 업무의뢰을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CtJobRequestVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteCtJobRequest(CtJobRequestVO vo) throws Exception;

	/**
	 * 업무의뢰을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CtJobRequestVO
	 * @return 조회한 업무의뢰
	 * @exception Exception
	 */
	CtJobRequestVO selectCtJobRequest(CtJobRequestVO vo) throws Exception;

	/**
	 * 업무의뢰 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 업무의뢰 목록
	 * @exception Exception
	 */
	List<?> selectCtJobRequestList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 업무의뢰 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 업무의뢰 총 갯수
	 * @exception
	 */
	int selectCtJobRequestListTotCnt(CmmDefaultVO searchVO);

}
