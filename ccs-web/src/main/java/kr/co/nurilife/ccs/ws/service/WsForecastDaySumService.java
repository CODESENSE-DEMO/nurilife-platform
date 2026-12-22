package kr.co.nurilife.ccs.ws.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : WsForecastDaySumService.java
 * @Description : 콜예측 일집계 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.13     서준호         최초생성
 * @ 2023.01.01     윤태식         CSR-2023-0041 금감원 지적사항 반영
 *
 * @author 누리생명 콜센터시스템 개발팀 (서준호)
 * @since 2013.09.13
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface WsForecastDaySumService {

	/**
	 * 콜예측 일집계을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 WsForecastDaySumVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertWsForecastDaySum(WsForecastDaySumVO vo) throws Exception;

	/**
	 * 콜예측 일집계을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 WsForecastDaySumVO
	 * @return void형
	 * @exception Exception
	 */
	void updateWsForecastDaySum(WsForecastDaySumVO vo) throws Exception;

	/**
	 * 콜예측 일집계을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 WsForecastDaySumVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteWsForecastDaySum(WsForecastDaySumVO vo) throws Exception;

	/**
	 * 콜예측 일집계을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 WsForecastDaySumVO
	 * @return 조회한 콜예측 일집계
	 * @exception Exception
	 */
	WsForecastDaySumVO selectWsForecastDaySum(WsForecastDaySumVO vo) throws Exception;

	/**
	 * 콜예측 일집계 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 콜예측 일집계 목록
	 * @exception Exception
	 */
	List<?> selectWsForecastDaySumList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 콜예측 일집계 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 콜예측 일집계 총 갯수
	 * @exception
	 */
	int selectWsForecastDaySumListTotCnt(CmmDefaultVO searchVO);

}
