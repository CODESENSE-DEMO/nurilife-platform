package kr.co.nurilife.ccs.ct.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : CtJobRequestTrgtService.java
 * @Description : 업무의뢰 처리대상 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.15     최동욱         최초생성
 *
 * @author 누리생명 콜센터시스템 개발팀 (최동욱)
 * @since 2013.09.15
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface CtJobRequestTrgtService {

	/**
	 * 업무의뢰 처리대상을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CtJobRequestTrgtVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertCtJobRequestTrgt(CtJobRequestTrgtVO vo) throws Exception;

	/**
	 * 업무의뢰 처리대상을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CtJobRequestTrgtVO
	 * @return void형
	 * @exception Exception
	 */
	void updateCtJobRequestTrgt(CtJobRequestTrgtVO vo) throws Exception;

	/**
	 * 업무의뢰 처리대상을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CtJobRequestTrgtVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteCtJobRequestTrgt(CtJobRequestTrgtVO vo) throws Exception;

	/**
	 * 업무의뢰 처리대상을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CtJobRequestTrgtVO
	 * @return 조회한 업무의뢰 처리대상
	 * @exception Exception
	 */
	CtJobRequestTrgtVO selectCtJobRequestTrgt(CtJobRequestTrgtVO vo) throws Exception;

	/**
	 * 업무의뢰 처리대상 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 업무의뢰 처리대상 목록
	 * @exception Exception
	 */
	List<?> selectCtJobRequestTrgtList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 업무의뢰 처리대상 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 업무의뢰 처리대상 총 갯수
	 * @exception
	 */
	int selectCtJobRequestTrgtListTotCnt(CmmDefaultVO searchVO);

}
