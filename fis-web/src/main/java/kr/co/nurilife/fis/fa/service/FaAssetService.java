package kr.co.nurilife.fis.fa.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : FaAssetService.java
 * @Description : 고정자산 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.24     이정민         최초생성
 * @ 2017.03.18     강민호         CSR-2017-0646 화면 항목 변경
 * @ 2017.06.05     조은비         CSR-2017-0895 컬럼 추가에 따른 수정
 * @ 2018.07.15     이정민         CSR-2018-0481 신규 상품 대응
 * @ 2022.12.26     정수진         CSR-2022-0262 화면 항목 변경
 *
 * @author 누리생명 회계·결산시스템 개발팀 (이정민)
 * @since 2012.04.24
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface FaAssetService {

	/**
	 * 고정자산을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 FaAssetVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertFaAsset(FaAssetVO vo) throws Exception;

	/**
	 * 고정자산을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 FaAssetVO
	 * @return void형
	 * @exception Exception
	 */
	void updateFaAsset(FaAssetVO vo) throws Exception;

	/**
	 * 고정자산을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 FaAssetVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteFaAsset(FaAssetVO vo) throws Exception;

	/**
	 * 고정자산을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 FaAssetVO
	 * @return 조회한 고정자산
	 * @exception Exception
	 */
	FaAssetVO selectFaAsset(FaAssetVO vo) throws Exception;

	/**
	 * 고정자산 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 고정자산 목록
	 * @exception Exception
	 */
	List<?> selectFaAssetList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 고정자산 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 고정자산 총 갯수
	 * @exception
	 */
	int selectFaAssetListTotCnt(CmmDefaultVO searchVO);

}
