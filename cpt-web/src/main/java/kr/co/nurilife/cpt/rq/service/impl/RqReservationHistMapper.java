package kr.co.nurilife.cpt.rq.service.impl;

import java.util.List;

import kr.co.nurilife.cpt.rq.service.RqReservationHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : RqReservationHistMapper.java
 * @Description : 상담예약 변경이력 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.18     오지은         최초생성
 * @ 2020.10.25     강민호         CSR-2020-0866 불필요 로그 정리
 * @ 2022.03.04     최동욱         CSR-2022-0458 불필요 로그 정리
 * @ 2023.12.12     권혁진         CSR-2023-0784 권한 체크 추가
 * @ 2024.03.19     장혜린         CSR-2024-0509 금감원 지적사항 반영
 *
 * @author 누리생명 고객포털 개발팀 (오지은)
 * @since 2018.03.18
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("rqReservationHistMapper")
public interface RqReservationHistMapper {

	/** 상담예약 변경이력 등록 */
	void registRqReservationHist(RqReservationHistVO vo) throws Exception;

	/** 상담예약 변경이력 수정 */
	void modifyRqReservationHist(RqReservationHistVO vo) throws Exception;

	/** 상담예약 변경이력 삭제 */
	void removeRqReservationHist(RqReservationHistVO vo) throws Exception;

	/** 상담예약 변경이력 상세조회 */
	RqReservationHistVO retrieveRqReservationHist(RqReservationHistVO vo) throws Exception;

	/** 상담예약 변경이력 목록조회 */
	List<?> retrieveRqReservationHistList(CmmDefaultVO searchVO) throws Exception;

	/** 상담예약 변경이력 목록 건수 */
	int retrieveRqReservationHistListCnt(CmmDefaultVO searchVO);

}
