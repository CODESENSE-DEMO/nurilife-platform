package kr.co.nurilife.sfa.ac.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : AcProposalHistService.java
 * @Description : 가입설계 변경이력 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.28     정수진         최초생성
 * @ 2021.08.19     서준호         CSR-2021-0375 조회조건 추가
 * @ 2022.04.07     권혁진         CSR-2022-0267 조회조건 추가
 *
 * @author 누리생명 영업지원시스템 개발팀 (정수진)
 * @since 2015.07.28
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface AcProposalHistService {

	/**
	 * 가입설계 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 AcProposalHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registAcProposalHist(AcProposalHistVO vo) throws Exception;

	/**
	 * 가입설계 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 AcProposalHistVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyAcProposalHist(AcProposalHistVO vo) throws Exception;

	/**
	 * 가입설계 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 AcProposalHistVO
	 * @return void형
	 * @exception Exception
	 */
	void removeAcProposalHist(AcProposalHistVO vo) throws Exception;

	/**
	 * 가입설계 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 AcProposalHistVO
	 * @return 조회한 가입설계 변경이력
	 * @exception Exception
	 */
	AcProposalHistVO retrieveAcProposalHist(AcProposalHistVO vo) throws Exception;

	/**
	 * 가입설계 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 가입설계 변경이력 목록
	 * @exception Exception
	 */
	List<?> retrieveAcProposalHistList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 가입설계 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 가입설계 변경이력 총 갯수
	 * @exception
	 */
	int retrieveAcProposalHistListCnt(CmmDefaultVO searchVO);

}
