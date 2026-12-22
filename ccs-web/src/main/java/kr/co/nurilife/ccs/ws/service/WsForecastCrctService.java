package kr.co.nurilife.ccs.ws.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : WsForecastCrctService.java
 * @Description : 콜예측 정정 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.20     강민호         최초생성
 * @ 2017.03.12     장혜린         CSR-2017-0518 화면 항목 변경
 * @ 2021.03.28     황보람         CSR-2021-0659 페이징 오류 수정
 * @ 2022.07.08     정수진         CSR-2022-0220 예외처리 보완
 * @ 2024.09.02     한승우         CSR-2024-0271 컬럼 추가에 따른 수정
 *
 * @author 누리생명 콜센터시스템 개발팀 (강민호)
 * @since 2013.09.20
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface WsForecastCrctService {

	/**
	 * 콜예측 정정을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 WsForecastCrctVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertWsForecastCrct(WsForecastCrctVO vo) throws Exception;

	/**
	 * 콜예측 정정을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 WsForecastCrctVO
	 * @return void형
	 * @exception Exception
	 */
	void updateWsForecastCrct(WsForecastCrctVO vo) throws Exception;

	/**
	 * 콜예측 정정을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 WsForecastCrctVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteWsForecastCrct(WsForecastCrctVO vo) throws Exception;

	/**
	 * 콜예측 정정을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 WsForecastCrctVO
	 * @return 조회한 콜예측 정정
	 * @exception Exception
	 */
	WsForecastCrctVO selectWsForecastCrct(WsForecastCrctVO vo) throws Exception;

	/**
	 * 콜예측 정정 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 콜예측 정정 목록
	 * @exception Exception
	 */
	List<?> selectWsForecastCrctList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 콜예측 정정 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 콜예측 정정 총 갯수
	 * @exception
	 */
	int selectWsForecastCrctListTotCnt(CmmDefaultVO searchVO);

}
