package kr.co.nurilife.cpt.rq.service.impl;

import java.util.List;

import kr.co.nurilife.cpt.rq.service.RqReservationVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : RqReservationMapper.java
 * @Description : 상담예약 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.07     김성훈         최초생성
 * @ 2019.12.27     신미경         CSR-2019-0684 성능 개선(인덱스 힌트 추가)
 * @ 2020.08.24     신미경         CSR-2020-0162 금감원 지적사항 반영
 * @ 2021.03.11     조은비         CSR-2021-0162 차세대 전환 대응
 *
 * @author 누리생명 고객포털 개발팀 (김성훈)
 * @since 2018.03.07
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("rqReservationMapper")
public interface RqReservationMapper {

	/** 상담예약 등록 */
	void registRqReservation(RqReservationVO vo) throws Exception;

	/** 상담예약 수정 */
	void modifyRqReservation(RqReservationVO vo) throws Exception;

	/** 상담예약 삭제 */
	void removeRqReservation(RqReservationVO vo) throws Exception;

	/** 상담예약 상세조회 */
	RqReservationVO retrieveRqReservation(RqReservationVO vo) throws Exception;

	/** 상담예약 목록조회 */
	List<?> retrieveRqReservationList(CmmDefaultVO searchVO) throws Exception;

	/** 상담예약 목록 건수 */
	int retrieveRqReservationListCnt(CmmDefaultVO searchVO);

}
