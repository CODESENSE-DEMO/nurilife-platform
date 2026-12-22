package kr.co.nurilife.cpt.rq.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : RqSurrenderReqService.java
 * @Description : 해약신청 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.24     윤태식         최초생성
 * @ 2024.09.15     조은비         CSR-2024-0275 개인정보 마스킹 적용
 *
 * @author 누리생명 고객포털 개발팀 (윤태식)
 * @since 2018.03.24
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface RqSurrenderReqService {

	/**
	 * 해약신청을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 RqSurrenderReqVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registRqSurrenderReq(RqSurrenderReqVO vo) throws Exception;

	/**
	 * 해약신청을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 RqSurrenderReqVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyRqSurrenderReq(RqSurrenderReqVO vo) throws Exception;

	/**
	 * 해약신청을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 RqSurrenderReqVO
	 * @return void형
	 * @exception Exception
	 */
	void removeRqSurrenderReq(RqSurrenderReqVO vo) throws Exception;

	/**
	 * 해약신청을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RqSurrenderReqVO
	 * @return 조회한 해약신청
	 * @exception Exception
	 */
	RqSurrenderReqVO retrieveRqSurrenderReq(RqSurrenderReqVO vo) throws Exception;

	/**
	 * 해약신청 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 해약신청 목록
	 * @exception Exception
	 */
	List<?> retrieveRqSurrenderReqList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 해약신청 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 해약신청 총 갯수
	 * @exception
	 */
	int retrieveRqSurrenderReqListCnt(CmmDefaultVO searchVO);

}
