package kr.co.nurilife.cpt.mb.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : MbTermsAgreeCrctService.java
 * @Description : 약관동의 정정 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.18     조은비         최초생성
 * @ 2021.06.10     장혜린         CSR-2021-0873 금감원 지적사항 반영
 * @ 2023.07.23     서준호         CSR-2023-0205 권한 체크 추가
 * @ 2023.12.15     임재현         CSR-2023-0268 페이징 오류 수정
 *
 * @author 누리생명 고객포털 개발팀 (조은비)
 * @since 2018.03.18
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface MbTermsAgreeCrctService {

	/**
	 * 약관동의 정정을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 MbTermsAgreeCrctVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registMbTermsAgreeCrct(MbTermsAgreeCrctVO vo) throws Exception;

	/**
	 * 약관동의 정정을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 MbTermsAgreeCrctVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyMbTermsAgreeCrct(MbTermsAgreeCrctVO vo) throws Exception;

	/**
	 * 약관동의 정정을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 MbTermsAgreeCrctVO
	 * @return void형
	 * @exception Exception
	 */
	void removeMbTermsAgreeCrct(MbTermsAgreeCrctVO vo) throws Exception;

	/**
	 * 약관동의 정정을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 MbTermsAgreeCrctVO
	 * @return 조회한 약관동의 정정
	 * @exception Exception
	 */
	MbTermsAgreeCrctVO retrieveMbTermsAgreeCrct(MbTermsAgreeCrctVO vo) throws Exception;

	/**
	 * 약관동의 정정 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 약관동의 정정 목록
	 * @exception Exception
	 */
	List<?> retrieveMbTermsAgreeCrctList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 약관동의 정정 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 약관동의 정정 총 갯수
	 * @exception
	 */
	int retrieveMbTermsAgreeCrctListCnt(CmmDefaultVO searchVO);

}
