package kr.co.nurilife.cpt.py.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : PyRefundHistService.java
 * @Description : 환급금지급 변경이력 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.19     한승우         최초생성
 * @ 2020.11.15     정수진         CSR-2020-0532 검색조건 기본값 변경
 *
 * @author 누리생명 고객포털 개발팀 (한승우)
 * @since 2018.03.19
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface PyRefundHistService {

	/**
	 * 환급금지급 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 PyRefundHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registPyRefundHist(PyRefundHistVO vo) throws Exception;

	/**
	 * 환급금지급 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 PyRefundHistVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyPyRefundHist(PyRefundHistVO vo) throws Exception;

	/**
	 * 환급금지급 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 PyRefundHistVO
	 * @return void형
	 * @exception Exception
	 */
	void removePyRefundHist(PyRefundHistVO vo) throws Exception;

	/**
	 * 환급금지급 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PyRefundHistVO
	 * @return 조회한 환급금지급 변경이력
	 * @exception Exception
	 */
	PyRefundHistVO retrievePyRefundHist(PyRefundHistVO vo) throws Exception;

	/**
	 * 환급금지급 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 환급금지급 변경이력 목록
	 * @exception Exception
	 */
	List<?> retrievePyRefundHistList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 환급금지급 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 환급금지급 변경이력 총 갯수
	 * @exception
	 */
	int retrievePyRefundHistListCnt(CmmDefaultVO searchVO);

}
