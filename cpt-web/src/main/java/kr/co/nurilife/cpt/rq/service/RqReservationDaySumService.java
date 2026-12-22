package kr.co.nurilife.cpt.rq.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : RqReservationDaySumService.java
 * @Description : 상담예약 일집계 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.08     권혁진         최초생성
 * @ 2019.02.16     윤태식         CSR-2019-0209 컬럼 추가에 따른 수정
 * @ 2019.11.25     황보람         CSR-2019-0827 운영 오류 수정
 * @ 2022.01.14     박지영         CSR-2022-0090 정렬순서 변경
 * @ 2024.05.07     장혜린         CSR-2024-0132 상품 개정 반영
 *
 * @author 누리생명 고객포털 개발팀 (권혁진)
 * @since 2018.03.08
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface RqReservationDaySumService {

	/**
	 * 상담예약 일집계을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 RqReservationDaySumVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registRqReservationDaySum(RqReservationDaySumVO vo) throws Exception;

	/**
	 * 상담예약 일집계을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 RqReservationDaySumVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyRqReservationDaySum(RqReservationDaySumVO vo) throws Exception;

	/**
	 * 상담예약 일집계을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 RqReservationDaySumVO
	 * @return void형
	 * @exception Exception
	 */
	void removeRqReservationDaySum(RqReservationDaySumVO vo) throws Exception;

	/**
	 * 상담예약 일집계을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RqReservationDaySumVO
	 * @return 조회한 상담예약 일집계
	 * @exception Exception
	 */
	RqReservationDaySumVO retrieveRqReservationDaySum(RqReservationDaySumVO vo) throws Exception;

	/**
	 * 상담예약 일집계 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 상담예약 일집계 목록
	 * @exception Exception
	 */
	List<?> retrieveRqReservationDaySumList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 상담예약 일집계 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 상담예약 일집계 총 갯수
	 * @exception
	 */
	int retrieveRqReservationDaySumListCnt(CmmDefaultVO searchVO);

}
