package kr.co.nurilife.ccs.cb.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : CbIvrFlowHistService.java
 * @Description : ARS시나리오 변경이력 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.20     서준호         최초생성
 * @ 2017.04.24     윤태식         CSR-2017-0148 상품 개정 반영
 * @ 2022.04.07     오지은         CSR-2022-0533 운영 오류 수정
 * @ 2023.04.24     정수진         CSR-2023-0763 컬럼 추가에 따른 수정
 *
 * @author 누리생명 콜센터시스템 개발팀 (서준호)
 * @since 2013.09.20
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface CbIvrFlowHistService {

	/**
	 * ARS시나리오 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CbIvrFlowHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertCbIvrFlowHist(CbIvrFlowHistVO vo) throws Exception;

	/**
	 * ARS시나리오 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CbIvrFlowHistVO
	 * @return void형
	 * @exception Exception
	 */
	void updateCbIvrFlowHist(CbIvrFlowHistVO vo) throws Exception;

	/**
	 * ARS시나리오 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CbIvrFlowHistVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteCbIvrFlowHist(CbIvrFlowHistVO vo) throws Exception;

	/**
	 * ARS시나리오 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CbIvrFlowHistVO
	 * @return 조회한 ARS시나리오 변경이력
	 * @exception Exception
	 */
	CbIvrFlowHistVO selectCbIvrFlowHist(CbIvrFlowHistVO vo) throws Exception;

	/**
	 * ARS시나리오 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return ARS시나리오 변경이력 목록
	 * @exception Exception
	 */
	List<?> selectCbIvrFlowHistList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * ARS시나리오 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return ARS시나리오 변경이력 총 갯수
	 * @exception
	 */
	int selectCbIvrFlowHistListTotCnt(CmmDefaultVO searchVO);

}
