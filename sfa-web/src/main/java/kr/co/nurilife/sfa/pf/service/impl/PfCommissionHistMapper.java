package kr.co.nurilife.sfa.pf.service.impl;

import java.util.List;

import kr.co.nurilife.sfa.pf.service.PfCommissionHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : PfCommissionHistMapper.java
 * @Description : 모집수수료 변경이력 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.18     이정민         최초생성
 *
 * @author 누리생명 영업지원시스템 개발팀 (이정민)
 * @since 2015.07.18
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("pfCommissionHistMapper")
public interface PfCommissionHistMapper {

	/** 모집수수료 변경이력 등록 */
	void registPfCommissionHist(PfCommissionHistVO vo) throws Exception;

	/** 모집수수료 변경이력 수정 */
	void modifyPfCommissionHist(PfCommissionHistVO vo) throws Exception;

	/** 모집수수료 변경이력 삭제 */
	void removePfCommissionHist(PfCommissionHistVO vo) throws Exception;

	/** 모집수수료 변경이력 상세조회 */
	PfCommissionHistVO retrievePfCommissionHist(PfCommissionHistVO vo) throws Exception;

	/** 모집수수료 변경이력 목록조회 */
	List<?> retrievePfCommissionHistList(CmmDefaultVO searchVO) throws Exception;

	/** 모집수수료 변경이력 목록 건수 */
	int retrievePfCommissionHistListCnt(CmmDefaultVO searchVO);

}
