package kr.co.nurilife.sfa.ac.service.impl;

import java.util.List;

import kr.co.nurilife.sfa.ac.service.AcProposalHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : AcProposalHistMapper.java
 * @Description : 가입설계 변경이력 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.04     서준호         최초생성
 * @ 2023.03.12     윤태식         CSR-2023-0217 상품 개정 반영
 *
 * @author 누리생명 영업지원시스템 개발팀 (서준호)
 * @since 2015.07.04
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("acProposalHistMapper")
public interface AcProposalHistMapper {

	/** 가입설계 변경이력 등록 */
	void registAcProposalHist(AcProposalHistVO vo) throws Exception;

	/** 가입설계 변경이력 수정 */
	void modifyAcProposalHist(AcProposalHistVO vo) throws Exception;

	/** 가입설계 변경이력 삭제 */
	void removeAcProposalHist(AcProposalHistVO vo) throws Exception;

	/** 가입설계 변경이력 상세조회 */
	AcProposalHistVO retrieveAcProposalHist(AcProposalHistVO vo) throws Exception;

	/** 가입설계 변경이력 목록조회 */
	List<?> retrieveAcProposalHistList(CmmDefaultVO searchVO) throws Exception;

	/** 가입설계 변경이력 목록 건수 */
	int retrieveAcProposalHistListCnt(CmmDefaultVO searchVO);

}
