package kr.co.nurilife.fis.ar.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : ArSuspenseHistService.java
 * @Description : 가수금 변경이력 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.13     강민호         최초생성
 * @ 2015.09.03     이정민         CSR-2015-0499 조회조건 추가
 * @ 2018.01.10     최동욱         CSR-2018-0134 페이징 오류 수정
 *
 * @author 누리생명 회계·결산시스템 개발팀 (강민호)
 * @since 2012.04.13
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface ArSuspenseHistService {

	/**
	 * 가수금 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 ArSuspenseHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertArSuspenseHist(ArSuspenseHistVO vo) throws Exception;

	/**
	 * 가수금 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 ArSuspenseHistVO
	 * @return void형
	 * @exception Exception
	 */
	void updateArSuspenseHist(ArSuspenseHistVO vo) throws Exception;

	/**
	 * 가수금 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 ArSuspenseHistVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteArSuspenseHist(ArSuspenseHistVO vo) throws Exception;

	/**
	 * 가수금 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 ArSuspenseHistVO
	 * @return 조회한 가수금 변경이력
	 * @exception Exception
	 */
	ArSuspenseHistVO selectArSuspenseHist(ArSuspenseHistVO vo) throws Exception;

	/**
	 * 가수금 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 가수금 변경이력 목록
	 * @exception Exception
	 */
	List<?> selectArSuspenseHistList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 가수금 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 가수금 변경이력 총 갯수
	 * @exception
	 */
	int selectArSuspenseHistListTotCnt(CmmDefaultVO searchVO);

}
