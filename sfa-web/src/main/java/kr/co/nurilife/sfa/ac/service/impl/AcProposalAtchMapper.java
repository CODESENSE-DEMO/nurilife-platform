package kr.co.nurilife.sfa.ac.service.impl;

import java.util.List;

import kr.co.nurilife.sfa.ac.service.AcProposalAtchVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : AcProposalAtchMapper.java
 * @Description : 가입설계 첨부 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.03     임재현         최초생성
 * @ 2017.10.03     오지은         CSR-2017-0703 페이징 오류 수정
 * @ 2019.07.12     장혜린         CSR-2019-0019 페이징 오류 수정
 * @ 2019.12.26     정수진         CSR-2019-0454 개인정보 마스킹 적용
 * @ 2020.07.10     장혜린         CSR-2020-0657 조회조건 추가
 *
 * @author 누리생명 영업지원시스템 개발팀 (임재현)
 * @since 2015.07.03
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("acProposalAtchMapper")
public interface AcProposalAtchMapper {

	/** 가입설계 첨부 등록 */
	void registAcProposalAtch(AcProposalAtchVO vo) throws Exception;

	/** 가입설계 첨부 수정 */
	void modifyAcProposalAtch(AcProposalAtchVO vo) throws Exception;

	/** 가입설계 첨부 삭제 */
	void removeAcProposalAtch(AcProposalAtchVO vo) throws Exception;

	/** 가입설계 첨부 상세조회 */
	AcProposalAtchVO retrieveAcProposalAtch(AcProposalAtchVO vo) throws Exception;

	/** 가입설계 첨부 목록조회 */
	List<?> retrieveAcProposalAtchList(CmmDefaultVO searchVO) throws Exception;

	/** 가입설계 첨부 목록 건수 */
	int retrieveAcProposalAtchListCnt(CmmDefaultVO searchVO);

}
