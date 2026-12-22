package kr.co.nurilife.cpt.py.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : PyAutoTransferNotiService.java
 * @Description : 자동이체신청 통지 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.04     윤태식         최초생성
 * @ 2020.06.11     서준호         CSR-2020-0282 성능 개선(인덱스 힌트 추가)
 * @ 2020.09.27     박지영         CSR-2020-0427 불필요 로그 정리
 * @ 2024.03.18     신미경         CSR-2024-0826 조회조건 추가
 * @ 2024.08.21     황보람         CSR-2024-0628 검색조건 기본값 변경
 *
 * @author 누리생명 고객포털 개발팀 (윤태식)
 * @since 2018.03.04
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface PyAutoTransferNotiService {

	/**
	 * 자동이체신청 통지을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 PyAutoTransferNotiVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registPyAutoTransferNoti(PyAutoTransferNotiVO vo) throws Exception;

	/**
	 * 자동이체신청 통지을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 PyAutoTransferNotiVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyPyAutoTransferNoti(PyAutoTransferNotiVO vo) throws Exception;

	/**
	 * 자동이체신청 통지을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 PyAutoTransferNotiVO
	 * @return void형
	 * @exception Exception
	 */
	void removePyAutoTransferNoti(PyAutoTransferNotiVO vo) throws Exception;

	/**
	 * 자동이체신청 통지을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PyAutoTransferNotiVO
	 * @return 조회한 자동이체신청 통지
	 * @exception Exception
	 */
	PyAutoTransferNotiVO retrievePyAutoTransferNoti(PyAutoTransferNotiVO vo) throws Exception;

	/**
	 * 자동이체신청 통지 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 자동이체신청 통지 목록
	 * @exception Exception
	 */
	List<?> retrievePyAutoTransferNotiList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 자동이체신청 통지 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 자동이체신청 통지 총 갯수
	 * @exception
	 */
	int retrievePyAutoTransferNotiListCnt(CmmDefaultVO searchVO);

}
