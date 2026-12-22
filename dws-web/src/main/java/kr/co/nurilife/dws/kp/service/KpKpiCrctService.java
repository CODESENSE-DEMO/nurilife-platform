package kr.co.nurilife.dws.kp.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : KpKpiCrctService.java
 * @Description : 핵심지표 정정 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.15     한승우         최초생성
 * @ 2018.11.02     황보람         CSR-2018-0094 상품 개정 반영
 * @ 2020.03.23     정수진         CSR-2020-0660 성능 개선(인덱스 힌트 추가)
 * @ 2023.08.24     오지은         CSR-2023-0461 조회조건 추가
 * @ 2024.04.07     오지은         CSR-2024-0055 검색조건 기본값 변경
 *
 * @author 누리생명 정보계시스템 개발팀 (한승우)
 * @since 2017.01.15
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface KpKpiCrctService {

	/**
	 * 핵심지표 정정을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 KpKpiCrctVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registKpKpiCrct(KpKpiCrctVO vo) throws Exception;

	/**
	 * 핵심지표 정정을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 KpKpiCrctVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyKpKpiCrct(KpKpiCrctVO vo) throws Exception;

	/**
	 * 핵심지표 정정을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 KpKpiCrctVO
	 * @return void형
	 * @exception Exception
	 */
	void removeKpKpiCrct(KpKpiCrctVO vo) throws Exception;

	/**
	 * 핵심지표 정정을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 KpKpiCrctVO
	 * @return 조회한 핵심지표 정정
	 * @exception Exception
	 */
	KpKpiCrctVO retrieveKpKpiCrct(KpKpiCrctVO vo) throws Exception;

	/**
	 * 핵심지표 정정 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 핵심지표 정정 목록
	 * @exception Exception
	 */
	List<?> retrieveKpKpiCrctList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 핵심지표 정정 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 핵심지표 정정 총 갯수
	 * @exception
	 */
	int retrieveKpKpiCrctListCnt(CmmDefaultVO searchVO);

}
