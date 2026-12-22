package kr.co.nurilife.cpt.py.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : PyAutoTransferErrService.java
 * @Description : 자동이체신청 오류 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.23     권혁진         최초생성
 * @ 2021.02.12     신미경         CSR-2021-0198 권한 체크 추가
 * @ 2022.01.27     장혜린         CSR-2022-0118 컬럼 추가에 따른 수정
 *
 * @author 누리생명 고객포털 개발팀 (권혁진)
 * @since 2018.03.23
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface PyAutoTransferErrService {

	/**
	 * 자동이체신청 오류을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 PyAutoTransferErrVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registPyAutoTransferErr(PyAutoTransferErrVO vo) throws Exception;

	/**
	 * 자동이체신청 오류을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 PyAutoTransferErrVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyPyAutoTransferErr(PyAutoTransferErrVO vo) throws Exception;

	/**
	 * 자동이체신청 오류을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 PyAutoTransferErrVO
	 * @return void형
	 * @exception Exception
	 */
	void removePyAutoTransferErr(PyAutoTransferErrVO vo) throws Exception;

	/**
	 * 자동이체신청 오류을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PyAutoTransferErrVO
	 * @return 조회한 자동이체신청 오류
	 * @exception Exception
	 */
	PyAutoTransferErrVO retrievePyAutoTransferErr(PyAutoTransferErrVO vo) throws Exception;

	/**
	 * 자동이체신청 오류 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 자동이체신청 오류 목록
	 * @exception Exception
	 */
	List<?> retrievePyAutoTransferErrList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 자동이체신청 오류 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 자동이체신청 오류 총 갯수
	 * @exception
	 */
	int retrievePyAutoTransferErrListCnt(CmmDefaultVO searchVO);

}
