package kr.co.nurilife.cpt.mb.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : MbTermsAgreeService.java
 * @Description : 약관동의 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.21     강민호         최초생성
 * @ 2020.04.15     서준호         CSR-2020-0428 컬럼 추가에 따른 수정
 * @ 2023.09.04     서준호         CSR-2023-0196 개인정보 마스킹 적용
 * @ 2023.10.15     임재현         CSR-2023-0707 차세대 전환 대응
 * @ 2024.09.23     박지영         CSR-2024-0313 상품 개정 반영
 *
 * @author 누리생명 고객포털 개발팀 (강민호)
 * @since 2018.03.21
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface MbTermsAgreeService {

	/**
	 * 약관동의을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 MbTermsAgreeVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registMbTermsAgree(MbTermsAgreeVO vo) throws Exception;

	/**
	 * 약관동의을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 MbTermsAgreeVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyMbTermsAgree(MbTermsAgreeVO vo) throws Exception;

	/**
	 * 약관동의을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 MbTermsAgreeVO
	 * @return void형
	 * @exception Exception
	 */
	void removeMbTermsAgree(MbTermsAgreeVO vo) throws Exception;

	/**
	 * 약관동의을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 MbTermsAgreeVO
	 * @return 조회한 약관동의
	 * @exception Exception
	 */
	MbTermsAgreeVO retrieveMbTermsAgree(MbTermsAgreeVO vo) throws Exception;

	/**
	 * 약관동의 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 약관동의 목록
	 * @exception Exception
	 */
	List<?> retrieveMbTermsAgreeList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 약관동의 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 약관동의 총 갯수
	 * @exception
	 */
	int retrieveMbTermsAgreeListCnt(CmmDefaultVO searchVO);

}
