package kr.co.nurilife.sfa.pf.service.impl;

import java.util.List;

import kr.co.nurilife.sfa.pf.service.PfTargetDaySumVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : PfTargetDaySumMapper.java
 * @Description : 영업목표 일집계 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.17     오지은         최초생성
 *
 * @author 누리생명 영업지원시스템 개발팀 (오지은)
 * @since 2015.07.17
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("pfTargetDaySumMapper")
public interface PfTargetDaySumMapper {

	/** 영업목표 일집계 등록 */
	void registPfTargetDaySum(PfTargetDaySumVO vo) throws Exception;

	/** 영업목표 일집계 수정 */
	void modifyPfTargetDaySum(PfTargetDaySumVO vo) throws Exception;

	/** 영업목표 일집계 삭제 */
	void removePfTargetDaySum(PfTargetDaySumVO vo) throws Exception;

	/** 영업목표 일집계 상세조회 */
	PfTargetDaySumVO retrievePfTargetDaySum(PfTargetDaySumVO vo) throws Exception;

	/** 영업목표 일집계 목록조회 */
	List<?> retrievePfTargetDaySumList(CmmDefaultVO searchVO) throws Exception;

	/** 영업목표 일집계 목록 건수 */
	int retrievePfTargetDaySumListCnt(CmmDefaultVO searchVO);

}
