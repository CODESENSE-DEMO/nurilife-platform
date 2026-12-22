package kr.co.nurilife.ccs.ws.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : WsForecastHistService.java
 * @Description : 콜예측 변경이력 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.25     강민호         최초생성
 * @ 2018.01.17     박지영         CSR-2018-0075 화면 항목 변경
 * @ 2022.10.08     정수진         CSR-2022-0104 상품 개정 반영
 *
 * @author 누리생명 콜센터시스템 개발팀 (강민호)
 * @since 2013.09.25
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface WsForecastHistService {

	/**
	 * 콜예측 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 WsForecastHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertWsForecastHist(WsForecastHistVO vo) throws Exception;

	/**
	 * 콜예측 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 WsForecastHistVO
	 * @return void형
	 * @exception Exception
	 */
	void updateWsForecastHist(WsForecastHistVO vo) throws Exception;

	/**
	 * 콜예측 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 WsForecastHistVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteWsForecastHist(WsForecastHistVO vo) throws Exception;

	/**
	 * 콜예측 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 WsForecastHistVO
	 * @return 조회한 콜예측 변경이력
	 * @exception Exception
	 */
	WsForecastHistVO selectWsForecastHist(WsForecastHistVO vo) throws Exception;

	/**
	 * 콜예측 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 콜예측 변경이력 목록
	 * @exception Exception
	 */
	List<?> selectWsForecastHistList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 콜예측 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 콜예측 변경이력 총 갯수
	 * @exception
	 */
	int selectWsForecastHistListTotCnt(CmmDefaultVO searchVO);

}
