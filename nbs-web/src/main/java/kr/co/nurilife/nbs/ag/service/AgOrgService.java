package kr.co.nurilife.nbs.ag.service;

import java.util.List;

import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

/**
 * @Class Name : AgOrgService.java
 * @Description : 모집조직 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.13     황보람         최초생성
 * @ 2022.10.09     임재현         CSR-2022-0183 성능 개선(인덱스 힌트 추가)
 * @ 2023.05.20     신미경         CSR-2023-0225 예외처리 보완
 *
 * @author 누리생명 신계약시스템 구축 TF (황보람)
 * @since 2016.05.13
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface AgOrgService {

	/**
	 * 모집조직을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 AgOrgVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registAgOrg(AgOrgVO vo) throws Exception;

	/**
	 * 모집조직을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 AgOrgVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyAgOrg(AgOrgVO vo) throws Exception;

	/**
	 * 모집조직을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 AgOrgVO
	 * @return void형
	 * @exception Exception
	 */
	void removeAgOrg(AgOrgVO vo) throws Exception;

	/**
	 * 모집조직을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 AgOrgVO
	 * @return 조회한 모집조직
	 * @exception Exception
	 */
	AgOrgVO retrieveAgOrg(AgOrgVO vo) throws Exception;

	/**
	 * 모집조직 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 모집조직 목록
	 * @exception Exception
	 */
	List<?> retrieveAgOrgList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 모집조직 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 모집조직 총 갯수
	 * @exception
	 */
	int retrieveAgOrgListCnt(CmmDefaultVO searchVO);

}
