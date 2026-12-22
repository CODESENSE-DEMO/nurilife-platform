package kr.co.nurilife.sfa.pf.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : PfClawbackCrctService.java
 * @Description : 환수 정정 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.14     윤태식         최초생성
 * @ 2018.08.04     김성훈         CSR-2018-0651 운영 오류 수정
 *
 * @author 누리생명 영업지원시스템 개발팀 (윤태식)
 * @since 2015.07.14
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface PfClawbackCrctService {

	/**
	 * 환수 정정을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 PfClawbackCrctVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registPfClawbackCrct(PfClawbackCrctVO vo) throws Exception;

	/**
	 * 환수 정정을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 PfClawbackCrctVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyPfClawbackCrct(PfClawbackCrctVO vo) throws Exception;

	/**
	 * 환수 정정을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 PfClawbackCrctVO
	 * @return void형
	 * @exception Exception
	 */
	void removePfClawbackCrct(PfClawbackCrctVO vo) throws Exception;

	/**
	 * 환수 정정을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PfClawbackCrctVO
	 * @return 조회한 환수 정정
	 * @exception Exception
	 */
	PfClawbackCrctVO retrievePfClawbackCrct(PfClawbackCrctVO vo) throws Exception;

	/**
	 * 환수 정정 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 환수 정정 목록
	 * @exception Exception
	 */
	List<?> retrievePfClawbackCrctList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 환수 정정 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 환수 정정 총 갯수
	 * @exception
	 */
	int retrievePfClawbackCrctListCnt(CmmDefaultVO searchVO);

}
