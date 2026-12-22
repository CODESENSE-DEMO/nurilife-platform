package kr.co.nurilife.cpt.rq.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : RqLoanReqAtchService.java
 * @Description : 보험계약대출신청 첨부 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.23     최동욱         최초생성
 * @ 2020.08.22     이정민         CSR-2020-0441 페이징 오류 수정
 *
 * @author 누리생명 고객포털 개발팀 (최동욱)
 * @since 2018.03.23
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface RqLoanReqAtchService {

	/**
	 * 보험계약대출신청 첨부을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 RqLoanReqAtchVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registRqLoanReqAtch(RqLoanReqAtchVO vo) throws Exception;

	/**
	 * 보험계약대출신청 첨부을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 RqLoanReqAtchVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyRqLoanReqAtch(RqLoanReqAtchVO vo) throws Exception;

	/**
	 * 보험계약대출신청 첨부을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 RqLoanReqAtchVO
	 * @return void형
	 * @exception Exception
	 */
	void removeRqLoanReqAtch(RqLoanReqAtchVO vo) throws Exception;

	/**
	 * 보험계약대출신청 첨부을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RqLoanReqAtchVO
	 * @return 조회한 보험계약대출신청 첨부
	 * @exception Exception
	 */
	RqLoanReqAtchVO retrieveRqLoanReqAtch(RqLoanReqAtchVO vo) throws Exception;

	/**
	 * 보험계약대출신청 첨부 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 보험계약대출신청 첨부 목록
	 * @exception Exception
	 */
	List<?> retrieveRqLoanReqAtchList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 보험계약대출신청 첨부 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 보험계약대출신청 첨부 총 갯수
	 * @exception
	 */
	int retrieveRqLoanReqAtchListCnt(CmmDefaultVO searchVO);

}
