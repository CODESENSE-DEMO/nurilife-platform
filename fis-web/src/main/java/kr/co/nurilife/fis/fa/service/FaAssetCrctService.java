package kr.co.nurilife.fis.fa.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : FaAssetCrctService.java
 * @Description : 고정자산 정정 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.15     장혜린         최초생성
 * @ 2016.04.03     서준호         CSR-2016-0809 불필요 로그 정리
 * @ 2016.10.20     이정민         CSR-2016-0791 정렬순서 변경
 * @ 2018.05.16     윤태식         CSR-2018-0813 개인정보 마스킹 적용
 *
 * @author 누리생명 회계·결산시스템 개발팀 (장혜린)
 * @since 2012.04.15
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface FaAssetCrctService {

	/**
	 * 고정자산 정정을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 FaAssetCrctVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertFaAssetCrct(FaAssetCrctVO vo) throws Exception;

	/**
	 * 고정자산 정정을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 FaAssetCrctVO
	 * @return void형
	 * @exception Exception
	 */
	void updateFaAssetCrct(FaAssetCrctVO vo) throws Exception;

	/**
	 * 고정자산 정정을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 FaAssetCrctVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteFaAssetCrct(FaAssetCrctVO vo) throws Exception;

	/**
	 * 고정자산 정정을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 FaAssetCrctVO
	 * @return 조회한 고정자산 정정
	 * @exception Exception
	 */
	FaAssetCrctVO selectFaAssetCrct(FaAssetCrctVO vo) throws Exception;

	/**
	 * 고정자산 정정 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 고정자산 정정 목록
	 * @exception Exception
	 */
	List<?> selectFaAssetCrctList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 고정자산 정정 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 고정자산 정정 총 갯수
	 * @exception
	 */
	int selectFaAssetCrctListTotCnt(CmmDefaultVO searchVO);

}
