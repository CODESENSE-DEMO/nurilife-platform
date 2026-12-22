package kr.co.nurilife.sfa.cm.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : CmCampaignService.java
 * @Description : 캠페인 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.02     조은비         최초생성
 * @ 2016.06.19     임재현         CSR-2016-0192 개인정보 마스킹 적용
 * @ 2018.08.22     박지영         CSR-2018-0574 신규 상품 대응
 * @ 2019.12.05     서준호         CSR-2019-0856 개인정보 마스킹 적용
 * @ 2021.12.27     박지영         CSR-2021-0533 개인정보 마스킹 적용
 *
 * @author 누리생명 영업지원시스템 개발팀 (조은비)
 * @since 2015.07.02
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface CmCampaignService {

	/**
	 * 캠페인을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CmCampaignVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registCmCampaign(CmCampaignVO vo) throws Exception;

	/**
	 * 캠페인을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CmCampaignVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyCmCampaign(CmCampaignVO vo) throws Exception;

	/**
	 * 캠페인을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CmCampaignVO
	 * @return void형
	 * @exception Exception
	 */
	void removeCmCampaign(CmCampaignVO vo) throws Exception;

	/**
	 * 캠페인을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CmCampaignVO
	 * @return 조회한 캠페인
	 * @exception Exception
	 */
	CmCampaignVO retrieveCmCampaign(CmCampaignVO vo) throws Exception;

	/**
	 * 캠페인 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 캠페인 목록
	 * @exception Exception
	 */
	List<?> retrieveCmCampaignList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 캠페인 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 캠페인 총 갯수
	 * @exception
	 */
	int retrieveCmCampaignListCnt(CmmDefaultVO searchVO);

}
