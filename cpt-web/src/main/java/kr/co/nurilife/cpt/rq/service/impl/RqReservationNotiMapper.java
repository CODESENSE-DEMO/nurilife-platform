package kr.co.nurilife.cpt.rq.service.impl;

import java.util.List;

import kr.co.nurilife.cpt.rq.service.RqReservationNotiVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : RqReservationNotiMapper.java
 * @Description : 상담예약 통지 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.02     이정민         최초생성
 * @ 2020.07.26     조은비         CSR-2020-0616 운영 오류 수정
 * @ 2023.08.15     권혁진         CSR-2023-0641 예외처리 보완
 * @ 2024.04.24     임재현         CSR-2024-0457 신규 상품 대응
 *
 * @author 누리생명 고객포털 개발팀 (이정민)
 * @since 2018.03.02
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("rqReservationNotiMapper")
public interface RqReservationNotiMapper {

	/** 상담예약 통지 등록 */
	void registRqReservationNoti(RqReservationNotiVO vo) throws Exception;

	/** 상담예약 통지 수정 */
	void modifyRqReservationNoti(RqReservationNotiVO vo) throws Exception;

	/** 상담예약 통지 삭제 */
	void removeRqReservationNoti(RqReservationNotiVO vo) throws Exception;

	/** 상담예약 통지 상세조회 */
	RqReservationNotiVO retrieveRqReservationNoti(RqReservationNotiVO vo) throws Exception;

	/** 상담예약 통지 목록조회 */
	List<?> retrieveRqReservationNotiList(CmmDefaultVO searchVO) throws Exception;

	/** 상담예약 통지 목록 건수 */
	int retrieveRqReservationNotiListCnt(CmmDefaultVO searchVO);

}
