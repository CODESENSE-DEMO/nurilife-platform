package kr.co.nurilife.ccs.cb.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : CbCallbackDaySumService.java
 * @Description : 콜백 일집계 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.02     박지영         최초생성
 * @ 2014.10.11     서준호         CSR-2014-0083 운영 오류 수정
 * @ 2017.01.13     윤태식         CSR-2017-0581 컬럼 추가에 따른 수정
 * @ 2017.10.12     박지영         CSR-2017-0818 예외처리 보완
 *
 * @author 누리생명 콜센터시스템 개발팀 (박지영)
 * @since 2013.09.02
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface CbCallbackDaySumService {

	/**
	 * 콜백 일집계을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CbCallbackDaySumVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertCbCallbackDaySum(CbCallbackDaySumVO vo) throws Exception;

	/**
	 * 콜백 일집계을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CbCallbackDaySumVO
	 * @return void형
	 * @exception Exception
	 */
	void updateCbCallbackDaySum(CbCallbackDaySumVO vo) throws Exception;

	/**
	 * 콜백 일집계을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CbCallbackDaySumVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteCbCallbackDaySum(CbCallbackDaySumVO vo) throws Exception;

	/**
	 * 콜백 일집계을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CbCallbackDaySumVO
	 * @return 조회한 콜백 일집계
	 * @exception Exception
	 */
	CbCallbackDaySumVO selectCbCallbackDaySum(CbCallbackDaySumVO vo) throws Exception;

	/**
	 * 콜백 일집계 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 콜백 일집계 목록
	 * @exception Exception
	 */
	List<?> selectCbCallbackDaySumList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 콜백 일집계 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 콜백 일집계 총 갯수
	 * @exception
	 */
	int selectCbCallbackDaySumListTotCnt(CmmDefaultVO searchVO);

}
