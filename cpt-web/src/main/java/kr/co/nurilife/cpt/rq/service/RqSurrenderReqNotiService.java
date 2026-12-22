package kr.co.nurilife.cpt.rq.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : RqSurrenderReqNotiService.java
 * @Description : 해약신청 통지 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.21     박지영         최초생성
 *
 * @author 누리생명 고객포털 개발팀 (박지영)
 * @since 2018.03.21
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface RqSurrenderReqNotiService {

	/**
	 * 해약신청 통지을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 RqSurrenderReqNotiVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registRqSurrenderReqNoti(RqSurrenderReqNotiVO vo) throws Exception;

	/**
	 * 해약신청 통지을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 RqSurrenderReqNotiVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyRqSurrenderReqNoti(RqSurrenderReqNotiVO vo) throws Exception;

	/**
	 * 해약신청 통지을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 RqSurrenderReqNotiVO
	 * @return void형
	 * @exception Exception
	 */
	void removeRqSurrenderReqNoti(RqSurrenderReqNotiVO vo) throws Exception;

	/**
	 * 해약신청 통지을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RqSurrenderReqNotiVO
	 * @return 조회한 해약신청 통지
	 * @exception Exception
	 */
	RqSurrenderReqNotiVO retrieveRqSurrenderReqNoti(RqSurrenderReqNotiVO vo) throws Exception;

	/**
	 * 해약신청 통지 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 해약신청 통지 목록
	 * @exception Exception
	 */
	List<?> retrieveRqSurrenderReqNotiList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 해약신청 통지 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 해약신청 통지 총 갯수
	 * @exception
	 */
	int retrieveRqSurrenderReqNotiListCnt(CmmDefaultVO searchVO);

}
