package kr.co.nurilife.cpt.rq.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : RqReservationHistService.java
 * @Description : 상담예약 변경이력 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.18     한승우         최초생성
 * @ 2019.08.10     한승우         CSR-2019-0301 상품 개정 반영
 * @ 2022.05.22     오지은         CSR-2022-0092 개인정보 마스킹 적용
 * @ 2023.12.18     강민호         CSR-2023-0700 화면 항목 변경
 *
 * @author 누리생명 고객포털 개발팀 (한승우)
 * @since 2018.03.18
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface RqReservationHistService {

	/**
	 * 상담예약 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 RqReservationHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registRqReservationHist(RqReservationHistVO vo) throws Exception;

	/**
	 * 상담예약 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 RqReservationHistVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyRqReservationHist(RqReservationHistVO vo) throws Exception;

	/**
	 * 상담예약 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 RqReservationHistVO
	 * @return void형
	 * @exception Exception
	 */
	void removeRqReservationHist(RqReservationHistVO vo) throws Exception;

	/**
	 * 상담예약 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RqReservationHistVO
	 * @return 조회한 상담예약 변경이력
	 * @exception Exception
	 */
	RqReservationHistVO retrieveRqReservationHist(RqReservationHistVO vo) throws Exception;

	/**
	 * 상담예약 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 상담예약 변경이력 목록
	 * @exception Exception
	 */
	List<?> retrieveRqReservationHistList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 상담예약 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 상담예약 변경이력 총 갯수
	 * @exception
	 */
	int retrieveRqReservationHistListCnt(CmmDefaultVO searchVO);

}
