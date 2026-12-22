package kr.co.nurilife.sfa.ac.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : AcProposalAprvService.java
 * @Description : 가입설계 결재 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.20     서준호         최초생성
 * @ 2018.04.20     서준호         CSR-2018-0374 컬럼 추가에 따른 수정
 * @ 2021.03.07     한승우         CSR-2021-0369 검색조건 기본값 변경
 * @ 2022.03.07     신미경         CSR-2022-0068 금감원 지적사항 반영
 *
 * @author 누리생명 영업지원시스템 개발팀 (서준호)
 * @since 2015.07.20
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface AcProposalAprvService {

	/**
	 * 가입설계 결재을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 AcProposalAprvVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registAcProposalAprv(AcProposalAprvVO vo) throws Exception;

	/**
	 * 가입설계 결재을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 AcProposalAprvVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyAcProposalAprv(AcProposalAprvVO vo) throws Exception;

	/**
	 * 가입설계 결재을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 AcProposalAprvVO
	 * @return void형
	 * @exception Exception
	 */
	void removeAcProposalAprv(AcProposalAprvVO vo) throws Exception;

	/**
	 * 가입설계 결재을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 AcProposalAprvVO
	 * @return 조회한 가입설계 결재
	 * @exception Exception
	 */
	AcProposalAprvVO retrieveAcProposalAprv(AcProposalAprvVO vo) throws Exception;

	/**
	 * 가입설계 결재 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 가입설계 결재 목록
	 * @exception Exception
	 */
	List<?> retrieveAcProposalAprvList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 가입설계 결재 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 가입설계 결재 총 갯수
	 * @exception
	 */
	int retrieveAcProposalAprvListCnt(CmmDefaultVO searchVO);

}
