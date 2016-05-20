package kr.co.nurilife.nbs.rc.service;

import java.util.List;

import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

/**
 * @Class Name : RcReceiptService.java
 * @Description : 수납 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.09     강민호         최초생성
 * @ 2017.05.16     권혁진         CSR-2017-0519 신규 상품 대응
 *
 * @author 누리생명 신계약시스템 구축 TF (강민호)
 * @since 2016.05.09
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface RcReceiptService {

	/**
	 * 수납을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 RcReceiptVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registRcReceipt(RcReceiptVO vo) throws Exception;

	/**
	 * 수납을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 RcReceiptVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyRcReceipt(RcReceiptVO vo) throws Exception;

	/**
	 * 수납을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 RcReceiptVO
	 * @return void형
	 * @exception Exception
	 */
	void removeRcReceipt(RcReceiptVO vo) throws Exception;

	/**
	 * 수납을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RcReceiptVO
	 * @return 조회한 수납
	 * @exception Exception
	 */
	RcReceiptVO retrieveRcReceipt(RcReceiptVO vo) throws Exception;

	/**
	 * 수납 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 수납 목록
	 * @exception Exception
	 */
	List<?> retrieveRcReceiptList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 수납 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 수납 총 갯수
	 * @exception
	 */
	int retrieveRcReceiptListCnt(CmmDefaultVO searchVO);

}
