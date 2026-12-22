package kr.co.nurilife.cpt.mb.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : MbTermsAgreeHistService.java
 * @Description : 약관동의 변경이력 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.10     이정민         최초생성
 * @ 2019.02.20     박지영         CSR-2019-0882 상품 개정 반영
 * @ 2023.07.14     윤태식         CSR-2023-0874 차세대 전환 대응
 * @ 2024.05.04     강민호         CSR-2024-0324 불필요 로그 정리
 *
 * @author 누리생명 고객포털 개발팀 (이정민)
 * @since 2018.03.10
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface MbTermsAgreeHistService {

	/**
	 * 약관동의 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 MbTermsAgreeHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registMbTermsAgreeHist(MbTermsAgreeHistVO vo) throws Exception;

	/**
	 * 약관동의 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 MbTermsAgreeHistVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyMbTermsAgreeHist(MbTermsAgreeHistVO vo) throws Exception;

	/**
	 * 약관동의 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 MbTermsAgreeHistVO
	 * @return void형
	 * @exception Exception
	 */
	void removeMbTermsAgreeHist(MbTermsAgreeHistVO vo) throws Exception;

	/**
	 * 약관동의 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 MbTermsAgreeHistVO
	 * @return 조회한 약관동의 변경이력
	 * @exception Exception
	 */
	MbTermsAgreeHistVO retrieveMbTermsAgreeHist(MbTermsAgreeHistVO vo) throws Exception;

	/**
	 * 약관동의 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 약관동의 변경이력 목록
	 * @exception Exception
	 */
	List<?> retrieveMbTermsAgreeHistList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 약관동의 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 약관동의 변경이력 총 갯수
	 * @exception
	 */
	int retrieveMbTermsAgreeHistListCnt(CmmDefaultVO searchVO);

}
