package kr.co.nurilife.ccs.ct.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : CtJobRequestAprvService.java
 * @Description : 업무의뢰 결재 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.03     한승우         최초생성
 *
 * @author 누리생명 콜센터시스템 개발팀 (한승우)
 * @since 2013.09.03
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface CtJobRequestAprvService {

	/**
	 * 업무의뢰 결재을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CtJobRequestAprvVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertCtJobRequestAprv(CtJobRequestAprvVO vo) throws Exception;

	/**
	 * 업무의뢰 결재을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CtJobRequestAprvVO
	 * @return void형
	 * @exception Exception
	 */
	void updateCtJobRequestAprv(CtJobRequestAprvVO vo) throws Exception;

	/**
	 * 업무의뢰 결재을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CtJobRequestAprvVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteCtJobRequestAprv(CtJobRequestAprvVO vo) throws Exception;

	/**
	 * 업무의뢰 결재을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CtJobRequestAprvVO
	 * @return 조회한 업무의뢰 결재
	 * @exception Exception
	 */
	CtJobRequestAprvVO selectCtJobRequestAprv(CtJobRequestAprvVO vo) throws Exception;

	/**
	 * 업무의뢰 결재 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 업무의뢰 결재 목록
	 * @exception Exception
	 */
	List<?> selectCtJobRequestAprvList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 업무의뢰 결재 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 업무의뢰 결재 총 갯수
	 * @exception
	 */
	int selectCtJobRequestAprvListTotCnt(CmmDefaultVO searchVO);

}
