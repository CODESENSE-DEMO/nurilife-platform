package kr.co.nurilife.ccs.sm.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : SmDmDaySumService.java
 * @Description : 우편발송 일집계 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.21     서준호         최초생성
 *
 * @author 누리생명 콜센터시스템 개발팀 (서준호)
 * @since 2013.09.21
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface SmDmDaySumService {

	/**
	 * 우편발송 일집계을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 SmDmDaySumVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertSmDmDaySum(SmDmDaySumVO vo) throws Exception;

	/**
	 * 우편발송 일집계을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 SmDmDaySumVO
	 * @return void형
	 * @exception Exception
	 */
	void updateSmDmDaySum(SmDmDaySumVO vo) throws Exception;

	/**
	 * 우편발송 일집계을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 SmDmDaySumVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteSmDmDaySum(SmDmDaySumVO vo) throws Exception;

	/**
	 * 우편발송 일집계을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 SmDmDaySumVO
	 * @return 조회한 우편발송 일집계
	 * @exception Exception
	 */
	SmDmDaySumVO selectSmDmDaySum(SmDmDaySumVO vo) throws Exception;

	/**
	 * 우편발송 일집계 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 우편발송 일집계 목록
	 * @exception Exception
	 */
	List<?> selectSmDmDaySumList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 우편발송 일집계 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 우편발송 일집계 총 갯수
	 * @exception
	 */
	int selectSmDmDaySumListTotCnt(CmmDefaultVO searchVO);

}
