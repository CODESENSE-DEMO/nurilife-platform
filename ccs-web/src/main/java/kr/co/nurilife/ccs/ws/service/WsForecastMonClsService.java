package kr.co.nurilife.ccs.ws.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : WsForecastMonClsService.java
 * @Description : 콜예측 월마감 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.20     한승우         최초생성
 * @ 2020.01.26     신미경         CSR-2020-0147 금감원 지적사항 반영
 * @ 2024.11.11     조은비         CSR-2024-0215 페이징 오류 수정
 *
 * @author 누리생명 콜센터시스템 개발팀 (한승우)
 * @since 2013.09.20
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface WsForecastMonClsService {

	/**
	 * 콜예측 월마감을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 WsForecastMonClsVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertWsForecastMonCls(WsForecastMonClsVO vo) throws Exception;

	/**
	 * 콜예측 월마감을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 WsForecastMonClsVO
	 * @return void형
	 * @exception Exception
	 */
	void updateWsForecastMonCls(WsForecastMonClsVO vo) throws Exception;

	/**
	 * 콜예측 월마감을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 WsForecastMonClsVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteWsForecastMonCls(WsForecastMonClsVO vo) throws Exception;

	/**
	 * 콜예측 월마감을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 WsForecastMonClsVO
	 * @return 조회한 콜예측 월마감
	 * @exception Exception
	 */
	WsForecastMonClsVO selectWsForecastMonCls(WsForecastMonClsVO vo) throws Exception;

	/**
	 * 콜예측 월마감 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 콜예측 월마감 목록
	 * @exception Exception
	 */
	List<?> selectWsForecastMonClsList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 콜예측 월마감 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 콜예측 월마감 총 갯수
	 * @exception
	 */
	int selectWsForecastMonClsListTotCnt(CmmDefaultVO searchVO);

}
