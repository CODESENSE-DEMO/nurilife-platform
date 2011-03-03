package kr.co.nurilife.nbs.pd.service;

import java.util.List;

import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

/**
 * @Class Name : PdRiderService.java
 * @Description : 특약 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.04     이정민         최초생성
 * @ 2017.04.18     윤태식         CSR-2017-0324 성능 개선(인덱스 힌트 추가)
 * @ 2019.05.20     장혜린         CSR-2019-0850 불필요 로그 정리
 * @ 2022.01.16     조은비         CSR-2022-0763 상품 개정 반영
 * @ 2023.07.19     신미경         CSR-2023-0496 페이징 오류 수정
 *
 * @author 누리생명 신계약시스템 구축 TF (이정민)
 * @since 2011.03.04
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface PdRiderService {

	/**
	 * 특약을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 PdRiderVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertPdRider(PdRiderVO vo) throws Exception;

	/**
	 * 특약을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 PdRiderVO
	 * @return void형
	 * @exception Exception
	 */
	void updatePdRider(PdRiderVO vo) throws Exception;

	/**
	 * 특약을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 PdRiderVO
	 * @return void형
	 * @exception Exception
	 */
	void deletePdRider(PdRiderVO vo) throws Exception;

	/**
	 * 특약을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PdRiderVO
	 * @return 조회한 특약
	 * @exception Exception
	 */
	PdRiderVO selectPdRider(PdRiderVO vo) throws Exception;

	/**
	 * 특약 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 특약 목록
	 * @exception Exception
	 */
	List<?> selectPdRiderList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 특약 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 특약 총 갯수
	 * @exception
	 */
	int selectPdRiderListTotCnt(CmmDefaultVO searchVO);

}
