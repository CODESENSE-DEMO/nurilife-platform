package kr.co.nurilife.ccs.cb.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : CbIvrFlowAtchService.java
 * @Description : ARS시나리오 첨부 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.17     윤태식         최초생성
 * @ 2019.10.25     한승우         CSR-2019-0043 개인정보 마스킹 적용
 * @ 2021.06.21     강민호         CSR-2021-0619 신규 상품 대응
 *
 * @author 누리생명 콜센터시스템 개발팀 (윤태식)
 * @since 2013.09.17
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface CbIvrFlowAtchService {

	/**
	 * ARS시나리오 첨부을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CbIvrFlowAtchVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertCbIvrFlowAtch(CbIvrFlowAtchVO vo) throws Exception;

	/**
	 * ARS시나리오 첨부을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CbIvrFlowAtchVO
	 * @return void형
	 * @exception Exception
	 */
	void updateCbIvrFlowAtch(CbIvrFlowAtchVO vo) throws Exception;

	/**
	 * ARS시나리오 첨부을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CbIvrFlowAtchVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteCbIvrFlowAtch(CbIvrFlowAtchVO vo) throws Exception;

	/**
	 * ARS시나리오 첨부을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CbIvrFlowAtchVO
	 * @return 조회한 ARS시나리오 첨부
	 * @exception Exception
	 */
	CbIvrFlowAtchVO selectCbIvrFlowAtch(CbIvrFlowAtchVO vo) throws Exception;

	/**
	 * ARS시나리오 첨부 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return ARS시나리오 첨부 목록
	 * @exception Exception
	 */
	List<?> selectCbIvrFlowAtchList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * ARS시나리오 첨부 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return ARS시나리오 첨부 총 갯수
	 * @exception
	 */
	int selectCbIvrFlowAtchListTotCnt(CmmDefaultVO searchVO);

}
