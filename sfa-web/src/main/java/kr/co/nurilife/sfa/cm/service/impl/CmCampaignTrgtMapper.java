package kr.co.nurilife.sfa.cm.service.impl;

import java.util.List;

import kr.co.nurilife.sfa.cm.service.CmCampaignTrgtVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : CmCampaignTrgtMapper.java
 * @Description : 캠페인 처리대상 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.25     조은비         최초생성
 *
 * @author 누리생명 영업지원시스템 개발팀 (조은비)
 * @since 2015.07.25
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("cmCampaignTrgtMapper")
public interface CmCampaignTrgtMapper {

	/** 캠페인 처리대상 등록 */
	void registCmCampaignTrgt(CmCampaignTrgtVO vo) throws Exception;

	/** 캠페인 처리대상 수정 */
	void modifyCmCampaignTrgt(CmCampaignTrgtVO vo) throws Exception;

	/** 캠페인 처리대상 삭제 */
	void removeCmCampaignTrgt(CmCampaignTrgtVO vo) throws Exception;

	/** 캠페인 처리대상 상세조회 */
	CmCampaignTrgtVO retrieveCmCampaignTrgt(CmCampaignTrgtVO vo) throws Exception;

	/** 캠페인 처리대상 목록조회 */
	List<?> retrieveCmCampaignTrgtList(CmmDefaultVO searchVO) throws Exception;

	/** 캠페인 처리대상 목록 건수 */
	int retrieveCmCampaignTrgtListCnt(CmmDefaultVO searchVO);

}
