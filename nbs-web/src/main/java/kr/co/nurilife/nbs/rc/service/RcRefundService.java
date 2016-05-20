package kr.co.nurilife.nbs.rc.service;

import java.util.List;

import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

/**
 * @Class Name : RcRefundService.java
 * @Description : 환급 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.05.23     황보람         최초생성
 *
 * @author 누리생명 신계약시스템 구축 TF (황보람)
 * @since 2016.05.23
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface RcRefundService {

	/**
	 * 환급을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 RcRefundVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registRcRefund(RcRefundVO vo) throws Exception;

	/**
	 * 환급을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 RcRefundVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyRcRefund(RcRefundVO vo) throws Exception;

	/**
	 * 환급을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 RcRefundVO
	 * @return void형
	 * @exception Exception
	 */
	void removeRcRefund(RcRefundVO vo) throws Exception;

	/**
	 * 환급을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 RcRefundVO
	 * @return 조회한 환급
	 * @exception Exception
	 */
	RcRefundVO retrieveRcRefund(RcRefundVO vo) throws Exception;

	/**
	 * 환급 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 환급 목록
	 * @exception Exception
	 */
	List<?> retrieveRcRefundList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 환급 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 환급 총 갯수
	 * @exception
	 */
	int retrieveRcRefundListCnt(CmmDefaultVO searchVO);

}
