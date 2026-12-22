package kr.co.nurilife.sfa.ac.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : AcVisitService.java
 * @Description : 방문활동 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.26     조은비         최초생성
 *
 * @author 누리생명 영업지원시스템 개발팀 (조은비)
 * @since 2015.07.26
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface AcVisitService {

	/**
	 * 방문활동을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 AcVisitVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registAcVisit(AcVisitVO vo) throws Exception;

	/**
	 * 방문활동을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 AcVisitVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyAcVisit(AcVisitVO vo) throws Exception;

	/**
	 * 방문활동을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 AcVisitVO
	 * @return void형
	 * @exception Exception
	 */
	void removeAcVisit(AcVisitVO vo) throws Exception;

	/**
	 * 방문활동을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 AcVisitVO
	 * @return 조회한 방문활동
	 * @exception Exception
	 */
	AcVisitVO retrieveAcVisit(AcVisitVO vo) throws Exception;

	/**
	 * 방문활동 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 방문활동 목록
	 * @exception Exception
	 */
	List<?> retrieveAcVisitList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 방문활동 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 방문활동 총 갯수
	 * @exception
	 */
	int retrieveAcVisitListCnt(CmmDefaultVO searchVO);

}
