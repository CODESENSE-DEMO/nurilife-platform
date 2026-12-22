package kr.co.nurilife.cpt.mb.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : MbTermsAgreeDaySumService.java
 * @Description : 약관동의 일집계 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.26     최동욱         최초생성
 * @ 2021.03.12     최동욱         CSR-2021-0564 화면 항목 변경
 * @ 2021.06.23     이정민         CSR-2021-0236 차세대 전환 대응
 * @ 2024.09.22     권혁진         CSR-2024-0288 페이징 오류 수정
 * @ 2024.10.02     장혜린         CSR-2024-0648 예외처리 보완
 *
 * @author 누리생명 고객포털 개발팀 (최동욱)
 * @since 2018.03.26
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface MbTermsAgreeDaySumService {

	/**
	 * 약관동의 일집계을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 MbTermsAgreeDaySumVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registMbTermsAgreeDaySum(MbTermsAgreeDaySumVO vo) throws Exception;

	/**
	 * 약관동의 일집계을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 MbTermsAgreeDaySumVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyMbTermsAgreeDaySum(MbTermsAgreeDaySumVO vo) throws Exception;

	/**
	 * 약관동의 일집계을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 MbTermsAgreeDaySumVO
	 * @return void형
	 * @exception Exception
	 */
	void removeMbTermsAgreeDaySum(MbTermsAgreeDaySumVO vo) throws Exception;

	/**
	 * 약관동의 일집계을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 MbTermsAgreeDaySumVO
	 * @return 조회한 약관동의 일집계
	 * @exception Exception
	 */
	MbTermsAgreeDaySumVO retrieveMbTermsAgreeDaySum(MbTermsAgreeDaySumVO vo) throws Exception;

	/**
	 * 약관동의 일집계 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 약관동의 일집계 목록
	 * @exception Exception
	 */
	List<?> retrieveMbTermsAgreeDaySumList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 약관동의 일집계 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 약관동의 일집계 총 갯수
	 * @exception
	 */
	int retrieveMbTermsAgreeDaySumListCnt(CmmDefaultVO searchVO);

}
