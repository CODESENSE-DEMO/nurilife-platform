package kr.co.nurilife.cpt.rq.service.impl;

import java.util.List;

import kr.co.nurilife.cpt.rq.service.RqReservationDaySumVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : RqReservationDaySumMapper.java
 * @Description : 상담예약 일집계 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.17     정수진         최초생성
 * @ 2023.12.05     권혁진         CSR-2023-0575 금감원 지적사항 반영
 * @ 2024.06.07     이정민         CSR-2024-0646 조회조건 추가
 *
 * @author 누리생명 고객포털 개발팀 (정수진)
 * @since 2018.03.17
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("rqReservationDaySumMapper")
public interface RqReservationDaySumMapper {

	/** 상담예약 일집계 등록 */
	void registRqReservationDaySum(RqReservationDaySumVO vo) throws Exception;

	/** 상담예약 일집계 수정 */
	void modifyRqReservationDaySum(RqReservationDaySumVO vo) throws Exception;

	/** 상담예약 일집계 삭제 */
	void removeRqReservationDaySum(RqReservationDaySumVO vo) throws Exception;

	/** 상담예약 일집계 상세조회 */
	RqReservationDaySumVO retrieveRqReservationDaySum(RqReservationDaySumVO vo) throws Exception;

	/** 상담예약 일집계 목록조회 */
	List<?> retrieveRqReservationDaySumList(CmmDefaultVO searchVO) throws Exception;

	/** 상담예약 일집계 목록 건수 */
	int retrieveRqReservationDaySumListCnt(CmmDefaultVO searchVO);

}
