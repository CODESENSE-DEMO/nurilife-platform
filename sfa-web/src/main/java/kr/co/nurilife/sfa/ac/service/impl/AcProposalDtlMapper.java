package kr.co.nurilife.sfa.ac.service.impl;

import java.util.List;

import kr.co.nurilife.sfa.ac.service.AcProposalDtlVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : AcProposalDtlMapper.java
 * @Description : 가입설계 상세 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.15     윤태식         최초생성
 *
 * @author 누리생명 영업지원시스템 개발팀 (윤태식)
 * @since 2015.07.15
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("acProposalDtlMapper")
public interface AcProposalDtlMapper {

	/** 가입설계 상세 등록 */
	void registAcProposalDtl(AcProposalDtlVO vo) throws Exception;

	/** 가입설계 상세 수정 */
	void modifyAcProposalDtl(AcProposalDtlVO vo) throws Exception;

	/** 가입설계 상세 삭제 */
	void removeAcProposalDtl(AcProposalDtlVO vo) throws Exception;

	/** 가입설계 상세 상세조회 */
	AcProposalDtlVO retrieveAcProposalDtl(AcProposalDtlVO vo) throws Exception;

	/** 가입설계 상세 목록조회 */
	List<?> retrieveAcProposalDtlList(CmmDefaultVO searchVO) throws Exception;

	/** 가입설계 상세 목록 건수 */
	int retrieveAcProposalDtlListCnt(CmmDefaultVO searchVO);

}
