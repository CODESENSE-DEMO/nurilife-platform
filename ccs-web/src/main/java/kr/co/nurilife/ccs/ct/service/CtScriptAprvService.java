package kr.co.nurilife.ccs.ct.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : CtScriptAprvService.java
 * @Description : 상담스크립트 결재 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.08     강민호         최초생성
 * @ 2021.08.19     오지은         CSR-2021-0101 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 콜센터시스템 개발팀 (강민호)
 * @since 2013.09.08
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface CtScriptAprvService {

	/**
	 * 상담스크립트 결재을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CtScriptAprvVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertCtScriptAprv(CtScriptAprvVO vo) throws Exception;

	/**
	 * 상담스크립트 결재을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CtScriptAprvVO
	 * @return void형
	 * @exception Exception
	 */
	void updateCtScriptAprv(CtScriptAprvVO vo) throws Exception;

	/**
	 * 상담스크립트 결재을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CtScriptAprvVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteCtScriptAprv(CtScriptAprvVO vo) throws Exception;

	/**
	 * 상담스크립트 결재을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CtScriptAprvVO
	 * @return 조회한 상담스크립트 결재
	 * @exception Exception
	 */
	CtScriptAprvVO selectCtScriptAprv(CtScriptAprvVO vo) throws Exception;

	/**
	 * 상담스크립트 결재 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 상담스크립트 결재 목록
	 * @exception Exception
	 */
	List<?> selectCtScriptAprvList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 상담스크립트 결재 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 상담스크립트 결재 총 갯수
	 * @exception
	 */
	int selectCtScriptAprvListTotCnt(CmmDefaultVO searchVO);

}
