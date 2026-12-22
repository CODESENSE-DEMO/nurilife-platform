package kr.co.nurilife.sfa.rm.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : RmRecruitAprvService.java
 * @Description : 위촉 결재 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.28     오지은         최초생성
 *
 * @author 누리생명 영업지원시스템 개발팀 (오지은)
 * @since 2015.07.28
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface RmRecruitAprvService {

	/**
	 * 위촉 결재을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 RmRecruitAprvVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registRmRecruitAprv(RmRecruitAprvVO vo) throws Exception;

	/**
	 * 위촉 결재을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 RmRecruitAprvVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyRmRecruitAprv(RmRecruitAprvVO vo) throws Exception;

	/**
	 * 위촉 결재을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 RmRecruitAprvVO
	 * @return void형
	 * @exception Exception
	 */
	void removeRmRecruitAprv(RmRecruitAprvVO vo) throws Exception;

	/**
	 * 위촉 결재을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RmRecruitAprvVO
	 * @return 조회한 위촉 결재
	 * @exception Exception
	 */
	RmRecruitAprvVO retrieveRmRecruitAprv(RmRecruitAprvVO vo) throws Exception;

	/**
	 * 위촉 결재 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 위촉 결재 목록
	 * @exception Exception
	 */
	List<?> retrieveRmRecruitAprvList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 위촉 결재 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 위촉 결재 총 갯수
	 * @exception
	 */
	int retrieveRmRecruitAprvListCnt(CmmDefaultVO searchVO);

}
