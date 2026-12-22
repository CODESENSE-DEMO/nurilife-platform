package kr.co.nurilife.sfa.cm.service.impl;

import java.util.List;

import kr.co.nurilife.sfa.cm.service.CmCampaignAprvVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : CmCampaignAprvMapper.java
 * @Description : 캠페인 결재 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.15     윤태식         최초생성
 * @ 2017.02.05     서준호         CSR-2017-0628 정렬순서 변경
 * @ 2020.08.24     임재현         CSR-2020-0194 개인정보 마스킹 적용
 * @ 2023.12.07     권혁진         CSR-2023-0404 컬럼 추가에 따른 수정
 *
 * @author 누리생명 영업지원시스템 개발팀 (윤태식)
 * @since 2015.07.15
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("cmCampaignAprvMapper")
public interface CmCampaignAprvMapper {

	/** 캠페인 결재 등록 */
	void registCmCampaignAprv(CmCampaignAprvVO vo) throws Exception;

	/** 캠페인 결재 수정 */
	void modifyCmCampaignAprv(CmCampaignAprvVO vo) throws Exception;

	/** 캠페인 결재 삭제 */
	void removeCmCampaignAprv(CmCampaignAprvVO vo) throws Exception;

	/** 캠페인 결재 상세조회 */
	CmCampaignAprvVO retrieveCmCampaignAprv(CmCampaignAprvVO vo) throws Exception;

	/** 캠페인 결재 목록조회 */
	List<?> retrieveCmCampaignAprvList(CmmDefaultVO searchVO) throws Exception;

	/** 캠페인 결재 목록 건수 */
	int retrieveCmCampaignAprvListCnt(CmmDefaultVO searchVO);

}
