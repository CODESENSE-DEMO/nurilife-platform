package kr.co.nurilife.sfa.cm.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : CmCampaignDaySumService.java
 * @Description : 캠페인 일집계 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.17     임재현         최초생성
 * @ 2017.03.22     강민호         CSR-2017-0427 신규 상품 대응
 *
 * @author 누리생명 영업지원시스템 개발팀 (임재현)
 * @since 2015.07.17
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface CmCampaignDaySumService {

	/**
	 * 캠페인 일집계을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CmCampaignDaySumVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registCmCampaignDaySum(CmCampaignDaySumVO vo) throws Exception;

	/**
	 * 캠페인 일집계을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CmCampaignDaySumVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyCmCampaignDaySum(CmCampaignDaySumVO vo) throws Exception;

	/**
	 * 캠페인 일집계을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CmCampaignDaySumVO
	 * @return void형
	 * @exception Exception
	 */
	void removeCmCampaignDaySum(CmCampaignDaySumVO vo) throws Exception;

	/**
	 * 캠페인 일집계을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CmCampaignDaySumVO
	 * @return 조회한 캠페인 일집계
	 * @exception Exception
	 */
	CmCampaignDaySumVO retrieveCmCampaignDaySum(CmCampaignDaySumVO vo) throws Exception;

	/**
	 * 캠페인 일집계 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 캠페인 일집계 목록
	 * @exception Exception
	 */
	List<?> retrieveCmCampaignDaySumList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 캠페인 일집계 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 캠페인 일집계 총 갯수
	 * @exception
	 */
	int retrieveCmCampaignDaySumListCnt(CmmDefaultVO searchVO);

}
