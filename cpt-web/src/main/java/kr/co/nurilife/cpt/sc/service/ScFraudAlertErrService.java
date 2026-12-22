package kr.co.nurilife.cpt.sc.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : ScFraudAlertErrService.java
 * @Description : 이상거래탐지 오류 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.05     윤태식         최초생성
 * @ 2019.01.09     신미경         CSR-2019-0223 불필요 로그 정리
 * @ 2019.05.19     조은비         CSR-2019-0354 예외처리 보완
 * @ 2023.09.16     정수진         CSR-2023-0325 불필요 로그 정리
 * @ 2023.11.18     권혁진         CSR-2023-0775 예외처리 보완
 *
 * @author 누리생명 고객포털 개발팀 (윤태식)
 * @since 2018.03.05
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface ScFraudAlertErrService {

	/**
	 * 이상거래탐지 오류을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 ScFraudAlertErrVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registScFraudAlertErr(ScFraudAlertErrVO vo) throws Exception;

	/**
	 * 이상거래탐지 오류을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 ScFraudAlertErrVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyScFraudAlertErr(ScFraudAlertErrVO vo) throws Exception;

	/**
	 * 이상거래탐지 오류을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 ScFraudAlertErrVO
	 * @return void형
	 * @exception Exception
	 */
	void removeScFraudAlertErr(ScFraudAlertErrVO vo) throws Exception;

	/**
	 * 이상거래탐지 오류을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 ScFraudAlertErrVO
	 * @return 조회한 이상거래탐지 오류
	 * @exception Exception
	 */
	ScFraudAlertErrVO retrieveScFraudAlertErr(ScFraudAlertErrVO vo) throws Exception;

	/**
	 * 이상거래탐지 오류 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 이상거래탐지 오류 목록
	 * @exception Exception
	 */
	List<?> retrieveScFraudAlertErrList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 이상거래탐지 오류 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 이상거래탐지 오류 총 갯수
	 * @exception
	 */
	int retrieveScFraudAlertErrListCnt(CmmDefaultVO searchVO);

}
