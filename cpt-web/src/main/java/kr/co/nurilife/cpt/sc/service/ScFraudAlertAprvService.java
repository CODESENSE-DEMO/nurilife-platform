package kr.co.nurilife.cpt.sc.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : ScFraudAlertAprvService.java
 * @Description : 이상거래탐지 결재 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.19     최동욱         최초생성
 *
 * @author 누리생명 고객포털 개발팀 (최동욱)
 * @since 2018.03.19
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface ScFraudAlertAprvService {

	/**
	 * 이상거래탐지 결재을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 ScFraudAlertAprvVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registScFraudAlertAprv(ScFraudAlertAprvVO vo) throws Exception;

	/**
	 * 이상거래탐지 결재을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 ScFraudAlertAprvVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyScFraudAlertAprv(ScFraudAlertAprvVO vo) throws Exception;

	/**
	 * 이상거래탐지 결재을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 ScFraudAlertAprvVO
	 * @return void형
	 * @exception Exception
	 */
	void removeScFraudAlertAprv(ScFraudAlertAprvVO vo) throws Exception;

	/**
	 * 이상거래탐지 결재을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 ScFraudAlertAprvVO
	 * @return 조회한 이상거래탐지 결재
	 * @exception Exception
	 */
	ScFraudAlertAprvVO retrieveScFraudAlertAprv(ScFraudAlertAprvVO vo) throws Exception;

	/**
	 * 이상거래탐지 결재 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 이상거래탐지 결재 목록
	 * @exception Exception
	 */
	List<?> retrieveScFraudAlertAprvList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 이상거래탐지 결재 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 이상거래탐지 결재 총 갯수
	 * @exception
	 */
	int retrieveScFraudAlertAprvListCnt(CmmDefaultVO searchVO);

}
