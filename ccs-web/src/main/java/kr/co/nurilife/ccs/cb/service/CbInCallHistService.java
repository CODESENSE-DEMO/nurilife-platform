package kr.co.nurilife.ccs.cb.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : CbInCallHistService.java
 * @Description : 인바운드콜 변경이력 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.10     조은비         최초생성
 * @ 2014.08.20     강민호         CSR-2014-0771 정렬순서 변경
 * @ 2018.05.19     최동욱         CSR-2018-0329 화면 항목 변경
 * @ 2021.07.21     장혜린         CSR-2021-0450 상품 개정 반영
 *
 * @author 누리생명 콜센터시스템 개발팀 (조은비)
 * @since 2013.09.10
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface CbInCallHistService {

	/**
	 * 인바운드콜 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CbInCallHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertCbInCallHist(CbInCallHistVO vo) throws Exception;

	/**
	 * 인바운드콜 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CbInCallHistVO
	 * @return void형
	 * @exception Exception
	 */
	void updateCbInCallHist(CbInCallHistVO vo) throws Exception;

	/**
	 * 인바운드콜 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CbInCallHistVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteCbInCallHist(CbInCallHistVO vo) throws Exception;

	/**
	 * 인바운드콜 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CbInCallHistVO
	 * @return 조회한 인바운드콜 변경이력
	 * @exception Exception
	 */
	CbInCallHistVO selectCbInCallHist(CbInCallHistVO vo) throws Exception;

	/**
	 * 인바운드콜 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 인바운드콜 변경이력 목록
	 * @exception Exception
	 */
	List<?> selectCbInCallHistList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 인바운드콜 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 인바운드콜 변경이력 총 갯수
	 * @exception
	 */
	int selectCbInCallHistListTotCnt(CmmDefaultVO searchVO);

}
