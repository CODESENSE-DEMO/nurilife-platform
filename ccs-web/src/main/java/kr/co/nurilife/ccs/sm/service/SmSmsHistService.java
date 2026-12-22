package kr.co.nurilife.ccs.sm.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : SmSmsHistService.java
 * @Description : 문자발송 변경이력 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.04     오지은         최초생성
 * @ 2016.04.13     임재현         CSR-2016-0651 검색조건 기본값 변경
 * @ 2017.02.02     강민호         CSR-2017-0876 화면 항목 변경
 * @ 2024.08.27     황보람         CSR-2024-0466 검색조건 기본값 변경
 *
 * @author 누리생명 콜센터시스템 개발팀 (오지은)
 * @since 2013.09.04
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface SmSmsHistService {

	/**
	 * 문자발송 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 SmSmsHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertSmSmsHist(SmSmsHistVO vo) throws Exception;

	/**
	 * 문자발송 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 SmSmsHistVO
	 * @return void형
	 * @exception Exception
	 */
	void updateSmSmsHist(SmSmsHistVO vo) throws Exception;

	/**
	 * 문자발송 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 SmSmsHistVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteSmSmsHist(SmSmsHistVO vo) throws Exception;

	/**
	 * 문자발송 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 SmSmsHistVO
	 * @return 조회한 문자발송 변경이력
	 * @exception Exception
	 */
	SmSmsHistVO selectSmSmsHist(SmSmsHistVO vo) throws Exception;

	/**
	 * 문자발송 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 문자발송 변경이력 목록
	 * @exception Exception
	 */
	List<?> selectSmSmsHistList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 문자발송 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 문자발송 변경이력 총 갯수
	 * @exception
	 */
	int selectSmSmsHistListTotCnt(CmmDefaultVO searchVO);

}
