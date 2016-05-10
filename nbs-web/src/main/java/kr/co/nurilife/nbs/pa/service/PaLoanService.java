package kr.co.nurilife.nbs.pa.service;

import java.util.List;

import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

/**
 * @Class Name : PaLoanService.java
 * @Description : 약관대출 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.10     김성훈         최초생성
 *
 * @author 누리생명 신계약시스템 구축 TF (김성훈)
 * @since 2016.05.10
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface PaLoanService {

	/**
	 * 약관대출을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 PaLoanVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registPaLoan(PaLoanVO vo) throws Exception;

	/**
	 * 약관대출을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 PaLoanVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyPaLoan(PaLoanVO vo) throws Exception;

	/**
	 * 약관대출을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 PaLoanVO
	 * @return void형
	 * @exception Exception
	 */
	void removePaLoan(PaLoanVO vo) throws Exception;

	/**
	 * 약관대출을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PaLoanVO
	 * @return 조회한 약관대출
	 * @exception Exception
	 */
	PaLoanVO retrievePaLoan(PaLoanVO vo) throws Exception;

	/**
	 * 약관대출 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 약관대출 목록
	 * @exception Exception
	 */
	List<?> retrievePaLoanList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 약관대출 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 약관대출 총 갯수
	 * @exception
	 */
	int retrievePaLoanListCnt(CmmDefaultVO searchVO);

}
