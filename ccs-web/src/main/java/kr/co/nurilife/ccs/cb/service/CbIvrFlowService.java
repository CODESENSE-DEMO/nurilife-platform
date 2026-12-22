package kr.co.nurilife.ccs.cb.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : CbIvrFlowService.java
 * @Description : ARS시나리오 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.09     장혜린         최초생성
 * @ 2014.02.02     김성훈         CSR-2014-0838 검색조건 기본값 변경
 * @ 2018.11.02     장혜린         CSR-2018-0657 페이징 오류 수정
 *
 * @author 누리생명 콜센터시스템 개발팀 (장혜린)
 * @since 2013.09.09
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface CbIvrFlowService {

	/**
	 * ARS시나리오을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CbIvrFlowVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertCbIvrFlow(CbIvrFlowVO vo) throws Exception;

	/**
	 * ARS시나리오을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CbIvrFlowVO
	 * @return void형
	 * @exception Exception
	 */
	void updateCbIvrFlow(CbIvrFlowVO vo) throws Exception;

	/**
	 * ARS시나리오을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CbIvrFlowVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteCbIvrFlow(CbIvrFlowVO vo) throws Exception;

	/**
	 * ARS시나리오을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CbIvrFlowVO
	 * @return 조회한 ARS시나리오
	 * @exception Exception
	 */
	CbIvrFlowVO selectCbIvrFlow(CbIvrFlowVO vo) throws Exception;

	/**
	 * ARS시나리오 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return ARS시나리오 목록
	 * @exception Exception
	 */
	List<?> selectCbIvrFlowList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * ARS시나리오 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return ARS시나리오 총 갯수
	 * @exception
	 */
	int selectCbIvrFlowListTotCnt(CmmDefaultVO searchVO);

}
