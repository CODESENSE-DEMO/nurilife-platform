package kr.co.nurilife.ccs.ws.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : WsForecastService.java
 * @Description : 콜예측 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.03     김성훈         최초생성
 * @ 2017.02.14     박지영         CSR-2017-0347 조회조건 추가
 * @ 2020.11.14     권혁진         CSR-2020-0106 화면 항목 변경
 * @ 2023.05.03     강민호         CSR-2023-0677 페이징 오류 수정
 * @ 2023.06.06     강민호         CSR-2023-0104 개인정보 마스킹 적용
 *
 * @author 누리생명 콜센터시스템 개발팀 (김성훈)
 * @since 2013.09.03
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface WsForecastService {

	/**
	 * 콜예측을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 WsForecastVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertWsForecast(WsForecastVO vo) throws Exception;

	/**
	 * 콜예측을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 WsForecastVO
	 * @return void형
	 * @exception Exception
	 */
	void updateWsForecast(WsForecastVO vo) throws Exception;

	/**
	 * 콜예측을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 WsForecastVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteWsForecast(WsForecastVO vo) throws Exception;

	/**
	 * 콜예측을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 WsForecastVO
	 * @return 조회한 콜예측
	 * @exception Exception
	 */
	WsForecastVO selectWsForecast(WsForecastVO vo) throws Exception;

	/**
	 * 콜예측 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 콜예측 목록
	 * @exception Exception
	 */
	List<?> selectWsForecastList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 콜예측 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 콜예측 총 갯수
	 * @exception
	 */
	int selectWsForecastListTotCnt(CmmDefaultVO searchVO);

}
