package kr.co.nurilife.fis.fa.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : FaAssetMonClsService.java
 * @Description : 고정자산 월마감 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.08     조은비         최초생성
 * @ 2018.10.15     윤태식         CSR-2018-0373 금감원 지적사항 반영
 * @ 2020.09.11     한승우         CSR-2020-0856 화면 항목 변경
 *
 * @author 누리생명 회계·결산시스템 개발팀 (조은비)
 * @since 2012.04.08
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface FaAssetMonClsService {

	/**
	 * 고정자산 월마감을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 FaAssetMonClsVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertFaAssetMonCls(FaAssetMonClsVO vo) throws Exception;

	/**
	 * 고정자산 월마감을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 FaAssetMonClsVO
	 * @return void형
	 * @exception Exception
	 */
	void updateFaAssetMonCls(FaAssetMonClsVO vo) throws Exception;

	/**
	 * 고정자산 월마감을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 FaAssetMonClsVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteFaAssetMonCls(FaAssetMonClsVO vo) throws Exception;

	/**
	 * 고정자산 월마감을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 FaAssetMonClsVO
	 * @return 조회한 고정자산 월마감
	 * @exception Exception
	 */
	FaAssetMonClsVO selectFaAssetMonCls(FaAssetMonClsVO vo) throws Exception;

	/**
	 * 고정자산 월마감 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 고정자산 월마감 목록
	 * @exception Exception
	 */
	List<?> selectFaAssetMonClsList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 고정자산 월마감 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 고정자산 월마감 총 갯수
	 * @exception
	 */
	int selectFaAssetMonClsListTotCnt(CmmDefaultVO searchVO);

}
