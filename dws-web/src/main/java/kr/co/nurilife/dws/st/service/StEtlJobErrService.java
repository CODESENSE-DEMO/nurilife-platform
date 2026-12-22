package kr.co.nurilife.dws.st.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : StEtlJobErrService.java
 * @Description : 적재작업 오류 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.19     임재현         최초생성
 * @ 2020.07.19     강민호         CSR-2020-0090 불필요 로그 정리
 * @ 2022.11.18     황보람         CSR-2022-0830 개인정보 마스킹 적용
 * @ 2023.03.20     임재현         CSR-2023-0019 조회조건 추가
 * @ 2023.07.12     이정민         CSR-2023-0877 페이징 오류 수정
 *
 * @author 누리생명 정보계시스템 개발팀 (임재현)
 * @since 2017.01.19
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface StEtlJobErrService {

	/**
	 * 적재작업 오류을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 StEtlJobErrVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registStEtlJobErr(StEtlJobErrVO vo) throws Exception;

	/**
	 * 적재작업 오류을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 StEtlJobErrVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyStEtlJobErr(StEtlJobErrVO vo) throws Exception;

	/**
	 * 적재작업 오류을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 StEtlJobErrVO
	 * @return void형
	 * @exception Exception
	 */
	void removeStEtlJobErr(StEtlJobErrVO vo) throws Exception;

	/**
	 * 적재작업 오류을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 StEtlJobErrVO
	 * @return 조회한 적재작업 오류
	 * @exception Exception
	 */
	StEtlJobErrVO retrieveStEtlJobErr(StEtlJobErrVO vo) throws Exception;

	/**
	 * 적재작업 오류 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 적재작업 오류 목록
	 * @exception Exception
	 */
	List<?> retrieveStEtlJobErrList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 적재작업 오류 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 적재작업 오류 총 갯수
	 * @exception
	 */
	int retrieveStEtlJobErrListCnt(CmmDefaultVO searchVO);

}
