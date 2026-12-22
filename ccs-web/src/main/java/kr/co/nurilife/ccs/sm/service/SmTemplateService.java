package kr.co.nurilife.ccs.sm.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : SmTemplateService.java
 * @Description : 메시지템플릿 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.15     이정민         최초생성
 * @ 2014.06.03     황보람         CSR-2014-0034 성능 개선(인덱스 힌트 추가)
 * @ 2015.01.21     서준호         CSR-2015-0045 컬럼 추가에 따른 수정
 * @ 2018.07.26     임재현         CSR-2018-0001 신규 상품 대응
 * @ 2022.03.12     오지은         CSR-2022-0376 페이징 오류 수정
 *
 * @author 누리생명 콜센터시스템 개발팀 (이정민)
 * @since 2013.09.15
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface SmTemplateService {

	/**
	 * 메시지템플릿을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 SmTemplateVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertSmTemplate(SmTemplateVO vo) throws Exception;

	/**
	 * 메시지템플릿을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 SmTemplateVO
	 * @return void형
	 * @exception Exception
	 */
	void updateSmTemplate(SmTemplateVO vo) throws Exception;

	/**
	 * 메시지템플릿을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 SmTemplateVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteSmTemplate(SmTemplateVO vo) throws Exception;

	/**
	 * 메시지템플릿을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 SmTemplateVO
	 * @return 조회한 메시지템플릿
	 * @exception Exception
	 */
	SmTemplateVO selectSmTemplate(SmTemplateVO vo) throws Exception;

	/**
	 * 메시지템플릿 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 메시지템플릿 목록
	 * @exception Exception
	 */
	List<?> selectSmTemplateList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 메시지템플릿 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 메시지템플릿 총 갯수
	 * @exception
	 */
	int selectSmTemplateListTotCnt(CmmDefaultVO searchVO);

}
