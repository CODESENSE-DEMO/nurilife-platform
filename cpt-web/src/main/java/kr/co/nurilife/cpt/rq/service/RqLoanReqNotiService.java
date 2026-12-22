package kr.co.nurilife.cpt.rq.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : RqLoanReqNotiService.java
 * @Description : 보험계약대출신청 통지 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.16     한승우         최초생성
 * @ 2020.05.16     강민호         CSR-2020-0690 운영 오류 수정
 * @ 2023.03.04     신미경         CSR-2023-0456 개인정보 마스킹 적용
 * @ 2023.05.04     최동욱         CSR-2023-0806 개인정보 마스킹 적용
 * @ 2023.08.25     조은비         CSR-2023-0806 정렬순서 변경
 *
 * @author 누리생명 고객포털 개발팀 (한승우)
 * @since 2018.03.16
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface RqLoanReqNotiService {

	/**
	 * 보험계약대출신청 통지을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 RqLoanReqNotiVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registRqLoanReqNoti(RqLoanReqNotiVO vo) throws Exception;

	/**
	 * 보험계약대출신청 통지을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 RqLoanReqNotiVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyRqLoanReqNoti(RqLoanReqNotiVO vo) throws Exception;

	/**
	 * 보험계약대출신청 통지을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 RqLoanReqNotiVO
	 * @return void형
	 * @exception Exception
	 */
	void removeRqLoanReqNoti(RqLoanReqNotiVO vo) throws Exception;

	/**
	 * 보험계약대출신청 통지을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RqLoanReqNotiVO
	 * @return 조회한 보험계약대출신청 통지
	 * @exception Exception
	 */
	RqLoanReqNotiVO retrieveRqLoanReqNoti(RqLoanReqNotiVO vo) throws Exception;

	/**
	 * 보험계약대출신청 통지 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 보험계약대출신청 통지 목록
	 * @exception Exception
	 */
	List<?> retrieveRqLoanReqNotiList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 보험계약대출신청 통지 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 보험계약대출신청 통지 총 갯수
	 * @exception
	 */
	int retrieveRqLoanReqNotiListCnt(CmmDefaultVO searchVO);

}
