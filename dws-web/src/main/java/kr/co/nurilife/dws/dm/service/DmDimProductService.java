package kr.co.nurilife.dws.dm.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : DmDimProductService.java
 * @Description : 상품차원 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.24     정수진         최초생성
 * @ 2019.10.25     장혜린         CSR-2019-0539 차세대 전환 대응
 * @ 2020.08.12     정수진         CSR-2020-0656 검색조건 기본값 변경
 * @ 2021.04.08     이정민         CSR-2021-0069 정렬순서 변경
 * @ 2021.09.07     권혁진         CSR-2021-0596 조회조건 추가
 *
 * @author 누리생명 정보계시스템 개발팀 (정수진)
 * @since 2017.01.24
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface DmDimProductService {

	/**
	 * 상품차원을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 DmDimProductVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registDmDimProduct(DmDimProductVO vo) throws Exception;

	/**
	 * 상품차원을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 DmDimProductVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyDmDimProduct(DmDimProductVO vo) throws Exception;

	/**
	 * 상품차원을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 DmDimProductVO
	 * @return void형
	 * @exception Exception
	 */
	void removeDmDimProduct(DmDimProductVO vo) throws Exception;

	/**
	 * 상품차원을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 DmDimProductVO
	 * @return 조회한 상품차원
	 * @exception Exception
	 */
	DmDimProductVO retrieveDmDimProduct(DmDimProductVO vo) throws Exception;

	/**
	 * 상품차원 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 상품차원 목록
	 * @exception Exception
	 */
	List<?> retrieveDmDimProductList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 상품차원 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 상품차원 총 갯수
	 * @exception
	 */
	int retrieveDmDimProductListCnt(CmmDefaultVO searchVO);

}
