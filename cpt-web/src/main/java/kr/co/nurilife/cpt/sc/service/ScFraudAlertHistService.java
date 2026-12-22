package kr.co.nurilife.cpt.sc.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : ScFraudAlertHistService.java
 * @Description : 이상거래탐지 변경이력 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.26     정수진         최초생성
 * @ 2021.12.05     최동욱         CSR-2021-0837 금감원 지적사항 반영
 * @ 2024.10.25     조은비         CSR-2024-0492 화면 항목 변경
 *
 * @author 누리생명 고객포털 개발팀 (정수진)
 * @since 2018.03.26
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface ScFraudAlertHistService {

	/**
	 * 이상거래탐지 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 ScFraudAlertHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registScFraudAlertHist(ScFraudAlertHistVO vo) throws Exception;

	/**
	 * 이상거래탐지 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 ScFraudAlertHistVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyScFraudAlertHist(ScFraudAlertHistVO vo) throws Exception;

	/**
	 * 이상거래탐지 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 ScFraudAlertHistVO
	 * @return void형
	 * @exception Exception
	 */
	void removeScFraudAlertHist(ScFraudAlertHistVO vo) throws Exception;

	/**
	 * 이상거래탐지 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 ScFraudAlertHistVO
	 * @return 조회한 이상거래탐지 변경이력
	 * @exception Exception
	 */
	ScFraudAlertHistVO retrieveScFraudAlertHist(ScFraudAlertHistVO vo) throws Exception;

	/**
	 * 이상거래탐지 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 이상거래탐지 변경이력 목록
	 * @exception Exception
	 */
	List<?> retrieveScFraudAlertHistList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 이상거래탐지 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 이상거래탐지 변경이력 총 갯수
	 * @exception
	 */
	int retrieveScFraudAlertHistListCnt(CmmDefaultVO searchVO);

}
