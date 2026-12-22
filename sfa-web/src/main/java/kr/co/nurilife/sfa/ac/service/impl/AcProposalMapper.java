package kr.co.nurilife.sfa.ac.service.impl;

import java.util.List;

import kr.co.nurilife.sfa.ac.service.AcProposalVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : AcProposalMapper.java
 * @Description : 가입설계 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.09     한승우         최초생성
 * @ 2017.08.14     이정민         CSR-2017-0662 페이징 오류 수정
 * @ 2020.06.05     장혜린         CSR-2020-0650 차세대 전환 대응
 * @ 2020.09.05     정수진         CSR-2020-0649 조회조건 추가
 * @ 2024.06.08     윤태식         CSR-2024-0192 권한 체크 추가
 *
 * @author 누리생명 영업지원시스템 개발팀 (한승우)
 * @since 2015.07.09
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("acProposalMapper")
public interface AcProposalMapper {

	/** 가입설계 등록 */
	void registAcProposal(AcProposalVO vo) throws Exception;

	/** 가입설계 수정 */
	void modifyAcProposal(AcProposalVO vo) throws Exception;

	/** 가입설계 삭제 */
	void removeAcProposal(AcProposalVO vo) throws Exception;

	/** 가입설계 상세조회 */
	AcProposalVO retrieveAcProposal(AcProposalVO vo) throws Exception;

	/** 가입설계 목록조회 */
	List<?> retrieveAcProposalList(CmmDefaultVO searchVO) throws Exception;

	/** 가입설계 목록 건수 */
	int retrieveAcProposalListCnt(CmmDefaultVO searchVO);

}
