package kr.co.nurilife.cpt.py.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : PyRefundReconService.java
 * @Description : 환급금지급 대사 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.23     이정민         최초생성
 * @ 2019.08.20     권혁진         CSR-2019-0243 권한 체크 추가
 * @ 2019.08.25     임재현         CSR-2019-0776 검색조건 기본값 변경
 * @ 2021.04.17     윤태식         CSR-2021-0235 검색조건 기본값 변경
 * @ 2024.07.19     오지은         CSR-2024-0572 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 고객포털 개발팀 (이정민)
 * @since 2018.03.23
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface PyRefundReconService {

	/**
	 * 환급금지급 대사을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 PyRefundReconVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registPyRefundRecon(PyRefundReconVO vo) throws Exception;

	/**
	 * 환급금지급 대사을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 PyRefundReconVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyPyRefundRecon(PyRefundReconVO vo) throws Exception;

	/**
	 * 환급금지급 대사을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 PyRefundReconVO
	 * @return void형
	 * @exception Exception
	 */
	void removePyRefundRecon(PyRefundReconVO vo) throws Exception;

	/**
	 * 환급금지급 대사을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PyRefundReconVO
	 * @return 조회한 환급금지급 대사
	 * @exception Exception
	 */
	PyRefundReconVO retrievePyRefundRecon(PyRefundReconVO vo) throws Exception;

	/**
	 * 환급금지급 대사 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 환급금지급 대사 목록
	 * @exception Exception
	 */
	List<?> retrievePyRefundReconList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 환급금지급 대사 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 환급금지급 대사 총 갯수
	 * @exception
	 */
	int retrievePyRefundReconListCnt(CmmDefaultVO searchVO);

}
