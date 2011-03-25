package kr.co.nurilife.nbs.uw.service;

import java.util.List;

import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

/**
 * @Class Name : UwHoldService.java
 * @Description : 심사보류 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.15     신미경         최초생성
 * @ 2012.08.08     이정민         CSR-2012-0258 권한 체크 추가
 * @ 2024.03.25     김성훈         CSR-2024-0156 권한 체크 추가
 *
 * @author 누리생명 신계약시스템 구축 TF (신미경)
 * @since 2011.03.15
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface UwHoldService {

	/**
	 * 심사보류을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 UwHoldVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertUwHold(UwHoldVO vo) throws Exception;

	/**
	 * 심사보류을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 UwHoldVO
	 * @return void형
	 * @exception Exception
	 */
	void updateUwHold(UwHoldVO vo) throws Exception;

	/**
	 * 심사보류을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 UwHoldVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteUwHold(UwHoldVO vo) throws Exception;

	/**
	 * 심사보류을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 UwHoldVO
	 * @return 조회한 심사보류
	 * @exception Exception
	 */
	UwHoldVO selectUwHold(UwHoldVO vo) throws Exception;

	/**
	 * 심사보류 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 심사보류 목록
	 * @exception Exception
	 */
	List<?> selectUwHoldList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 심사보류 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 심사보류 총 갯수
	 * @exception
	 */
	int selectUwHoldListTotCnt(CmmDefaultVO searchVO);

}
