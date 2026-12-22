package kr.co.nurilife.dws.dq.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : DqQualityRuleAprvService.java
 * @Description : 품질규칙 결재 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.20     박지영         최초생성
 * @ 2021.02.08     최동욱         CSR-2021-0499 정렬순서 변경
 * @ 2023.11.11     신미경         CSR-2023-0075 신규 상품 대응
 *
 * @author 누리생명 정보계시스템 개발팀 (박지영)
 * @since 2017.01.20
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface DqQualityRuleAprvService {

	/**
	 * 품질규칙 결재을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 DqQualityRuleAprvVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registDqQualityRuleAprv(DqQualityRuleAprvVO vo) throws Exception;

	/**
	 * 품질규칙 결재을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 DqQualityRuleAprvVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyDqQualityRuleAprv(DqQualityRuleAprvVO vo) throws Exception;

	/**
	 * 품질규칙 결재을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 DqQualityRuleAprvVO
	 * @return void형
	 * @exception Exception
	 */
	void removeDqQualityRuleAprv(DqQualityRuleAprvVO vo) throws Exception;

	/**
	 * 품질규칙 결재을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 DqQualityRuleAprvVO
	 * @return 조회한 품질규칙 결재
	 * @exception Exception
	 */
	DqQualityRuleAprvVO retrieveDqQualityRuleAprv(DqQualityRuleAprvVO vo) throws Exception;

	/**
	 * 품질규칙 결재 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 품질규칙 결재 목록
	 * @exception Exception
	 */
	List<?> retrieveDqQualityRuleAprvList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 품질규칙 결재 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 품질규칙 결재 총 갯수
	 * @exception
	 */
	int retrieveDqQualityRuleAprvListCnt(CmmDefaultVO searchVO);

}
