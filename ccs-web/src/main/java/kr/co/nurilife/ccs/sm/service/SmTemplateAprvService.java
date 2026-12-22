package kr.co.nurilife.ccs.sm.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : SmTemplateAprvService.java
 * @Description : 메시지템플릿 결재 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.25     정수진         최초생성
 *
 * @author 누리생명 콜센터시스템 개발팀 (정수진)
 * @since 2013.09.25
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface SmTemplateAprvService {

	/**
	 * 메시지템플릿 결재을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 SmTemplateAprvVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertSmTemplateAprv(SmTemplateAprvVO vo) throws Exception;

	/**
	 * 메시지템플릿 결재을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 SmTemplateAprvVO
	 * @return void형
	 * @exception Exception
	 */
	void updateSmTemplateAprv(SmTemplateAprvVO vo) throws Exception;

	/**
	 * 메시지템플릿 결재을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 SmTemplateAprvVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteSmTemplateAprv(SmTemplateAprvVO vo) throws Exception;

	/**
	 * 메시지템플릿 결재을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 SmTemplateAprvVO
	 * @return 조회한 메시지템플릿 결재
	 * @exception Exception
	 */
	SmTemplateAprvVO selectSmTemplateAprv(SmTemplateAprvVO vo) throws Exception;

	/**
	 * 메시지템플릿 결재 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 메시지템플릿 결재 목록
	 * @exception Exception
	 */
	List<?> selectSmTemplateAprvList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 메시지템플릿 결재 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 메시지템플릿 결재 총 갯수
	 * @exception
	 */
	int selectSmTemplateAprvListTotCnt(CmmDefaultVO searchVO);

}
