package kr.co.nurilife.cpt.bd.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : BdBannerDaySumService.java
 * @Description : 배너 일집계 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.13     최동욱         최초생성
 * @ 2019.11.12     이정민         CSR-2019-0748 상품 개정 반영
 *
 * @author 누리생명 고객포털 개발팀 (최동욱)
 * @since 2018.03.13
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface BdBannerDaySumService {

	/**
	 * 배너 일집계을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 BdBannerDaySumVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registBdBannerDaySum(BdBannerDaySumVO vo) throws Exception;

	/**
	 * 배너 일집계을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 BdBannerDaySumVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyBdBannerDaySum(BdBannerDaySumVO vo) throws Exception;

	/**
	 * 배너 일집계을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 BdBannerDaySumVO
	 * @return void형
	 * @exception Exception
	 */
	void removeBdBannerDaySum(BdBannerDaySumVO vo) throws Exception;

	/**
	 * 배너 일집계을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 BdBannerDaySumVO
	 * @return 조회한 배너 일집계
	 * @exception Exception
	 */
	BdBannerDaySumVO retrieveBdBannerDaySum(BdBannerDaySumVO vo) throws Exception;

	/**
	 * 배너 일집계 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 배너 일집계 목록
	 * @exception Exception
	 */
	List<?> retrieveBdBannerDaySumList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 배너 일집계 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 배너 일집계 총 갯수
	 * @exception
	 */
	int retrieveBdBannerDaySumListCnt(CmmDefaultVO searchVO);

}
