package kr.co.nurilife.ccs.cb.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : CbOutCallHistService.java
 * @Description : 아웃바운드콜 변경이력 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.04     윤태식         최초생성
 *
 * @author 누리생명 콜센터시스템 개발팀 (윤태식)
 * @since 2013.09.04
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface CbOutCallHistService {

	/**
	 * 아웃바운드콜 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CbOutCallHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertCbOutCallHist(CbOutCallHistVO vo) throws Exception;

	/**
	 * 아웃바운드콜 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CbOutCallHistVO
	 * @return void형
	 * @exception Exception
	 */
	void updateCbOutCallHist(CbOutCallHistVO vo) throws Exception;

	/**
	 * 아웃바운드콜 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CbOutCallHistVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteCbOutCallHist(CbOutCallHistVO vo) throws Exception;

	/**
	 * 아웃바운드콜 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CbOutCallHistVO
	 * @return 조회한 아웃바운드콜 변경이력
	 * @exception Exception
	 */
	CbOutCallHistVO selectCbOutCallHist(CbOutCallHistVO vo) throws Exception;

	/**
	 * 아웃바운드콜 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 아웃바운드콜 변경이력 목록
	 * @exception Exception
	 */
	List<?> selectCbOutCallHistList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 아웃바운드콜 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 아웃바운드콜 변경이력 총 갯수
	 * @exception
	 */
	int selectCbOutCallHistListTotCnt(CmmDefaultVO searchVO);

}
