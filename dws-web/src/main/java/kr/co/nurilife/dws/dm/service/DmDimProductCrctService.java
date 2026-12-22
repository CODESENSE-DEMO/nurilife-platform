package kr.co.nurilife.dws.dm.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : DmDimProductCrctService.java
 * @Description : 상품차원 정정 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.01     신미경         최초생성
 * @ 2020.03.20     서준호         CSR-2020-0184 상품 개정 반영
 * @ 2023.06.21     이정민         CSR-2023-0488 권한 체크 추가
 * @ 2024.09.16     정수진         CSR-2024-0431 컬럼 추가에 따른 수정
 * @ 2024.12.18     윤태식         CSR-2024-0622 화면 항목 변경
 *
 * @author 누리생명 정보계시스템 개발팀 (신미경)
 * @since 2017.01.01
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface DmDimProductCrctService {

	/**
	 * 상품차원 정정을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 DmDimProductCrctVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registDmDimProductCrct(DmDimProductCrctVO vo) throws Exception;

	/**
	 * 상품차원 정정을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 DmDimProductCrctVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyDmDimProductCrct(DmDimProductCrctVO vo) throws Exception;

	/**
	 * 상품차원 정정을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 DmDimProductCrctVO
	 * @return void형
	 * @exception Exception
	 */
	void removeDmDimProductCrct(DmDimProductCrctVO vo) throws Exception;

	/**
	 * 상품차원 정정을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 DmDimProductCrctVO
	 * @return 조회한 상품차원 정정
	 * @exception Exception
	 */
	DmDimProductCrctVO retrieveDmDimProductCrct(DmDimProductCrctVO vo) throws Exception;

	/**
	 * 상품차원 정정 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 상품차원 정정 목록
	 * @exception Exception
	 */
	List<?> retrieveDmDimProductCrctList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 상품차원 정정 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 상품차원 정정 총 갯수
	 * @exception
	 */
	int retrieveDmDimProductCrctListCnt(CmmDefaultVO searchVO);

}
