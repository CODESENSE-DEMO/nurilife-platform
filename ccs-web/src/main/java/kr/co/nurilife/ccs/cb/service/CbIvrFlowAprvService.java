package kr.co.nurilife.ccs.cb.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : CbIvrFlowAprvService.java
 * @Description : ARS시나리오 결재 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.20     윤태식         최초생성
 * @ 2018.01.11     장혜린         CSR-2018-0653 예외처리 보완
 * @ 2019.02.05     오지은         CSR-2019-0421 정렬순서 변경
 * @ 2021.08.06     정수진         CSR-2021-0547 정렬순서 변경
 * @ 2022.11.09     오지은         CSR-2022-0483 화면 항목 변경
 *
 * @author 누리생명 콜센터시스템 개발팀 (윤태식)
 * @since 2013.09.20
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface CbIvrFlowAprvService {

	/**
	 * ARS시나리오 결재을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CbIvrFlowAprvVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertCbIvrFlowAprv(CbIvrFlowAprvVO vo) throws Exception;

	/**
	 * ARS시나리오 결재을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CbIvrFlowAprvVO
	 * @return void형
	 * @exception Exception
	 */
	void updateCbIvrFlowAprv(CbIvrFlowAprvVO vo) throws Exception;

	/**
	 * ARS시나리오 결재을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CbIvrFlowAprvVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteCbIvrFlowAprv(CbIvrFlowAprvVO vo) throws Exception;

	/**
	 * ARS시나리오 결재을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CbIvrFlowAprvVO
	 * @return 조회한 ARS시나리오 결재
	 * @exception Exception
	 */
	CbIvrFlowAprvVO selectCbIvrFlowAprv(CbIvrFlowAprvVO vo) throws Exception;

	/**
	 * ARS시나리오 결재 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return ARS시나리오 결재 목록
	 * @exception Exception
	 */
	List<?> selectCbIvrFlowAprvList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * ARS시나리오 결재 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return ARS시나리오 결재 총 갯수
	 * @exception
	 */
	int selectCbIvrFlowAprvListTotCnt(CmmDefaultVO searchVO);

}
