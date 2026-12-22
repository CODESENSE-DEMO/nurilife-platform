package kr.co.nurilife.sfa.ac.service.impl;

import java.util.List;

import kr.co.nurilife.sfa.ac.service.AcProposalAprvVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : AcProposalAprvMapper.java
 * @Description : 가입설계 결재 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.20     강민호         최초생성
 * @ 2023.10.02     신미경         CSR-2023-0040 상품 개정 반영
 *
 * @author 누리생명 영업지원시스템 개발팀 (강민호)
 * @since 2015.07.20
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("acProposalAprvMapper")
public interface AcProposalAprvMapper {

	/** 가입설계 결재 등록 */
	void registAcProposalAprv(AcProposalAprvVO vo) throws Exception;

	/** 가입설계 결재 수정 */
	void modifyAcProposalAprv(AcProposalAprvVO vo) throws Exception;

	/** 가입설계 결재 삭제 */
	void removeAcProposalAprv(AcProposalAprvVO vo) throws Exception;

	/** 가입설계 결재 상세조회 */
	AcProposalAprvVO retrieveAcProposalAprv(AcProposalAprvVO vo) throws Exception;

	/** 가입설계 결재 목록조회 */
	List<?> retrieveAcProposalAprvList(CmmDefaultVO searchVO) throws Exception;

	/** 가입설계 결재 목록 건수 */
	int retrieveAcProposalAprvListCnt(CmmDefaultVO searchVO);

}
