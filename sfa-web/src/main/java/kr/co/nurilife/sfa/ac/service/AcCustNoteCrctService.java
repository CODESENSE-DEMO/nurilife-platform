package kr.co.nurilife.sfa.ac.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : AcCustNoteCrctService.java
 * @Description : 고객메모 정정 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.09     오지은         최초생성
 * @ 2020.08.03     박지영         CSR-2020-0692 조회조건 추가
 * @ 2022.09.05     정수진         CSR-2022-0264 화면 항목 변경
 * @ 2023.09.19     박지영         CSR-2023-0715 불필요 로그 정리
 *
 * @author 누리생명 영업지원시스템 개발팀 (오지은)
 * @since 2015.07.09
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface AcCustNoteCrctService {

	/**
	 * 고객메모 정정을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 AcCustNoteCrctVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registAcCustNoteCrct(AcCustNoteCrctVO vo) throws Exception;

	/**
	 * 고객메모 정정을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 AcCustNoteCrctVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyAcCustNoteCrct(AcCustNoteCrctVO vo) throws Exception;

	/**
	 * 고객메모 정정을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 AcCustNoteCrctVO
	 * @return void형
	 * @exception Exception
	 */
	void removeAcCustNoteCrct(AcCustNoteCrctVO vo) throws Exception;

	/**
	 * 고객메모 정정을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 AcCustNoteCrctVO
	 * @return 조회한 고객메모 정정
	 * @exception Exception
	 */
	AcCustNoteCrctVO retrieveAcCustNoteCrct(AcCustNoteCrctVO vo) throws Exception;

	/**
	 * 고객메모 정정 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 고객메모 정정 목록
	 * @exception Exception
	 */
	List<?> retrieveAcCustNoteCrctList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 고객메모 정정 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 고객메모 정정 총 갯수
	 * @exception
	 */
	int retrieveAcCustNoteCrctListCnt(CmmDefaultVO searchVO);

}
