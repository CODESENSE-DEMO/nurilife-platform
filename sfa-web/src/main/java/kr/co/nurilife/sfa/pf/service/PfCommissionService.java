package kr.co.nurilife.sfa.pf.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : PfCommissionService.java
 * @Description : 모집수수료 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.03     오지은         최초생성
 * @ 2018.06.05     박지영         CSR-2018-0431 상품 개정 반영
 *
 * @author 누리생명 영업지원시스템 개발팀 (오지은)
 * @since 2015.07.03
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface PfCommissionService {

	/**
	 * 모집수수료을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 PfCommissionVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registPfCommission(PfCommissionVO vo) throws Exception;

	/**
	 * 모집수수료을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 PfCommissionVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyPfCommission(PfCommissionVO vo) throws Exception;

	/**
	 * 모집수수료을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 PfCommissionVO
	 * @return void형
	 * @exception Exception
	 */
	void removePfCommission(PfCommissionVO vo) throws Exception;

	/**
	 * 모집수수료을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PfCommissionVO
	 * @return 조회한 모집수수료
	 * @exception Exception
	 */
	PfCommissionVO retrievePfCommission(PfCommissionVO vo) throws Exception;

	/**
	 * 모집수수료 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 모집수수료 목록
	 * @exception Exception
	 */
	List<?> retrievePfCommissionList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 모집수수료 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 모집수수료 총 갯수
	 * @exception
	 */
	int retrievePfCommissionListCnt(CmmDefaultVO searchVO);

}
