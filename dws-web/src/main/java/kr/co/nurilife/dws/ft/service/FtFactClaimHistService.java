package kr.co.nurilife.dws.ft.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : FtFactClaimHistService.java
 * @Description : 보험금팩트 변경이력 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.16     박지영         최초생성
 * @ 2021.08.09     최동욱         CSR-2021-0085 금감원 지적사항 반영
 * @ 2022.11.16     임재현         CSR-2022-0086 정렬순서 변경
 * @ 2023.12.06     최동욱         CSR-2023-0591 컬럼 추가에 따른 수정
 *
 * @author 누리생명 정보계시스템 개발팀 (박지영)
 * @since 2017.01.16
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface FtFactClaimHistService {

	/**
	 * 보험금팩트 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 FtFactClaimHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registFtFactClaimHist(FtFactClaimHistVO vo) throws Exception;

	/**
	 * 보험금팩트 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 FtFactClaimHistVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyFtFactClaimHist(FtFactClaimHistVO vo) throws Exception;

	/**
	 * 보험금팩트 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 FtFactClaimHistVO
	 * @return void형
	 * @exception Exception
	 */
	void removeFtFactClaimHist(FtFactClaimHistVO vo) throws Exception;

	/**
	 * 보험금팩트 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 FtFactClaimHistVO
	 * @return 조회한 보험금팩트 변경이력
	 * @exception Exception
	 */
	FtFactClaimHistVO retrieveFtFactClaimHist(FtFactClaimHistVO vo) throws Exception;

	/**
	 * 보험금팩트 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 보험금팩트 변경이력 목록
	 * @exception Exception
	 */
	List<?> retrieveFtFactClaimHistList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 보험금팩트 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 보험금팩트 변경이력 총 갯수
	 * @exception
	 */
	int retrieveFtFactClaimHistListCnt(CmmDefaultVO searchVO);

}
