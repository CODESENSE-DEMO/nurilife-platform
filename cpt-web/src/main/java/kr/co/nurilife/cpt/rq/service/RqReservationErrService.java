package kr.co.nurilife.cpt.rq.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : RqReservationErrService.java
 * @Description : 상담예약 오류 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.08     권혁진         최초생성
 * @ 2019.03.24     이정민         CSR-2019-0808 차세대 전환 대응
 * @ 2019.07.28     오지은         CSR-2019-0803 화면 항목 변경
 * @ 2020.04.28     조은비         CSR-2020-0587 정렬순서 변경
 * @ 2021.06.16     이정민         CSR-2021-0762 페이징 오류 수정
 *
 * @author 누리생명 고객포털 개발팀 (권혁진)
 * @since 2018.03.08
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface RqReservationErrService {

	/**
	 * 상담예약 오류을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 RqReservationErrVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registRqReservationErr(RqReservationErrVO vo) throws Exception;

	/**
	 * 상담예약 오류을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 RqReservationErrVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyRqReservationErr(RqReservationErrVO vo) throws Exception;

	/**
	 * 상담예약 오류을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 RqReservationErrVO
	 * @return void형
	 * @exception Exception
	 */
	void removeRqReservationErr(RqReservationErrVO vo) throws Exception;

	/**
	 * 상담예약 오류을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RqReservationErrVO
	 * @return 조회한 상담예약 오류
	 * @exception Exception
	 */
	RqReservationErrVO retrieveRqReservationErr(RqReservationErrVO vo) throws Exception;

	/**
	 * 상담예약 오류 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 상담예약 오류 목록
	 * @exception Exception
	 */
	List<?> retrieveRqReservationErrList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 상담예약 오류 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 상담예약 오류 총 갯수
	 * @exception
	 */
	int retrieveRqReservationErrListCnt(CmmDefaultVO searchVO);

}
