package kr.co.nurilife.nbs.pa.service;

import java.util.List;

import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

/**
 * @Class Name : PaContractorChgService.java
 * @Description : 계약자변경 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.04     이정민         최초생성
 * @ 2018.10.15     박지영         CSR-2018-0552 개인정보 마스킹 적용
 * @ 2018.11.01     박지영         CSR-2018-0535 컬럼 추가에 따른 수정
 * @ 2023.12.13     한승우         CSR-2023-0256 성능 개선(인덱스 힌트 추가)
 * @ 2024.01.02     윤태식         CSR-2024-0691 금감원 지적사항 반영
 *
 * @author 누리생명 신계약시스템 구축 TF (이정민)
 * @since 2016.05.04
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface PaContractorChgService {

	/**
	 * 계약자변경을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 PaContractorChgVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registPaContractorChg(PaContractorChgVO vo) throws Exception;

	/**
	 * 계약자변경을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 PaContractorChgVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyPaContractorChg(PaContractorChgVO vo) throws Exception;

	/**
	 * 계약자변경을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 PaContractorChgVO
	 * @return void형
	 * @exception Exception
	 */
	void removePaContractorChg(PaContractorChgVO vo) throws Exception;

	/**
	 * 계약자변경을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PaContractorChgVO
	 * @return 조회한 계약자변경
	 * @exception Exception
	 */
	PaContractorChgVO retrievePaContractorChg(PaContractorChgVO vo) throws Exception;

	/**
	 * 계약자변경 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 계약자변경 목록
	 * @exception Exception
	 */
	List<?> retrievePaContractorChgList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 계약자변경 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 계약자변경 총 갯수
	 * @exception
	 */
	int retrievePaContractorChgListCnt(CmmDefaultVO searchVO);

}
