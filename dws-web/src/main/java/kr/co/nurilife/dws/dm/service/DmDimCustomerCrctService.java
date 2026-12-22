package kr.co.nurilife.dws.dm.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : DmDimCustomerCrctService.java
 * @Description : 고객차원 정정 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.26     이정민         최초생성
 * @ 2018.09.04     조은비         CSR-2018-0439 금감원 지적사항 반영
 * @ 2020.09.08     최동욱         CSR-2020-0849 예외처리 보완
 * @ 2023.03.25     권혁진         CSR-2023-0440 차세대 전환 대응
 *
 * @author 누리생명 정보계시스템 개발팀 (이정민)
 * @since 2017.01.26
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface DmDimCustomerCrctService {

	/**
	 * 고객차원 정정을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 DmDimCustomerCrctVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registDmDimCustomerCrct(DmDimCustomerCrctVO vo) throws Exception;

	/**
	 * 고객차원 정정을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 DmDimCustomerCrctVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyDmDimCustomerCrct(DmDimCustomerCrctVO vo) throws Exception;

	/**
	 * 고객차원 정정을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 DmDimCustomerCrctVO
	 * @return void형
	 * @exception Exception
	 */
	void removeDmDimCustomerCrct(DmDimCustomerCrctVO vo) throws Exception;

	/**
	 * 고객차원 정정을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 DmDimCustomerCrctVO
	 * @return 조회한 고객차원 정정
	 * @exception Exception
	 */
	DmDimCustomerCrctVO retrieveDmDimCustomerCrct(DmDimCustomerCrctVO vo) throws Exception;

	/**
	 * 고객차원 정정 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 고객차원 정정 목록
	 * @exception Exception
	 */
	List<?> retrieveDmDimCustomerCrctList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 고객차원 정정 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 고객차원 정정 총 갯수
	 * @exception
	 */
	int retrieveDmDimCustomerCrctListCnt(CmmDefaultVO searchVO);

}
