package kr.co.nurilife.cpt.py.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : PyRefundNotiService.java
 * @Description : 환급금지급 통지 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.05     정수진         최초생성
 * @ 2022.09.27     장혜린         CSR-2022-0309 화면 항목 변경
 * @ 2023.04.24     황보람         CSR-2023-0254 성능 개선(인덱스 힌트 추가)
 * @ 2023.12.10     오지은         CSR-2023-0571 신규 상품 대응
 *
 * @author 누리생명 고객포털 개발팀 (정수진)
 * @since 2018.03.05
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface PyRefundNotiService {

	/**
	 * 환급금지급 통지을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 PyRefundNotiVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registPyRefundNoti(PyRefundNotiVO vo) throws Exception;

	/**
	 * 환급금지급 통지을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 PyRefundNotiVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyPyRefundNoti(PyRefundNotiVO vo) throws Exception;

	/**
	 * 환급금지급 통지을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 PyRefundNotiVO
	 * @return void형
	 * @exception Exception
	 */
	void removePyRefundNoti(PyRefundNotiVO vo) throws Exception;

	/**
	 * 환급금지급 통지을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PyRefundNotiVO
	 * @return 조회한 환급금지급 통지
	 * @exception Exception
	 */
	PyRefundNotiVO retrievePyRefundNoti(PyRefundNotiVO vo) throws Exception;

	/**
	 * 환급금지급 통지 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 환급금지급 통지 목록
	 * @exception Exception
	 */
	List<?> retrievePyRefundNotiList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 환급금지급 통지 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 환급금지급 통지 총 갯수
	 * @exception
	 */
	int retrievePyRefundNotiListCnt(CmmDefaultVO searchVO);

}
