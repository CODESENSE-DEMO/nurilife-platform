package kr.co.nurilife.sfa.cm.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : CmCampaignTrgtService.java
 * @Description : 캠페인 처리대상 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.17     최동욱         최초생성
 * @ 2016.01.21     윤태식         CSR-2016-0353 성능 개선(인덱스 힌트 추가)
 * @ 2019.02.10     임재현         CSR-2019-0217 페이징 오류 수정
 * @ 2021.01.04     오지은         CSR-2021-0339 불필요 로그 정리
 *
 * @author 누리생명 영업지원시스템 개발팀 (최동욱)
 * @since 2015.07.17
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface CmCampaignTrgtService {

	/**
	 * 캠페인 처리대상을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CmCampaignTrgtVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registCmCampaignTrgt(CmCampaignTrgtVO vo) throws Exception;

	/**
	 * 캠페인 처리대상을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CmCampaignTrgtVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyCmCampaignTrgt(CmCampaignTrgtVO vo) throws Exception;

	/**
	 * 캠페인 처리대상을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CmCampaignTrgtVO
	 * @return void형
	 * @exception Exception
	 */
	void removeCmCampaignTrgt(CmCampaignTrgtVO vo) throws Exception;

	/**
	 * 캠페인 처리대상을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CmCampaignTrgtVO
	 * @return 조회한 캠페인 처리대상
	 * @exception Exception
	 */
	CmCampaignTrgtVO retrieveCmCampaignTrgt(CmCampaignTrgtVO vo) throws Exception;

	/**
	 * 캠페인 처리대상 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 캠페인 처리대상 목록
	 * @exception Exception
	 */
	List<?> retrieveCmCampaignTrgtList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 캠페인 처리대상 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 캠페인 처리대상 총 갯수
	 * @exception
	 */
	int retrieveCmCampaignTrgtListCnt(CmmDefaultVO searchVO);

}
