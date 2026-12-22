package kr.co.nurilife.dws.dq.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : DqQualityRuleCrctService.java
 * @Description : 품질규칙 정정 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.01     윤태식         최초생성
 * @ 2018.03.27     이정민         CSR-2018-0276 불필요 로그 정리
 * @ 2021.09.04     강민호         CSR-2021-0492 정렬순서 변경
 * @ 2022.02.28     장혜린         CSR-2022-0855 성능 개선(인덱스 힌트 추가)
 * @ 2024.10.05     황보람         CSR-2024-0243 권한 체크 추가
 *
 * @author 누리생명 정보계시스템 개발팀 (윤태식)
 * @since 2017.01.01
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface DqQualityRuleCrctService {

	/**
	 * 품질규칙 정정을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 DqQualityRuleCrctVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registDqQualityRuleCrct(DqQualityRuleCrctVO vo) throws Exception;

	/**
	 * 품질규칙 정정을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 DqQualityRuleCrctVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyDqQualityRuleCrct(DqQualityRuleCrctVO vo) throws Exception;

	/**
	 * 품질규칙 정정을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 DqQualityRuleCrctVO
	 * @return void형
	 * @exception Exception
	 */
	void removeDqQualityRuleCrct(DqQualityRuleCrctVO vo) throws Exception;

	/**
	 * 품질규칙 정정을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 DqQualityRuleCrctVO
	 * @return 조회한 품질규칙 정정
	 * @exception Exception
	 */
	DqQualityRuleCrctVO retrieveDqQualityRuleCrct(DqQualityRuleCrctVO vo) throws Exception;

	/**
	 * 품질규칙 정정 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 품질규칙 정정 목록
	 * @exception Exception
	 */
	List<?> retrieveDqQualityRuleCrctList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 품질규칙 정정 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 품질규칙 정정 총 갯수
	 * @exception
	 */
	int retrieveDqQualityRuleCrctListCnt(CmmDefaultVO searchVO);

}
