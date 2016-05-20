package kr.co.nurilife.nbs.cl.service;

import java.util.List;

import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

/**
 * @Class Name : ClPaymentService.java
 * @Description : 보험금지급 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.16     김성훈         최초생성
 *
 * @author 누리생명 신계약시스템 구축 TF (김성훈)
 * @since 2016.05.16
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface ClPaymentService {

	/**
	 * 보험금지급을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 ClPaymentVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registClPayment(ClPaymentVO vo) throws Exception;

	/**
	 * 보험금지급을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 ClPaymentVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyClPayment(ClPaymentVO vo) throws Exception;

	/**
	 * 보험금지급을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 ClPaymentVO
	 * @return void형
	 * @exception Exception
	 */
	void removeClPayment(ClPaymentVO vo) throws Exception;

	/**
	 * 보험금지급을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 ClPaymentVO
	 * @return 조회한 보험금지급
	 * @exception Exception
	 */
	ClPaymentVO retrieveClPayment(ClPaymentVO vo) throws Exception;

	/**
	 * 보험금지급 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 보험금지급 목록
	 * @exception Exception
	 */
	List<?> retrieveClPaymentList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 보험금지급 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 보험금지급 총 갯수
	 * @exception
	 */
	int retrieveClPaymentListCnt(CmmDefaultVO searchVO);

}
