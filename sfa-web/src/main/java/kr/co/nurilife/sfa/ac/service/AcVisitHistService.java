package kr.co.nurilife.sfa.ac.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : AcVisitHistService.java
 * @Description : 방문활동 변경이력 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.21     서준호         최초생성
 * @ 2016.02.02     강민호         CSR-2016-0430 조회조건 추가
 *
 * @author 누리생명 영업지원시스템 개발팀 (서준호)
 * @since 2015.07.21
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface AcVisitHistService {

	/**
	 * 방문활동 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 AcVisitHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registAcVisitHist(AcVisitHistVO vo) throws Exception;

	/**
	 * 방문활동 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 AcVisitHistVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyAcVisitHist(AcVisitHistVO vo) throws Exception;

	/**
	 * 방문활동 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 AcVisitHistVO
	 * @return void형
	 * @exception Exception
	 */
	void removeAcVisitHist(AcVisitHistVO vo) throws Exception;

	/**
	 * 방문활동 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 AcVisitHistVO
	 * @return 조회한 방문활동 변경이력
	 * @exception Exception
	 */
	AcVisitHistVO retrieveAcVisitHist(AcVisitHistVO vo) throws Exception;

	/**
	 * 방문활동 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 방문활동 변경이력 목록
	 * @exception Exception
	 */
	List<?> retrieveAcVisitHistList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 방문활동 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 방문활동 변경이력 총 갯수
	 * @exception
	 */
	int retrieveAcVisitHistListCnt(CmmDefaultVO searchVO);

}
