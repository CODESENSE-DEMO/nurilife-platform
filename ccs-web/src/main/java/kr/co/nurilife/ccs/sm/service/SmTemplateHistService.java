package kr.co.nurilife.ccs.sm.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : SmTemplateHistService.java
 * @Description : 메시지템플릿 변경이력 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.03     정수진         최초생성
 * @ 2018.03.02     조은비         CSR-2018-0442 화면 항목 변경
 * @ 2023.07.28     이정민         CSR-2023-0708 컬럼 추가에 따른 수정
 * @ 2024.03.11     정수진         CSR-2024-0701 차세대 전환 대응
 * @ 2024.04.12     이정민         CSR-2024-0853 예외처리 보완
 *
 * @author 누리생명 콜센터시스템 개발팀 (정수진)
 * @since 2013.09.03
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface SmTemplateHistService {

	/**
	 * 메시지템플릿 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 SmTemplateHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertSmTemplateHist(SmTemplateHistVO vo) throws Exception;

	/**
	 * 메시지템플릿 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 SmTemplateHistVO
	 * @return void형
	 * @exception Exception
	 */
	void updateSmTemplateHist(SmTemplateHistVO vo) throws Exception;

	/**
	 * 메시지템플릿 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 SmTemplateHistVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteSmTemplateHist(SmTemplateHistVO vo) throws Exception;

	/**
	 * 메시지템플릿 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 SmTemplateHistVO
	 * @return 조회한 메시지템플릿 변경이력
	 * @exception Exception
	 */
	SmTemplateHistVO selectSmTemplateHist(SmTemplateHistVO vo) throws Exception;

	/**
	 * 메시지템플릿 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 메시지템플릿 변경이력 목록
	 * @exception Exception
	 */
	List<?> selectSmTemplateHistList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 메시지템플릿 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 메시지템플릿 변경이력 총 갯수
	 * @exception
	 */
	int selectSmTemplateHistListTotCnt(CmmDefaultVO searchVO);

}
