package kr.co.nurilife.sfa.cm.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : CmCampaignAprvService.java
 * @Description : 캠페인 결재 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.07     오지은         최초생성
 * @ 2018.01.17     권혁진         CSR-2018-0168 신규 상품 대응
 * @ 2019.04.27     황보람         CSR-2019-0045 신규 상품 대응
 *
 * @author 누리생명 영업지원시스템 개발팀 (오지은)
 * @since 2015.07.07
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface CmCampaignAprvService {

	/**
	 * 캠페인 결재을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CmCampaignAprvVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registCmCampaignAprv(CmCampaignAprvVO vo) throws Exception;

	/**
	 * 캠페인 결재을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CmCampaignAprvVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyCmCampaignAprv(CmCampaignAprvVO vo) throws Exception;

	/**
	 * 캠페인 결재을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CmCampaignAprvVO
	 * @return void형
	 * @exception Exception
	 */
	void removeCmCampaignAprv(CmCampaignAprvVO vo) throws Exception;

	/**
	 * 캠페인 결재을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CmCampaignAprvVO
	 * @return 조회한 캠페인 결재
	 * @exception Exception
	 */
	CmCampaignAprvVO retrieveCmCampaignAprv(CmCampaignAprvVO vo) throws Exception;

	/**
	 * 캠페인 결재 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 캠페인 결재 목록
	 * @exception Exception
	 */
	List<?> retrieveCmCampaignAprvList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 캠페인 결재 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 캠페인 결재 총 갯수
	 * @exception
	 */
	int retrieveCmCampaignAprvListCnt(CmmDefaultVO searchVO);

}
