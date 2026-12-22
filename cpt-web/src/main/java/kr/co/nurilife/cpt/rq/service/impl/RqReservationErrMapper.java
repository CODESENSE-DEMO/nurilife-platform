package kr.co.nurilife.cpt.rq.service.impl;

import java.util.List;

import kr.co.nurilife.cpt.rq.service.RqReservationErrVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : RqReservationErrMapper.java
 * @Description : 상담예약 오류 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.18     장혜린         최초생성
 * @ 2021.11.16     최동욱         CSR-2021-0619 상품 개정 반영
 *
 * @author 누리생명 고객포털 개발팀 (장혜린)
 * @since 2018.03.18
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("rqReservationErrMapper")
public interface RqReservationErrMapper {

	/** 상담예약 오류 등록 */
	void registRqReservationErr(RqReservationErrVO vo) throws Exception;

	/** 상담예약 오류 수정 */
	void modifyRqReservationErr(RqReservationErrVO vo) throws Exception;

	/** 상담예약 오류 삭제 */
	void removeRqReservationErr(RqReservationErrVO vo) throws Exception;

	/** 상담예약 오류 상세조회 */
	RqReservationErrVO retrieveRqReservationErr(RqReservationErrVO vo) throws Exception;

	/** 상담예약 오류 목록조회 */
	List<?> retrieveRqReservationErrList(CmmDefaultVO searchVO) throws Exception;

	/** 상담예약 오류 목록 건수 */
	int retrieveRqReservationErrListCnt(CmmDefaultVO searchVO);

}
