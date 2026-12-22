package kr.co.nurilife.ccs.cb.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : CbCallbackTrgtService.java
 * @Description : 콜백 처리대상 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.09     장혜린         최초생성
 * @ 2022.11.11     권혁진         CSR-2022-0680 예외처리 보완
 * @ 2023.04.14     신미경         CSR-2023-0850 상품 개정 반영
 *
 * @author 누리생명 콜센터시스템 개발팀 (장혜린)
 * @since 2013.09.09
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface CbCallbackTrgtService {

	/**
	 * 콜백 처리대상을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CbCallbackTrgtVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertCbCallbackTrgt(CbCallbackTrgtVO vo) throws Exception;

	/**
	 * 콜백 처리대상을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CbCallbackTrgtVO
	 * @return void형
	 * @exception Exception
	 */
	void updateCbCallbackTrgt(CbCallbackTrgtVO vo) throws Exception;

	/**
	 * 콜백 처리대상을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CbCallbackTrgtVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteCbCallbackTrgt(CbCallbackTrgtVO vo) throws Exception;

	/**
	 * 콜백 처리대상을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CbCallbackTrgtVO
	 * @return 조회한 콜백 처리대상
	 * @exception Exception
	 */
	CbCallbackTrgtVO selectCbCallbackTrgt(CbCallbackTrgtVO vo) throws Exception;

	/**
	 * 콜백 처리대상 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 콜백 처리대상 목록
	 * @exception Exception
	 */
	List<?> selectCbCallbackTrgtList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 콜백 처리대상 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 콜백 처리대상 총 갯수
	 * @exception
	 */
	int selectCbCallbackTrgtListTotCnt(CmmDefaultVO searchVO);

}
