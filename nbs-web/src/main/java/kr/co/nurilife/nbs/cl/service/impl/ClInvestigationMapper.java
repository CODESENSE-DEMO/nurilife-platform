package kr.co.nurilife.nbs.cl.service.impl;

import java.util.List;

import kr.co.nurilife.nbs.cl.service.ClInvestigationVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : ClInvestigationMapper.java
 * @Description : 보험금조사 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.06     조은비         최초생성
 *
 * @author 누리생명 신계약시스템 구축 TF (조은비)
 * @since 2016.05.06
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("clInvestigationMapper")
public interface ClInvestigationMapper {

	/** 보험금조사 등록 */
	void registClInvestigation(ClInvestigationVO vo) throws Exception;

	/** 보험금조사 수정 */
	void modifyClInvestigation(ClInvestigationVO vo) throws Exception;

	/** 보험금조사 삭제 */
	void removeClInvestigation(ClInvestigationVO vo) throws Exception;

	/** 보험금조사 상세조회 */
	ClInvestigationVO retrieveClInvestigation(ClInvestigationVO vo) throws Exception;

	/** 보험금조사 목록조회 */
	List<?> retrieveClInvestigationList(CmmDefaultVO searchVO) throws Exception;

	/** 보험금조사 목록 건수 */
	int retrieveClInvestigationListCnt(CmmDefaultVO searchVO);

}
