package kr.co.nurilife.dws.dq.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : DqQualityRuleService.java
 * @Description : 품질규칙 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.05     신미경         최초생성
 * @ 2020.08.27     서준호         CSR-2020-0064 화면 항목 변경
 * @ 2024.10.06     이정민         CSR-2024-0012 상품 개정 반영
 *
 * @author 누리생명 정보계시스템 개발팀 (신미경)
 * @since 2017.01.05
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface DqQualityRuleService {

	/**
	 * 품질규칙을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 DqQualityRuleVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registDqQualityRule(DqQualityRuleVO vo) throws Exception;

	/**
	 * 품질규칙을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 DqQualityRuleVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyDqQualityRule(DqQualityRuleVO vo) throws Exception;

	/**
	 * 품질규칙을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 DqQualityRuleVO
	 * @return void형
	 * @exception Exception
	 */
	void removeDqQualityRule(DqQualityRuleVO vo) throws Exception;

	/**
	 * 품질규칙을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 DqQualityRuleVO
	 * @return 조회한 품질규칙
	 * @exception Exception
	 */
	DqQualityRuleVO retrieveDqQualityRule(DqQualityRuleVO vo) throws Exception;

	/**
	 * 품질규칙 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 품질규칙 목록
	 * @exception Exception
	 */
	List<?> retrieveDqQualityRuleList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 품질규칙 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 품질규칙 총 갯수
	 * @exception
	 */
	int retrieveDqQualityRuleListCnt(CmmDefaultVO searchVO);

}
