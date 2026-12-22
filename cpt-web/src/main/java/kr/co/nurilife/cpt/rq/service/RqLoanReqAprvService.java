package kr.co.nurilife.cpt.rq.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : RqLoanReqAprvService.java
 * @Description : 보험계약대출신청 결재 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.28     서준호         최초생성
 * @ 2021.12.14     이정민         CSR-2021-0163 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 고객포털 개발팀 (서준호)
 * @since 2018.03.28
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface RqLoanReqAprvService {

	/**
	 * 보험계약대출신청 결재을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 RqLoanReqAprvVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registRqLoanReqAprv(RqLoanReqAprvVO vo) throws Exception;

	/**
	 * 보험계약대출신청 결재을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 RqLoanReqAprvVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyRqLoanReqAprv(RqLoanReqAprvVO vo) throws Exception;

	/**
	 * 보험계약대출신청 결재을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 RqLoanReqAprvVO
	 * @return void형
	 * @exception Exception
	 */
	void removeRqLoanReqAprv(RqLoanReqAprvVO vo) throws Exception;

	/**
	 * 보험계약대출신청 결재을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RqLoanReqAprvVO
	 * @return 조회한 보험계약대출신청 결재
	 * @exception Exception
	 */
	RqLoanReqAprvVO retrieveRqLoanReqAprv(RqLoanReqAprvVO vo) throws Exception;

	/**
	 * 보험계약대출신청 결재 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 보험계약대출신청 결재 목록
	 * @exception Exception
	 */
	List<?> retrieveRqLoanReqAprvList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 보험계약대출신청 결재 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 보험계약대출신청 결재 총 갯수
	 * @exception
	 */
	int retrieveRqLoanReqAprvListCnt(CmmDefaultVO searchVO);

}
