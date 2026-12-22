package kr.co.nurilife.sfa.ed.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : EdEnrollService.java
 * @Description : 수강신청 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.20     황보람         최초생성
 * @ 2021.03.03     강민호         CSR-2021-0733 불필요 로그 정리
 *
 * @author 누리생명 영업지원시스템 개발팀 (황보람)
 * @since 2015.07.20
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface EdEnrollService {

	/**
	 * 수강신청을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 EdEnrollVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String registEdEnroll(EdEnrollVO vo) throws Exception;

	/**
	 * 수강신청을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 EdEnrollVO
	 * @return void형
	 * @exception Exception
	 */
	void modifyEdEnroll(EdEnrollVO vo) throws Exception;

	/**
	 * 수강신청을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 EdEnrollVO
	 * @return void형
	 * @exception Exception
	 */
	void removeEdEnroll(EdEnrollVO vo) throws Exception;

	/**
	 * 수강신청을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 EdEnrollVO
	 * @return 조회한 수강신청
	 * @exception Exception
	 */
	EdEnrollVO retrieveEdEnroll(EdEnrollVO vo) throws Exception;

	/**
	 * 수강신청 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 수강신청 목록
	 * @exception Exception
	 */
	List<?> retrieveEdEnrollList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 수강신청 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 수강신청 총 갯수
	 * @exception
	 */
	int retrieveEdEnrollListCnt(CmmDefaultVO searchVO);

}
