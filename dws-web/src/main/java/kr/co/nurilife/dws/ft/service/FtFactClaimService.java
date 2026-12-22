package kr.co.nurilife.dws.ft.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : FtFactClaimService.java
 * @Description : 보험금팩트 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.20     권혁진         최초생성
 * @ 2018.04.09     오지은         CSR-2018-0347 예외처리 보완
 * @ 2023.02.14     오지은         CSR-2023-0704 컬럼 추가에 따른 수정
 *
 * @author 누리생명 정보계시스템 개발팀 (권혁진)
 * @since 2017.01.20
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface FtFactClaimService {

	/**
	 * 보험금팩트을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 FtFactClaimVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registFtFactClaim(FtFactClaimVO vo) throws Exception;

	/**
	 * 보험금팩트을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 FtFactClaimVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyFtFactClaim(FtFactClaimVO vo) throws Exception;

	/**
	 * 보험금팩트을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 FtFactClaimVO
	 * @return void형
	 * @exception Exception
	 */
	void removeFtFactClaim(FtFactClaimVO vo) throws Exception;

	/**
	 * 보험금팩트을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 FtFactClaimVO
	 * @return 조회한 보험금팩트
	 * @exception Exception
	 */
	FtFactClaimVO retrieveFtFactClaim(FtFactClaimVO vo) throws Exception;

	/**
	 * 보험금팩트 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 보험금팩트 목록
	 * @exception Exception
	 */
	List<?> retrieveFtFactClaimList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 보험금팩트 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 보험금팩트 총 갯수
	 * @exception
	 */
	int retrieveFtFactClaimListCnt(CmmDefaultVO searchVO);

}
