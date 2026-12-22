package kr.co.nurilife.cpt.mb.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : MbDeviceErrService.java
 * @Description : 등록기기 오류 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.08     정수진         최초생성
 * @ 2019.05.09     박지영         CSR-2019-0410 화면 항목 변경
 * @ 2020.12.18     정수진         CSR-2020-0640 예외처리 보완
 * @ 2023.08.04     권혁진         CSR-2023-0749 상품 개정 반영
 * @ 2023.11.14     서준호         CSR-2023-0322 차세대 전환 대응
 *
 * @author 누리생명 고객포털 개발팀 (정수진)
 * @since 2018.03.08
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface MbDeviceErrService {

	/**
	 * 등록기기 오류을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 MbDeviceErrVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registMbDeviceErr(MbDeviceErrVO vo) throws Exception;

	/**
	 * 등록기기 오류을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 MbDeviceErrVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyMbDeviceErr(MbDeviceErrVO vo) throws Exception;

	/**
	 * 등록기기 오류을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 MbDeviceErrVO
	 * @return void형
	 * @exception Exception
	 */
	void removeMbDeviceErr(MbDeviceErrVO vo) throws Exception;

	/**
	 * 등록기기 오류을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 MbDeviceErrVO
	 * @return 조회한 등록기기 오류
	 * @exception Exception
	 */
	MbDeviceErrVO retrieveMbDeviceErr(MbDeviceErrVO vo) throws Exception;

	/**
	 * 등록기기 오류 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 등록기기 오류 목록
	 * @exception Exception
	 */
	List<?> retrieveMbDeviceErrList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 등록기기 오류 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 등록기기 오류 총 갯수
	 * @exception
	 */
	int retrieveMbDeviceErrListCnt(CmmDefaultVO searchVO);

}
