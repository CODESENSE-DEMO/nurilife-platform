package kr.co.nurilife.sfa.ac.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : AcVisitNotiService.java
 * @Description : 방문활동 통지 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.01     이정민         최초생성
 * @ 2017.01.22     신미경         CSR-2017-0193 운영 오류 수정
 * @ 2019.12.06     강민호         CSR-2019-0127 예외처리 보완
 * @ 2024.10.16     오지은         CSR-2024-0495 정렬순서 변경
 *
 * @author 누리생명 영업지원시스템 개발팀 (이정민)
 * @since 2015.07.01
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface AcVisitNotiService {

	/**
	 * 방문활동 통지을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 AcVisitNotiVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registAcVisitNoti(AcVisitNotiVO vo) throws Exception;

	/**
	 * 방문활동 통지을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 AcVisitNotiVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyAcVisitNoti(AcVisitNotiVO vo) throws Exception;

	/**
	 * 방문활동 통지을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 AcVisitNotiVO
	 * @return void형
	 * @exception Exception
	 */
	void removeAcVisitNoti(AcVisitNotiVO vo) throws Exception;

	/**
	 * 방문활동 통지을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 AcVisitNotiVO
	 * @return 조회한 방문활동 통지
	 * @exception Exception
	 */
	AcVisitNotiVO retrieveAcVisitNoti(AcVisitNotiVO vo) throws Exception;

	/**
	 * 방문활동 통지 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 방문활동 통지 목록
	 * @exception Exception
	 */
	List<?> retrieveAcVisitNotiList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 방문활동 통지 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 방문활동 통지 총 갯수
	 * @exception
	 */
	int retrieveAcVisitNotiListCnt(CmmDefaultVO searchVO);

}
