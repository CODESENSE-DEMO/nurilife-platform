package kr.co.nurilife.sfa.cm.service.impl;

import java.util.List;

import kr.co.nurilife.sfa.cm.service.CmCampaignHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : CmCampaignHistMapper.java
 * @Description : 캠페인 변경이력 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.21     신미경         최초생성
 * @ 2018.09.07     조은비         CSR-2018-0101 예외처리 보완
 * @ 2020.01.21     정수진         CSR-2020-0191 신규 상품 대응
 *
 * @author 누리생명 영업지원시스템 개발팀 (신미경)
 * @since 2015.07.21
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("cmCampaignHistMapper")
public interface CmCampaignHistMapper {

	/** 캠페인 변경이력 등록 */
	void registCmCampaignHist(CmCampaignHistVO vo) throws Exception;

	/** 캠페인 변경이력 수정 */
	void modifyCmCampaignHist(CmCampaignHistVO vo) throws Exception;

	/** 캠페인 변경이력 삭제 */
	void removeCmCampaignHist(CmCampaignHistVO vo) throws Exception;

	/** 캠페인 변경이력 상세조회 */
	CmCampaignHistVO retrieveCmCampaignHist(CmCampaignHistVO vo) throws Exception;

	/** 캠페인 변경이력 목록조회 */
	List<?> retrieveCmCampaignHistList(CmmDefaultVO searchVO) throws Exception;

	/** 캠페인 변경이력 목록 건수 */
	int retrieveCmCampaignHistListCnt(CmmDefaultVO searchVO);

}
