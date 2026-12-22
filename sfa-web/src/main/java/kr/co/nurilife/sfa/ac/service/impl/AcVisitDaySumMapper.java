package kr.co.nurilife.sfa.ac.service.impl;

import java.util.List;

import kr.co.nurilife.sfa.ac.service.AcVisitDaySumVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : AcVisitDaySumMapper.java
 * @Description : 방문활동 일집계 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.09     이정민         최초생성
 *
 * @author 누리생명 영업지원시스템 개발팀 (이정민)
 * @since 2015.07.09
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("acVisitDaySumMapper")
public interface AcVisitDaySumMapper {

	/** 방문활동 일집계 등록 */
	void registAcVisitDaySum(AcVisitDaySumVO vo) throws Exception;

	/** 방문활동 일집계 수정 */
	void modifyAcVisitDaySum(AcVisitDaySumVO vo) throws Exception;

	/** 방문활동 일집계 삭제 */
	void removeAcVisitDaySum(AcVisitDaySumVO vo) throws Exception;

	/** 방문활동 일집계 상세조회 */
	AcVisitDaySumVO retrieveAcVisitDaySum(AcVisitDaySumVO vo) throws Exception;

	/** 방문활동 일집계 목록조회 */
	List<?> retrieveAcVisitDaySumList(CmmDefaultVO searchVO) throws Exception;

	/** 방문활동 일집계 목록 건수 */
	int retrieveAcVisitDaySumListCnt(CmmDefaultVO searchVO);

}
