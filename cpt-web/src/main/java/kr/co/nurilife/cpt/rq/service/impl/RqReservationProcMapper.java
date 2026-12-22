package kr.co.nurilife.cpt.rq.service.impl;

import java.util.List;
import java.util.Map;

import kr.co.nurilife.cpt.rq.service.RqReservationVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : RqReservationProcMapper.java
 * @Description : 상담예약 처리 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.04     이정민         최초생성
 * @ 2019.10.16     권혁진         CSR-2019-0109 불필요 로그 정리
 * @ 2023.01.19     서준호         CSR-2023-0272 성능 개선(인덱스 힌트 추가)
 * @ 2023.08.05     황보람         CSR-2023-0098 차세대 전환 대응
 *
 * @author 누리생명 고객포털 개발팀 (이정민)
 * @since 2018.03.04
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("rqReservationProcMapper")
public interface RqReservationProcMapper {

	/** 처리할 행을 잠그고 조회 */
	RqReservationVO selectForUpdate(String reserveNo) throws Exception;

	/** 이전 상태가 그대로일 때만 바꾼다 */
	int updateStatus(Map<String, Object> param) throws Exception;

	/** 상태별 건수/금액 */
	List<?> selectStatusSummary(CmmDefaultVO searchVO) throws Exception;

	/** 기한 경과 건 */
	List<RqReservationVO> selectOverdue(Map<String, Object> param) throws Exception;

	/** 연계 대상 건 */
	List<RqReservationVO> selectForExport(String stdDt) throws Exception;

	/** 다음 이력순번 */
	int selectNextHistSeq(String reserveNo) throws Exception;

	/** 처리 이력 */
	List<?> selectHistory(String reserveNo) throws Exception;

	/** 다음 통지순번 */
	int selectNextNotiSeq(String reserveNo) throws Exception;

	int deleteDaySum(String stdDt) throws Exception;

	int insertDaySum(Map<String, Object> param) throws Exception;

	/** 다음 오류순번 */
	int selectNextErrSeq(String reserveNo) throws Exception;
}
