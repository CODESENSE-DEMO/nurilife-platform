package kr.co.nurilife.fis.ar.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : ArReceivableCrctService.java
 * @Description : 미수채권 정정 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.20     최동욱         최초생성
 * @ 2019.04.25     최동욱         CSR-2019-0800 운영 오류 수정
 * @ 2020.05.08     강민호         CSR-2020-0083 금감원 지적사항 반영
 * @ 2021.12.25     이정민         CSR-2021-0137 신규 상품 대응
 *
 * @author 누리생명 회계·결산시스템 개발팀 (최동욱)
 * @since 2012.04.20
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface ArReceivableCrctService {

	/**
	 * 미수채권 정정을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 ArReceivableCrctVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertArReceivableCrct(ArReceivableCrctVO vo) throws Exception;

	/**
	 * 미수채권 정정을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 ArReceivableCrctVO
	 * @return void형
	 * @exception Exception
	 */
	void updateArReceivableCrct(ArReceivableCrctVO vo) throws Exception;

	/**
	 * 미수채권 정정을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 ArReceivableCrctVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteArReceivableCrct(ArReceivableCrctVO vo) throws Exception;

	/**
	 * 미수채권 정정을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 ArReceivableCrctVO
	 * @return 조회한 미수채권 정정
	 * @exception Exception
	 */
	ArReceivableCrctVO selectArReceivableCrct(ArReceivableCrctVO vo) throws Exception;

	/**
	 * 미수채권 정정 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 미수채권 정정 목록
	 * @exception Exception
	 */
	List<?> selectArReceivableCrctList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 미수채권 정정 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 미수채권 정정 총 갯수
	 * @exception
	 */
	int selectArReceivableCrctListTotCnt(CmmDefaultVO searchVO);

}
