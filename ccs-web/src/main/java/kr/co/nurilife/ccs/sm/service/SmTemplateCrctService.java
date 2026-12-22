package kr.co.nurilife.ccs.sm.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : SmTemplateCrctService.java
 * @Description : 메시지템플릿 정정 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.06     조은비         최초생성
 * @ 2017.07.03     윤태식         CSR-2017-0257 예외처리 보완
 * @ 2024.07.26     강민호         CSR-2024-0408 금감원 지적사항 반영
 *
 * @author 누리생명 콜센터시스템 개발팀 (조은비)
 * @since 2013.09.06
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface SmTemplateCrctService {

	/**
	 * 메시지템플릿 정정을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 SmTemplateCrctVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertSmTemplateCrct(SmTemplateCrctVO vo) throws Exception;

	/**
	 * 메시지템플릿 정정을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 SmTemplateCrctVO
	 * @return void형
	 * @exception Exception
	 */
	void updateSmTemplateCrct(SmTemplateCrctVO vo) throws Exception;

	/**
	 * 메시지템플릿 정정을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 SmTemplateCrctVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteSmTemplateCrct(SmTemplateCrctVO vo) throws Exception;

	/**
	 * 메시지템플릿 정정을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 SmTemplateCrctVO
	 * @return 조회한 메시지템플릿 정정
	 * @exception Exception
	 */
	SmTemplateCrctVO selectSmTemplateCrct(SmTemplateCrctVO vo) throws Exception;

	/**
	 * 메시지템플릿 정정 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 메시지템플릿 정정 목록
	 * @exception Exception
	 */
	List<?> selectSmTemplateCrctList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 메시지템플릿 정정 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 메시지템플릿 정정 총 갯수
	 * @exception
	 */
	int selectSmTemplateCrctListTotCnt(CmmDefaultVO searchVO);

}
