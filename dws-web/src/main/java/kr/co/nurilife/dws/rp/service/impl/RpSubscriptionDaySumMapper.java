package kr.co.nurilife.dws.rp.service.impl;

import java.util.List;

import kr.co.nurilife.dws.rp.service.RpSubscriptionDaySumVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : RpSubscriptionDaySumMapper.java
 * @Description : 보고서구독 일집계 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.06     윤태식         최초생성
 * @ 2018.10.10     신미경         CSR-2018-0106 페이징 오류 수정
 * @ 2020.06.20     임재현         CSR-2020-0573 권한 체크 추가
 * @ 2020.12.09     강민호         CSR-2020-0202 성능 개선(인덱스 힌트 추가)
 * @ 2022.12.13     서준호         CSR-2022-0110 컬럼 추가에 따른 수정
 *
 * @author 누리생명 정보계시스템 개발팀 (윤태식)
 * @since 2017.01.06
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("rpSubscriptionDaySumMapper")
public interface RpSubscriptionDaySumMapper {

	/** 보고서구독 일집계 등록 */
	void registRpSubscriptionDaySum(RpSubscriptionDaySumVO vo) throws Exception;

	/** 보고서구독 일집계 수정 */
	void modifyRpSubscriptionDaySum(RpSubscriptionDaySumVO vo) throws Exception;

	/** 보고서구독 일집계 삭제 */
	void removeRpSubscriptionDaySum(RpSubscriptionDaySumVO vo) throws Exception;

	/** 보고서구독 일집계 상세조회 */
	RpSubscriptionDaySumVO retrieveRpSubscriptionDaySum(RpSubscriptionDaySumVO vo) throws Exception;

	/** 보고서구독 일집계 목록조회 */
	List<?> retrieveRpSubscriptionDaySumList(CmmDefaultVO searchVO) throws Exception;

	/** 보고서구독 일집계 목록 건수 */
	int retrieveRpSubscriptionDaySumListCnt(CmmDefaultVO searchVO);

}
