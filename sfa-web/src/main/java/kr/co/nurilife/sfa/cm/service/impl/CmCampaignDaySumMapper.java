package kr.co.nurilife.sfa.cm.service.impl;

import java.util.List;

import kr.co.nurilife.sfa.cm.service.CmCampaignDaySumVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : CmCampaignDaySumMapper.java
 * @Description : 캠페인 일집계 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.21     최동욱         최초생성
 * @ 2017.10.01     조은비         CSR-2017-0197 금감원 지적사항 반영
 * @ 2019.08.14     오지은         CSR-2019-0833 상품 개정 반영
 * @ 2022.06.17     정수진         CSR-2022-0762 권한 체크 추가
 * @ 2023.09.23     강민호         CSR-2023-0717 운영 오류 수정
 *
 * @author 누리생명 영업지원시스템 개발팀 (최동욱)
 * @since 2015.07.21
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("cmCampaignDaySumMapper")
public interface CmCampaignDaySumMapper {

	/** 캠페인 일집계 등록 */
	void registCmCampaignDaySum(CmCampaignDaySumVO vo) throws Exception;

	/** 캠페인 일집계 수정 */
	void modifyCmCampaignDaySum(CmCampaignDaySumVO vo) throws Exception;

	/** 캠페인 일집계 삭제 */
	void removeCmCampaignDaySum(CmCampaignDaySumVO vo) throws Exception;

	/** 캠페인 일집계 상세조회 */
	CmCampaignDaySumVO retrieveCmCampaignDaySum(CmCampaignDaySumVO vo) throws Exception;

	/** 캠페인 일집계 목록조회 */
	List<?> retrieveCmCampaignDaySumList(CmmDefaultVO searchVO) throws Exception;

	/** 캠페인 일집계 목록 건수 */
	int retrieveCmCampaignDaySumListCnt(CmmDefaultVO searchVO);

}
