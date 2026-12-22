package kr.co.nurilife.sfa.ac.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : AcProposalDtlService.java
 * @Description : 가입설계 상세 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.06     윤태식         최초생성
 * @ 2017.12.27     윤태식         CSR-2017-0785 정렬순서 변경
 * @ 2022.03.19     조은비         CSR-2022-0314 금감원 지적사항 반영
 *
 * @author 누리생명 영업지원시스템 개발팀 (윤태식)
 * @since 2015.07.06
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface AcProposalDtlService {

	/**
	 * 가입설계 상세을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 AcProposalDtlVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registAcProposalDtl(AcProposalDtlVO vo) throws Exception;

	/**
	 * 가입설계 상세을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 AcProposalDtlVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyAcProposalDtl(AcProposalDtlVO vo) throws Exception;

	/**
	 * 가입설계 상세을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 AcProposalDtlVO
	 * @return void형
	 * @exception Exception
	 */
	void removeAcProposalDtl(AcProposalDtlVO vo) throws Exception;

	/**
	 * 가입설계 상세을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 AcProposalDtlVO
	 * @return 조회한 가입설계 상세
	 * @exception Exception
	 */
	AcProposalDtlVO retrieveAcProposalDtl(AcProposalDtlVO vo) throws Exception;

	/**
	 * 가입설계 상세 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 가입설계 상세 목록
	 * @exception Exception
	 */
	List<?> retrieveAcProposalDtlList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 가입설계 상세 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 가입설계 상세 총 갯수
	 * @exception
	 */
	int retrieveAcProposalDtlListCnt(CmmDefaultVO searchVO);

}
