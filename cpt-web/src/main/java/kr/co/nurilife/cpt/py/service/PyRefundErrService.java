package kr.co.nurilife.cpt.py.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : PyRefundErrService.java
 * @Description : 환급금지급 오류 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.20     권혁진         최초생성
 * @ 2020.05.19     임재현         CSR-2020-0605 예외처리 보완
 * @ 2024.07.18     황보람         CSR-2024-0726 차세대 전환 대응
 *
 * @author 누리생명 고객포털 개발팀 (권혁진)
 * @since 2018.03.20
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface PyRefundErrService {

	/**
	 * 환급금지급 오류을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 PyRefundErrVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registPyRefundErr(PyRefundErrVO vo) throws Exception;

	/**
	 * 환급금지급 오류을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 PyRefundErrVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyPyRefundErr(PyRefundErrVO vo) throws Exception;

	/**
	 * 환급금지급 오류을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 PyRefundErrVO
	 * @return void형
	 * @exception Exception
	 */
	void removePyRefundErr(PyRefundErrVO vo) throws Exception;

	/**
	 * 환급금지급 오류을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PyRefundErrVO
	 * @return 조회한 환급금지급 오류
	 * @exception Exception
	 */
	PyRefundErrVO retrievePyRefundErr(PyRefundErrVO vo) throws Exception;

	/**
	 * 환급금지급 오류 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 환급금지급 오류 목록
	 * @exception Exception
	 */
	List<?> retrievePyRefundErrList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 환급금지급 오류 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 환급금지급 오류 총 갯수
	 * @exception
	 */
	int retrievePyRefundErrListCnt(CmmDefaultVO searchVO);

}
