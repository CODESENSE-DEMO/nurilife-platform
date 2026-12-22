package kr.co.nurilife.cpt.py.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : PyOnlinePayErrService.java
 * @Description : 온라인납입 오류 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.05     정수진         최초생성
 * @ 2019.02.19     강민호         CSR-2019-0065 검색조건 기본값 변경
 * @ 2020.03.01     김성훈         CSR-2020-0245 운영 오류 수정
 * @ 2022.06.24     오지은         CSR-2022-0594 상품 개정 반영
 * @ 2023.03.01     최동욱         CSR-2023-0131 차세대 전환 대응
 *
 * @author 누리생명 고객포털 개발팀 (정수진)
 * @since 2018.03.05
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface PyOnlinePayErrService {

	/**
	 * 온라인납입 오류을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 PyOnlinePayErrVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registPyOnlinePayErr(PyOnlinePayErrVO vo) throws Exception;

	/**
	 * 온라인납입 오류을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 PyOnlinePayErrVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyPyOnlinePayErr(PyOnlinePayErrVO vo) throws Exception;

	/**
	 * 온라인납입 오류을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 PyOnlinePayErrVO
	 * @return void형
	 * @exception Exception
	 */
	void removePyOnlinePayErr(PyOnlinePayErrVO vo) throws Exception;

	/**
	 * 온라인납입 오류을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PyOnlinePayErrVO
	 * @return 조회한 온라인납입 오류
	 * @exception Exception
	 */
	PyOnlinePayErrVO retrievePyOnlinePayErr(PyOnlinePayErrVO vo) throws Exception;

	/**
	 * 온라인납입 오류 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 온라인납입 오류 목록
	 * @exception Exception
	 */
	List<?> retrievePyOnlinePayErrList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 온라인납입 오류 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 온라인납입 오류 총 갯수
	 * @exception
	 */
	int retrievePyOnlinePayErrListCnt(CmmDefaultVO searchVO);

}
