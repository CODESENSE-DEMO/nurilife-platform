package kr.co.nurilife.ccs.sm.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : SmTemplateAtchService.java
 * @Description : 메시지템플릿 첨부 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.13     임재현         최초생성
 * @ 2018.04.01     한승우         CSR-2018-0576 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 콜센터시스템 개발팀 (임재현)
 * @since 2013.09.13
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface SmTemplateAtchService {

	/**
	 * 메시지템플릿 첨부을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 SmTemplateAtchVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertSmTemplateAtch(SmTemplateAtchVO vo) throws Exception;

	/**
	 * 메시지템플릿 첨부을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 SmTemplateAtchVO
	 * @return void형
	 * @exception Exception
	 */
	void updateSmTemplateAtch(SmTemplateAtchVO vo) throws Exception;

	/**
	 * 메시지템플릿 첨부을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 SmTemplateAtchVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteSmTemplateAtch(SmTemplateAtchVO vo) throws Exception;

	/**
	 * 메시지템플릿 첨부을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 SmTemplateAtchVO
	 * @return 조회한 메시지템플릿 첨부
	 * @exception Exception
	 */
	SmTemplateAtchVO selectSmTemplateAtch(SmTemplateAtchVO vo) throws Exception;

	/**
	 * 메시지템플릿 첨부 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 메시지템플릿 첨부 목록
	 * @exception Exception
	 */
	List<?> selectSmTemplateAtchList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 메시지템플릿 첨부 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 메시지템플릿 첨부 총 갯수
	 * @exception
	 */
	int selectSmTemplateAtchListTotCnt(CmmDefaultVO searchVO);

}
