package kr.co.nurilife.dws.rp.service.impl;

import java.util.List;

import kr.co.nurilife.dws.rp.service.RpSubscriptionErrVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : RpSubscriptionErrMapper.java
 * @Description : 보고서구독 오류 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.16     윤태식         최초생성
 * @ 2018.09.08     최동욱         CSR-2018-0656 조회조건 추가
 * @ 2020.09.18     박지영         CSR-2020-0492 컬럼 추가에 따른 수정
 *
 * @author 누리생명 정보계시스템 개발팀 (윤태식)
 * @since 2017.01.16
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("rpSubscriptionErrMapper")
public interface RpSubscriptionErrMapper {

	/** 보고서구독 오류 등록 */
	void registRpSubscriptionErr(RpSubscriptionErrVO vo) throws Exception;

	/** 보고서구독 오류 수정 */
	void modifyRpSubscriptionErr(RpSubscriptionErrVO vo) throws Exception;

	/** 보고서구독 오류 삭제 */
	void removeRpSubscriptionErr(RpSubscriptionErrVO vo) throws Exception;

	/** 보고서구독 오류 상세조회 */
	RpSubscriptionErrVO retrieveRpSubscriptionErr(RpSubscriptionErrVO vo) throws Exception;

	/** 보고서구독 오류 목록조회 */
	List<?> retrieveRpSubscriptionErrList(CmmDefaultVO searchVO) throws Exception;

	/** 보고서구독 오류 목록 건수 */
	int retrieveRpSubscriptionErrListCnt(CmmDefaultVO searchVO);

}
