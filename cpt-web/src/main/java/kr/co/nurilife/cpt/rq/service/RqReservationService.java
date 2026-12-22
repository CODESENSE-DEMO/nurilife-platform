package kr.co.nurilife.cpt.rq.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : RqReservationService.java
 * @Description : 상담예약 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.25     한승우         최초생성
 * @ 2019.11.06     강민호         CSR-2019-0833 화면 항목 변경
 * @ 2019.12.21     황보람         CSR-2019-0146 성능 개선(인덱스 힌트 추가)
 * @ 2021.11.26     강민호         CSR-2021-0896 운영 오류 수정
 *
 * @author 누리생명 고객포털 개발팀 (한승우)
 * @since 2018.03.25
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface RqReservationService {

	/**
	 * 상담예약을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 RqReservationVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registRqReservation(RqReservationVO vo) throws Exception;

	/**
	 * 상담예약을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 RqReservationVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyRqReservation(RqReservationVO vo) throws Exception;

	/**
	 * 상담예약을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 RqReservationVO
	 * @return void형
	 * @exception Exception
	 */
	void removeRqReservation(RqReservationVO vo) throws Exception;

	/**
	 * 상담예약을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RqReservationVO
	 * @return 조회한 상담예약
	 * @exception Exception
	 */
	RqReservationVO retrieveRqReservation(RqReservationVO vo) throws Exception;

	/**
	 * 상담예약 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 상담예약 목록
	 * @exception Exception
	 */
	List<?> retrieveRqReservationList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 상담예약 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 상담예약 총 갯수
	 * @exception
	 */
	int retrieveRqReservationListCnt(CmmDefaultVO searchVO);

}
