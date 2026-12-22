package kr.co.nurilife.dws.rp.service.impl;

import java.util.List;
import java.util.Map;

import kr.co.nurilife.dws.rp.service.RpSubscriptionVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : RpSubscriptionProcMapper.java
 * @Description : 보고서구독 처리 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.21     한승우         최초생성
 * @ 2020.02.05     황보람         CSR-2020-0582 상품 개정 반영
 * @ 2020.07.07     이정민         CSR-2020-0409 성능 개선(인덱스 힌트 추가)
 * @ 2021.07.17     장혜린         CSR-2021-0197 권한 체크 추가
 *
 * @author 누리생명 정보계시스템 개발팀 (한승우)
 * @since 2017.01.21
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("rpSubscriptionProcMapper")
public interface RpSubscriptionProcMapper {

	/** 처리할 행을 잠그고 조회 */
	RpSubscriptionVO selectForUpdate(String subscNo) throws Exception;

	/** 이전 상태가 그대로일 때만 바꾼다 */
	int updateStatus(Map<String, Object> param) throws Exception;

	/** 상태별 건수/금액 */
	List<?> selectStatusSummary(CmmDefaultVO searchVO) throws Exception;

	/** 기한 경과 건 */
	List<RpSubscriptionVO> selectOverdue(Map<String, Object> param) throws Exception;

	/** 연계 대상 건 */
	List<RpSubscriptionVO> selectForExport(String stdDt) throws Exception;

	/** 다음 이력순번 */
	int selectNextHistSeq(String subscNo) throws Exception;

	/** 처리 이력 */
	List<?> selectHistory(String subscNo) throws Exception;

	/** 다음 통지순번 */
	int selectNextNotiSeq(String subscNo) throws Exception;

	int deleteDaySum(String stdDt) throws Exception;

	int insertDaySum(Map<String, Object> param) throws Exception;

	/** 다음 오류순번 */
	int selectNextErrSeq(String subscNo) throws Exception;
}
