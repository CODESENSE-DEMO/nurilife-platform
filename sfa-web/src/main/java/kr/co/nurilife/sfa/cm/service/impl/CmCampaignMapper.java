package kr.co.nurilife.sfa.cm.service.impl;

import java.util.List;

import kr.co.nurilife.sfa.cm.service.CmCampaignVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : CmCampaignMapper.java
 * @Description : 캠페인 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.14     장혜린         최초생성
 * @ 2019.03.04     조은비         CSR-2019-0232 화면 항목 변경
 * @ 2020.02.19     박지영         CSR-2020-0359 상품 개정 반영
 *
 * @author 누리생명 영업지원시스템 개발팀 (장혜린)
 * @since 2015.07.14
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("cmCampaignMapper")
public interface CmCampaignMapper {

	/** 캠페인 등록 */
	void registCmCampaign(CmCampaignVO vo) throws Exception;

	/** 캠페인 수정 */
	void modifyCmCampaign(CmCampaignVO vo) throws Exception;

	/** 캠페인 삭제 */
	void removeCmCampaign(CmCampaignVO vo) throws Exception;

	/** 캠페인 상세조회 */
	CmCampaignVO retrieveCmCampaign(CmCampaignVO vo) throws Exception;

	/** 캠페인 목록조회 */
	List<?> retrieveCmCampaignList(CmmDefaultVO searchVO) throws Exception;

	/** 캠페인 목록 건수 */
	int retrieveCmCampaignListCnt(CmmDefaultVO searchVO);

}
