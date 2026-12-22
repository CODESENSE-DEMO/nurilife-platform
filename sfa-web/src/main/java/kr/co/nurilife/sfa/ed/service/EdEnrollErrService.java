package kr.co.nurilife.sfa.ed.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : EdEnrollErrService.java
 * @Description : 수강신청 오류 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.06     이정민         최초생성
 * @ 2018.04.20     최동욱         CSR-2018-0506 운영 오류 수정
 * @ 2022.05.12     김성훈         CSR-2022-0880 컬럼 추가에 따른 수정
 * @ 2024.04.02     권혁진         CSR-2024-0624 성능 개선(인덱스 힌트 추가)
 * @ 2024.04.11     황보람         CSR-2024-0236 불필요 로그 정리
 *
 * @author 누리생명 영업지원시스템 개발팀 (이정민)
 * @since 2015.07.06
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface EdEnrollErrService {

	/**
	 * 수강신청 오류을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 EdEnrollErrVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registEdEnrollErr(EdEnrollErrVO vo) throws Exception;

	/**
	 * 수강신청 오류을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 EdEnrollErrVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyEdEnrollErr(EdEnrollErrVO vo) throws Exception;

	/**
	 * 수강신청 오류을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 EdEnrollErrVO
	 * @return void형
	 * @exception Exception
	 */
	void removeEdEnrollErr(EdEnrollErrVO vo) throws Exception;

	/**
	 * 수강신청 오류을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 EdEnrollErrVO
	 * @return 조회한 수강신청 오류
	 * @exception Exception
	 */
	EdEnrollErrVO retrieveEdEnrollErr(EdEnrollErrVO vo) throws Exception;

	/**
	 * 수강신청 오류 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 수강신청 오류 목록
	 * @exception Exception
	 */
	List<?> retrieveEdEnrollErrList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 수강신청 오류 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 수강신청 오류 총 갯수
	 * @exception
	 */
	int retrieveEdEnrollErrListCnt(CmmDefaultVO searchVO);

}
