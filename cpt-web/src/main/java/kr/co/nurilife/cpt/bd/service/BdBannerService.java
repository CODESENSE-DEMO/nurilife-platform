package kr.co.nurilife.cpt.bd.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : BdBannerService.java
 * @Description : 배너 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.14     조은비         최초생성
 * @ 2022.11.24     김성훈         CSR-2022-0233 금감원 지적사항 반영
 *
 * @author 누리생명 고객포털 개발팀 (조은비)
 * @since 2018.03.14
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface BdBannerService {

	/**
	 * 배너을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 BdBannerVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registBdBanner(BdBannerVO vo) throws Exception;

	/**
	 * 배너을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 BdBannerVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyBdBanner(BdBannerVO vo) throws Exception;

	/**
	 * 배너을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 BdBannerVO
	 * @return void형
	 * @exception Exception
	 */
	void removeBdBanner(BdBannerVO vo) throws Exception;

	/**
	 * 배너을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 BdBannerVO
	 * @return 조회한 배너
	 * @exception Exception
	 */
	BdBannerVO retrieveBdBanner(BdBannerVO vo) throws Exception;

	/**
	 * 배너 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 배너 목록
	 * @exception Exception
	 */
	List<?> retrieveBdBannerList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 배너 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 배너 총 갯수
	 * @exception
	 */
	int retrieveBdBannerListCnt(CmmDefaultVO searchVO);

}
