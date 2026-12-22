package kr.co.nurilife.ccs.cb.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : CbCallbackService.java
 * @Description : 콜백 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.11     박지영         최초생성
 * @ 2015.05.08     정수진         CSR-2015-0727 검색조건 기본값 변경
 *
 * @author 누리생명 콜센터시스템 개발팀 (박지영)
 * @since 2013.09.11
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface CbCallbackService {

	/**
	 * 콜백을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CbCallbackVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertCbCallback(CbCallbackVO vo) throws Exception;

	/**
	 * 콜백을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CbCallbackVO
	 * @return void형
	 * @exception Exception
	 */
	void updateCbCallback(CbCallbackVO vo) throws Exception;

	/**
	 * 콜백을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CbCallbackVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteCbCallback(CbCallbackVO vo) throws Exception;

	/**
	 * 콜백을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CbCallbackVO
	 * @return 조회한 콜백
	 * @exception Exception
	 */
	CbCallbackVO selectCbCallback(CbCallbackVO vo) throws Exception;

	/**
	 * 콜백 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 콜백 목록
	 * @exception Exception
	 */
	List<?> selectCbCallbackList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 콜백 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 콜백 총 갯수
	 * @exception
	 */
	int selectCbCallbackListTotCnt(CmmDefaultVO searchVO);

}
