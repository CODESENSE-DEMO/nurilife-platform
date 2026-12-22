package kr.co.nurilife.cpt.sc.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : ScFraudAlertService.java
 * @Description : 이상거래탐지 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.25     조은비         최초생성
 * @ 2019.11.07     서준호         CSR-2019-0325 차세대 전환 대응
 * @ 2021.12.06     정수진         CSR-2021-0325 개인정보 마스킹 적용
 *
 * @author 누리생명 고객포털 개발팀 (조은비)
 * @since 2018.03.25
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface ScFraudAlertService {

	/**
	 * 이상거래탐지을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 ScFraudAlertVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registScFraudAlert(ScFraudAlertVO vo) throws Exception;

	/**
	 * 이상거래탐지을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 ScFraudAlertVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyScFraudAlert(ScFraudAlertVO vo) throws Exception;

	/**
	 * 이상거래탐지을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 ScFraudAlertVO
	 * @return void형
	 * @exception Exception
	 */
	void removeScFraudAlert(ScFraudAlertVO vo) throws Exception;

	/**
	 * 이상거래탐지을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 ScFraudAlertVO
	 * @return 조회한 이상거래탐지
	 * @exception Exception
	 */
	ScFraudAlertVO retrieveScFraudAlert(ScFraudAlertVO vo) throws Exception;

	/**
	 * 이상거래탐지 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 이상거래탐지 목록
	 * @exception Exception
	 */
	List<?> retrieveScFraudAlertList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 이상거래탐지 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 이상거래탐지 총 갯수
	 * @exception
	 */
	int retrieveScFraudAlertListCnt(CmmDefaultVO searchVO);

}
