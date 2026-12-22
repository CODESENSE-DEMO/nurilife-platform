package kr.co.nurilife.cpt.rq.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : RqLoanReqService.java
 * @Description : 보험계약대출신청 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.09     김성훈         최초생성
 * @ 2024.11.27     조은비         CSR-2024-0175 검색조건 기본값 변경
 *
 * @author 누리생명 고객포털 개발팀 (김성훈)
 * @since 2018.03.09
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface RqLoanReqService {

	/**
	 * 보험계약대출신청을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 RqLoanReqVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registRqLoanReq(RqLoanReqVO vo) throws Exception;

	/**
	 * 보험계약대출신청을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 RqLoanReqVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyRqLoanReq(RqLoanReqVO vo) throws Exception;

	/**
	 * 보험계약대출신청을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 RqLoanReqVO
	 * @return void형
	 * @exception Exception
	 */
	void removeRqLoanReq(RqLoanReqVO vo) throws Exception;

	/**
	 * 보험계약대출신청을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RqLoanReqVO
	 * @return 조회한 보험계약대출신청
	 * @exception Exception
	 */
	RqLoanReqVO retrieveRqLoanReq(RqLoanReqVO vo) throws Exception;

	/**
	 * 보험계약대출신청 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 보험계약대출신청 목록
	 * @exception Exception
	 */
	List<?> retrieveRqLoanReqList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 보험계약대출신청 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 보험계약대출신청 총 갯수
	 * @exception
	 */
	int retrieveRqLoanReqListCnt(CmmDefaultVO searchVO);

}
