package kr.co.nurilife.sfa.cm.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : CmCampaignHistService.java
 * @Description : 캠페인 변경이력 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.22     윤태식         최초생성
 * @ 2017.06.24     장혜린         CSR-2017-0232 운영 오류 수정
 * @ 2022.06.27     강민호         CSR-2022-0386 권한 체크 추가
 *
 * @author 누리생명 영업지원시스템 개발팀 (윤태식)
 * @since 2015.07.22
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface CmCampaignHistService {

	/**
	 * 캠페인 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CmCampaignHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registCmCampaignHist(CmCampaignHistVO vo) throws Exception;

	/**
	 * 캠페인 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CmCampaignHistVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyCmCampaignHist(CmCampaignHistVO vo) throws Exception;

	/**
	 * 캠페인 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CmCampaignHistVO
	 * @return void형
	 * @exception Exception
	 */
	void removeCmCampaignHist(CmCampaignHistVO vo) throws Exception;

	/**
	 * 캠페인 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CmCampaignHistVO
	 * @return 조회한 캠페인 변경이력
	 * @exception Exception
	 */
	CmCampaignHistVO retrieveCmCampaignHist(CmCampaignHistVO vo) throws Exception;

	/**
	 * 캠페인 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 캠페인 변경이력 목록
	 * @exception Exception
	 */
	List<?> retrieveCmCampaignHistList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 캠페인 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 캠페인 변경이력 총 갯수
	 * @exception
	 */
	int retrieveCmCampaignHistListCnt(CmmDefaultVO searchVO);

}
