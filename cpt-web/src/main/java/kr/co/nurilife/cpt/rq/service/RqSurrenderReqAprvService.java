package kr.co.nurilife.cpt.rq.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : RqSurrenderReqAprvService.java
 * @Description : 해약신청 결재 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.18     권혁진         최초생성
 *
 * @author 누리생명 고객포털 개발팀 (권혁진)
 * @since 2018.03.18
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface RqSurrenderReqAprvService {

	/**
	 * 해약신청 결재을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 RqSurrenderReqAprvVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registRqSurrenderReqAprv(RqSurrenderReqAprvVO vo) throws Exception;

	/**
	 * 해약신청 결재을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 RqSurrenderReqAprvVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyRqSurrenderReqAprv(RqSurrenderReqAprvVO vo) throws Exception;

	/**
	 * 해약신청 결재을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 RqSurrenderReqAprvVO
	 * @return void형
	 * @exception Exception
	 */
	void removeRqSurrenderReqAprv(RqSurrenderReqAprvVO vo) throws Exception;

	/**
	 * 해약신청 결재을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RqSurrenderReqAprvVO
	 * @return 조회한 해약신청 결재
	 * @exception Exception
	 */
	RqSurrenderReqAprvVO retrieveRqSurrenderReqAprv(RqSurrenderReqAprvVO vo) throws Exception;

	/**
	 * 해약신청 결재 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 해약신청 결재 목록
	 * @exception Exception
	 */
	List<?> retrieveRqSurrenderReqAprvList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 해약신청 결재 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 해약신청 결재 총 갯수
	 * @exception
	 */
	int retrieveRqSurrenderReqAprvListCnt(CmmDefaultVO searchVO);

}
