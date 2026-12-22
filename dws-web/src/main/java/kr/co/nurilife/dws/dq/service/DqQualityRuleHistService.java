package kr.co.nurilife.dws.dq.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : DqQualityRuleHistService.java
 * @Description : 품질규칙 변경이력 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.19     황보람         최초생성
 * @ 2018.02.17     김성훈         CSR-2018-0068 상품 개정 반영
 * @ 2021.05.01     조은비         CSR-2021-0596 페이징 오류 수정
 * @ 2024.08.19     서준호         CSR-2024-0297 운영 오류 수정
 * @ 2024.12.19     오지은         CSR-2024-0522 정렬순서 변경
 *
 * @author 누리생명 정보계시스템 개발팀 (황보람)
 * @since 2017.01.19
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface DqQualityRuleHistService {

	/**
	 * 품질규칙 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 DqQualityRuleHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registDqQualityRuleHist(DqQualityRuleHistVO vo) throws Exception;

	/**
	 * 품질규칙 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 DqQualityRuleHistVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyDqQualityRuleHist(DqQualityRuleHistVO vo) throws Exception;

	/**
	 * 품질규칙 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 DqQualityRuleHistVO
	 * @return void형
	 * @exception Exception
	 */
	void removeDqQualityRuleHist(DqQualityRuleHistVO vo) throws Exception;

	/**
	 * 품질규칙 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 DqQualityRuleHistVO
	 * @return 조회한 품질규칙 변경이력
	 * @exception Exception
	 */
	DqQualityRuleHistVO retrieveDqQualityRuleHist(DqQualityRuleHistVO vo) throws Exception;

	/**
	 * 품질규칙 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 품질규칙 변경이력 목록
	 * @exception Exception
	 */
	List<?> retrieveDqQualityRuleHistList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 품질규칙 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 품질규칙 변경이력 총 갯수
	 * @exception
	 */
	int retrieveDqQualityRuleHistListCnt(CmmDefaultVO searchVO);

}
