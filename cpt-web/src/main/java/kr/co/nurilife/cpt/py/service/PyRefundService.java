package kr.co.nurilife.cpt.py.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : PyRefundService.java
 * @Description : 환급금지급 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.11     강민호         최초생성
 * @ 2021.09.23     장혜린         CSR-2021-0038 검색조건 기본값 변경
 * @ 2023.07.11     최동욱         CSR-2023-0506 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 고객포털 개발팀 (강민호)
 * @since 2018.03.11
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface PyRefundService {

	/**
	 * 환급금지급을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 PyRefundVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registPyRefund(PyRefundVO vo) throws Exception;

	/**
	 * 환급금지급을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 PyRefundVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyPyRefund(PyRefundVO vo) throws Exception;

	/**
	 * 환급금지급을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 PyRefundVO
	 * @return void형
	 * @exception Exception
	 */
	void removePyRefund(PyRefundVO vo) throws Exception;

	/**
	 * 환급금지급을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PyRefundVO
	 * @return 조회한 환급금지급
	 * @exception Exception
	 */
	PyRefundVO retrievePyRefund(PyRefundVO vo) throws Exception;

	/**
	 * 환급금지급 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 환급금지급 목록
	 * @exception Exception
	 */
	List<?> retrievePyRefundList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 환급금지급 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 환급금지급 총 갯수
	 * @exception
	 */
	int retrievePyRefundListCnt(CmmDefaultVO searchVO);

}
