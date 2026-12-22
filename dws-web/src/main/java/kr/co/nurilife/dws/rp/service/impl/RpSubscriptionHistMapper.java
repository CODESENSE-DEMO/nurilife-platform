package kr.co.nurilife.dws.rp.service.impl;

import java.util.List;

import kr.co.nurilife.dws.rp.service.RpSubscriptionHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : RpSubscriptionHistMapper.java
 * @Description : 보고서구독 변경이력 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.18     이정민         최초생성
 * @ 2020.03.23     신미경         CSR-2020-0060 개인정보 마스킹 적용
 *
 * @author 누리생명 정보계시스템 개발팀 (이정민)
 * @since 2017.01.18
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("rpSubscriptionHistMapper")
public interface RpSubscriptionHistMapper {

	/** 보고서구독 변경이력 등록 */
	void registRpSubscriptionHist(RpSubscriptionHistVO vo) throws Exception;

	/** 보고서구독 변경이력 수정 */
	void modifyRpSubscriptionHist(RpSubscriptionHistVO vo) throws Exception;

	/** 보고서구독 변경이력 삭제 */
	void removeRpSubscriptionHist(RpSubscriptionHistVO vo) throws Exception;

	/** 보고서구독 변경이력 상세조회 */
	RpSubscriptionHistVO retrieveRpSubscriptionHist(RpSubscriptionHistVO vo) throws Exception;

	/** 보고서구독 변경이력 목록조회 */
	List<?> retrieveRpSubscriptionHistList(CmmDefaultVO searchVO) throws Exception;

	/** 보고서구독 변경이력 목록 건수 */
	int retrieveRpSubscriptionHistListCnt(CmmDefaultVO searchVO);

}
