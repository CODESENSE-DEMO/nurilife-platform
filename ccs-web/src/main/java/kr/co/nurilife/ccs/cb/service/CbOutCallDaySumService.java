package kr.co.nurilife.ccs.cb.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : CbOutCallDaySumService.java
 * @Description : 아웃바운드콜 일집계 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.12     윤태식         최초생성
 * @ 2021.01.02     강민호         CSR-2021-0510 권한 체크 추가
 * @ 2022.03.26     이정민         CSR-2022-0878 상품 개정 반영
 *
 * @author 누리생명 콜센터시스템 개발팀 (윤태식)
 * @since 2013.09.12
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface CbOutCallDaySumService {

	/**
	 * 아웃바운드콜 일집계을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CbOutCallDaySumVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertCbOutCallDaySum(CbOutCallDaySumVO vo) throws Exception;

	/**
	 * 아웃바운드콜 일집계을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CbOutCallDaySumVO
	 * @return void형
	 * @exception Exception
	 */
	void updateCbOutCallDaySum(CbOutCallDaySumVO vo) throws Exception;

	/**
	 * 아웃바운드콜 일집계을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CbOutCallDaySumVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteCbOutCallDaySum(CbOutCallDaySumVO vo) throws Exception;

	/**
	 * 아웃바운드콜 일집계을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CbOutCallDaySumVO
	 * @return 조회한 아웃바운드콜 일집계
	 * @exception Exception
	 */
	CbOutCallDaySumVO selectCbOutCallDaySum(CbOutCallDaySumVO vo) throws Exception;

	/**
	 * 아웃바운드콜 일집계 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 아웃바운드콜 일집계 목록
	 * @exception Exception
	 */
	List<?> selectCbOutCallDaySumList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 아웃바운드콜 일집계 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 아웃바운드콜 일집계 총 갯수
	 * @exception
	 */
	int selectCbOutCallDaySumListTotCnt(CmmDefaultVO searchVO);

}
