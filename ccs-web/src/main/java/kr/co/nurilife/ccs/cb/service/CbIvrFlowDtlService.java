package kr.co.nurilife.ccs.cb.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : CbIvrFlowDtlService.java
 * @Description : ARS시나리오 상세 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.18     조은비         최초생성
 *
 * @author 누리생명 콜센터시스템 개발팀 (조은비)
 * @since 2013.09.18
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface CbIvrFlowDtlService {

	/**
	 * ARS시나리오 상세을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CbIvrFlowDtlVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertCbIvrFlowDtl(CbIvrFlowDtlVO vo) throws Exception;

	/**
	 * ARS시나리오 상세을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CbIvrFlowDtlVO
	 * @return void형
	 * @exception Exception
	 */
	void updateCbIvrFlowDtl(CbIvrFlowDtlVO vo) throws Exception;

	/**
	 * ARS시나리오 상세을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CbIvrFlowDtlVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteCbIvrFlowDtl(CbIvrFlowDtlVO vo) throws Exception;

	/**
	 * ARS시나리오 상세을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CbIvrFlowDtlVO
	 * @return 조회한 ARS시나리오 상세
	 * @exception Exception
	 */
	CbIvrFlowDtlVO selectCbIvrFlowDtl(CbIvrFlowDtlVO vo) throws Exception;

	/**
	 * ARS시나리오 상세 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return ARS시나리오 상세 목록
	 * @exception Exception
	 */
	List<?> selectCbIvrFlowDtlList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * ARS시나리오 상세 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return ARS시나리오 상세 총 갯수
	 * @exception
	 */
	int selectCbIvrFlowDtlListTotCnt(CmmDefaultVO searchVO);

}
