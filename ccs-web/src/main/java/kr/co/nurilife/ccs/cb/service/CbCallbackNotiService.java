package kr.co.nurilife.ccs.cb.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : CbCallbackNotiService.java
 * @Description : 콜백 통지 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.25     이정민         최초생성
 * @ 2014.02.13     신미경         CSR-2014-0865 컬럼 추가에 따른 수정
 * @ 2015.02.01     이정민         CSR-2015-0855 예외처리 보완
 * @ 2018.01.02     박지영         CSR-2018-0082 금감원 지적사항 반영
 * @ 2024.05.25     조은비         CSR-2024-0204 조회조건 추가
 *
 * @author 누리생명 콜센터시스템 개발팀 (이정민)
 * @since 2013.09.25
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface CbCallbackNotiService {

	/**
	 * 콜백 통지을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CbCallbackNotiVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertCbCallbackNoti(CbCallbackNotiVO vo) throws Exception;

	/**
	 * 콜백 통지을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CbCallbackNotiVO
	 * @return void형
	 * @exception Exception
	 */
	void updateCbCallbackNoti(CbCallbackNotiVO vo) throws Exception;

	/**
	 * 콜백 통지을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CbCallbackNotiVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteCbCallbackNoti(CbCallbackNotiVO vo) throws Exception;

	/**
	 * 콜백 통지을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CbCallbackNotiVO
	 * @return 조회한 콜백 통지
	 * @exception Exception
	 */
	CbCallbackNotiVO selectCbCallbackNoti(CbCallbackNotiVO vo) throws Exception;

	/**
	 * 콜백 통지 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 콜백 통지 목록
	 * @exception Exception
	 */
	List<?> selectCbCallbackNotiList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 콜백 통지 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 콜백 통지 총 갯수
	 * @exception
	 */
	int selectCbCallbackNotiListTotCnt(CmmDefaultVO searchVO);

}
