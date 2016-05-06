package kr.co.nurilife.nbs.ag.service;

import java.util.List;

import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

/**
 * @Class Name : AgCommissionService.java
 * @Description : 수수료 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.04     강민호         최초생성
 * @ 2018.04.09     권혁진         CSR-2018-0491 화면 항목 변경
 * @ 2018.04.16     조은비         CSR-2018-0201 운영 오류 수정
 * @ 2018.10.20     신미경         CSR-2018-0163 검색조건 기본값 변경
 * @ 2023.02.18     정수진         CSR-2023-0122 화면 항목 변경
 *
 * @author 누리생명 신계약시스템 구축 TF (강민호)
 * @since 2016.05.04
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface AgCommissionService {

	/**
	 * 수수료을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 AgCommissionVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registAgCommission(AgCommissionVO vo) throws Exception;

	/**
	 * 수수료을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 AgCommissionVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyAgCommission(AgCommissionVO vo) throws Exception;

	/**
	 * 수수료을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 AgCommissionVO
	 * @return void형
	 * @exception Exception
	 */
	void removeAgCommission(AgCommissionVO vo) throws Exception;

	/**
	 * 수수료을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 AgCommissionVO
	 * @return 조회한 수수료
	 * @exception Exception
	 */
	AgCommissionVO retrieveAgCommission(AgCommissionVO vo) throws Exception;

	/**
	 * 수수료 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 수수료 목록
	 * @exception Exception
	 */
	List<?> retrieveAgCommissionList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 수수료 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 수수료 총 갯수
	 * @exception
	 */
	int retrieveAgCommissionListCnt(CmmDefaultVO searchVO);

}
