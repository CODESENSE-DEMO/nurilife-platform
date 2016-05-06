package kr.co.nurilife.nbs.ag.service;

import java.util.List;

import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

/**
 * @Class Name : AgCommRateService.java
 * @Description : 수수료율 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.14     서준호         최초생성
 * @ 2017.10.07     윤태식         CSR-2017-0758 화면 항목 변경
 * @ 2023.04.20     이정민         CSR-2023-0617 컬럼 추가에 따른 수정
 * @ 2023.07.15     황보람         CSR-2023-0430 예외처리 보완
 *
 * @author 누리생명 신계약시스템 구축 TF (서준호)
 * @since 2016.05.14
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface AgCommRateService {

	/**
	 * 수수료율을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 AgCommRateVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registAgCommRate(AgCommRateVO vo) throws Exception;

	/**
	 * 수수료율을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 AgCommRateVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyAgCommRate(AgCommRateVO vo) throws Exception;

	/**
	 * 수수료율을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 AgCommRateVO
	 * @return void형
	 * @exception Exception
	 */
	void removeAgCommRate(AgCommRateVO vo) throws Exception;

	/**
	 * 수수료율을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 AgCommRateVO
	 * @return 조회한 수수료율
	 * @exception Exception
	 */
	AgCommRateVO retrieveAgCommRate(AgCommRateVO vo) throws Exception;

	/**
	 * 수수료율 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 수수료율 목록
	 * @exception Exception
	 */
	List<?> retrieveAgCommRateList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 수수료율 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 수수료율 총 갯수
	 * @exception
	 */
	int retrieveAgCommRateListCnt(CmmDefaultVO searchVO);

}
