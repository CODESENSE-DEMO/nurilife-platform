package kr.co.nurilife.sfa.cm.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : CmEventHistService.java
 * @Description : 고객이벤트 변경이력 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.09     임재현         최초생성
 * @ 2016.04.22     이정민         CSR-2016-0316 예외처리 보완
 *
 * @author 누리생명 영업지원시스템 개발팀 (임재현)
 * @since 2015.07.09
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface CmEventHistService {

	/**
	 * 고객이벤트 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CmEventHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registCmEventHist(CmEventHistVO vo) throws Exception;

	/**
	 * 고객이벤트 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CmEventHistVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyCmEventHist(CmEventHistVO vo) throws Exception;

	/**
	 * 고객이벤트 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CmEventHistVO
	 * @return void형
	 * @exception Exception
	 */
	void removeCmEventHist(CmEventHistVO vo) throws Exception;

	/**
	 * 고객이벤트 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CmEventHistVO
	 * @return 조회한 고객이벤트 변경이력
	 * @exception Exception
	 */
	CmEventHistVO retrieveCmEventHist(CmEventHistVO vo) throws Exception;

	/**
	 * 고객이벤트 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 고객이벤트 변경이력 목록
	 * @exception Exception
	 */
	List<?> retrieveCmEventHistList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 고객이벤트 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 고객이벤트 변경이력 총 갯수
	 * @exception
	 */
	int retrieveCmEventHistListCnt(CmmDefaultVO searchVO);

}
